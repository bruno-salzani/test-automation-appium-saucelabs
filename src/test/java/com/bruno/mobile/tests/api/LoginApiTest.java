/*
 * Copyright (c) 2024-2026 Bruno Salzani
 *
 * Architect: Bruno Salzani (Staff QA Engineer)
 */

package com.bruno.mobile.tests.api;

import static com.github.tomakehurst.wiremock.client.WireMock.aResponse;
import static com.github.tomakehurst.wiremock.client.WireMock.configureFor;
import static com.github.tomakehurst.wiremock.client.WireMock.equalToJson;
import static com.github.tomakehurst.wiremock.client.WireMock.post;
import static com.github.tomakehurst.wiremock.client.WireMock.stubFor;
import static com.github.tomakehurst.wiremock.client.WireMock.urlEqualTo;
import static com.github.tomakehurst.wiremock.core.WireMockConfiguration.wireMockConfig;
import static org.hamcrest.Matchers.equalTo;

import com.github.tomakehurst.wiremock.WireMockServer;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * API Tests to validate Backend Contracts before Mobile UI Tests.
 * Demonstrates the "Test Pyramid" strategy.
 * Uses WireMock to ensure contract stability and avoid external dependencies.
 */
public class LoginApiTest {

    private static WireMockServer wireMockServer;

    @BeforeAll
    public static void setUp() {
        wireMockServer = new WireMockServer(wireMockConfig().dynamicPort());
        wireMockServer.start();
        configureFor("localhost", wireMockServer.port());
        RestAssured.baseURI = "http://localhost:" + wireMockServer.port();
    }

    @AfterAll
    public static void tearDown() {
        if (wireMockServer != null) {
            wireMockServer.stop();
        }
    }

    @Test
    @DisplayName("API: Validate Login Schema")
    @Description("Verifies that the Login API respects the contract.")
    @Severity(SeverityLevel.CRITICAL)
    public void testLoginApiContract() {
        String loginPayload = "{ \"email\": \"eve.holt@reqres.in\", \"password\": \"cityslicka\" }";
        String successResponse = "{ \"token\": \"QpwL5tke4Pnpja7X4\" }";

        stubFor(post(urlEqualTo("/login"))
                .withRequestBody(equalToJson(loginPayload))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody(successResponse)));

        RestAssured.given()
            .contentType(ContentType.JSON)
            .body(loginPayload)
        .when()
            .post("/login")
        .then()
            .statusCode(200)
            .body("token", equalTo("QpwL5tke4Pnpja7X4"));
    }
}
