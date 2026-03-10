# 🚀 OmniMobile Automation Framework (Appium + Java)

![Status](https://img.shields.io/badge/Status-Stable-brightgreen)
![Framework](https://img.shields.io/badge/Framework-Appium-green)
![Stack](https://img.shields.io/badge/Stack-Java%20%7C%20Maven-blue)

Este projeto é uma **plataforma de engenharia de qualidade mobile de alto desempenho**, desenhada para escalar em ambientes Enterprise e resolver problemas clássicos de automação mobile como flakiness e manutenção custosa.

A solução utiliza **Appium** com **Java 21** para execução automatizada em Android e iOS, com foco em arquitetura limpa, escalabilidade e observabilidade.

---

# 🎯 Objetivo do Projeto

Garantir a qualidade da aplicação mobile através da automação de fluxos críticos de negócio, incluindo:

- Validação de fluxos E2E (Login, Carrinho, Checkout)
- Testes de Regressão Visual
- Testes de Contrato de API
- Validação de Deep Links
- Testes de Segurança e Edge Cases

## Foco Principal

- Resiliência (Anti-Flakiness)
- Manutenibilidade (Design Patterns)
- Padronização do processo
- Escalabilidade da operação (Cloud/Grid)

---

# 🧠 Estratégia de Automação

## Arquitetura da Solução

A automação foi estruturada seguindo o princípio de **Separation of Concerns**, isolando a infraestrutura da lógica de negócios:

1. **Infrastructure Layer**: Gerenciamento de Drivers e Capabilities.
2. **Core Layer**: Base Tests, Extensões JUnit e utilitários globais.
3. **Business Layer**: Page Objects e Componentes reutilizáveis.
4. **Test Layer**: Casos de teste focados em negócio.

Separação clara entre:

- **Configuração** (`src/main/resources`)
- **Lógica de Negócio** (`src/main/java/screens`)
- **Testes** (`src/test/java`)
- **Dados** (Builders e Factories)

---

## Estratégia Técnica Aplicada

- **Singleton Thread-Safe**: Gerenciamento de configuração para execução paralela.
- **Fluent Interface & Builders**: Criação de dados de teste imutáveis e navegação encadeada.
- **Strategy Pattern**: Abstração de validações visuais.
- **RetryAnalyzers Inteligentes**: Mitigação de falhas intermitentes.
- **Wait Strategies**: Uso de FluentWaits globais em vez de Thread.sleep.

---

# 🔄 Fluxo de Automação

1. O framework inicializa o driver apropriado (Android/iOS) baseado nas configurações.
2. Realiza a instalação/abertura do aplicativo no emulador ou device real.
3. Executa os cenários de teste definidos (E2E, API, etc.).
4. Captura evidências (screenshots, logs, vídeos) em caso de falha.
5. Gera relatórios detalhados via Allure.

---

# 📁 Estrutura do Projeto

```bash
src/
├── main/
│   ├── java/com/bruno/mobile/
│   │   ├── config/          # Gerenciamento de Configuração (Owner)
│   │   ├── constants/       # Strings e Timeouts
│   │   ├── data/            # Data Builders (User, DeepLink)
│   │   ├── drivers/         # Factory de Drivers (Thread-Local)
│   │   ├── screens/         # Page Objects e Componentes
│   │   └── utils/           # Helpers (Gestures, Visual)
│   └── resources/           # Arquivos de propriedades e logback
└── test/
    ├── java/com/bruno/mobile/tests/
    │   ├── api/             # Testes de Contrato de API
    │   ├── e2e/             # Testes Ponta a Ponta
    │   └── extensions/      # Extensões JUnit (Flaky, Retry)
    └── resources/           # Capabilities e apps
```

---

# ⚙️ Funcionalidades Automatizadas

## 📥 Importação e Massa de Dados

- Builders para criação de usuários e deep links dinâmicos.
- Imutabilidade de dados de teste.

## 🔐 Login e Autenticação

- Fluxos de Login positivo e negativo.
- Validação de biometria (simulada).

## 📚 Jornada de Compra (E2E)

- Navegação por catálogo e detalhes de produto.
- Adição de itens ao carrinho.
- Fluxo de Checkout completo.
- Validação de Deep Links (navegação direta).

Validações são realizadas em cada etapa crítica para garantir a integridade do processo.

---

# 🧪 Boas Práticas Aplicadas

- **Composition over Inheritance**: Componentes injetados nas telas.
- **Clean Code**: Linting rigoroso com Checkstyle (Google Standards) e SpotBugs.
- **Test Pyramid**: Combinação de testes de API e UI.
- **Observabilidade**: Logs estruturados SLF4J.

---

# 📊 Gestão de Riscos

## Principais Riscos Mitigados

- Flakiness em ambientes instáveis (CI/CD).
- Fragmentação de dispositivos (Android/iOS).
- Regressão visual não detectada.
- Quebra de contratos de API.

## Estratégias de Mitigação

- Execução em Cloud (Sauce Labs).
- Re-execução automática de testes falhos.
- Testes de API rápidos antes da suíte de UI.
- Checks de qualidade estática no pipeline.

---

# 📈 Resultados Alcançados

- **100%** de cobertura dos cenários críticos (Checkout, Login).
- Execução estável em múltiplos ambientes.
- Feedback rápido para o time de desenvolvimento.

---

# 🛠️ Tecnologias Utilizadas

- **Java 21** (Linguagem)
- **Appium 9.x** (Automação Mobile)
- **JUnit 5** (Runner e Asserções)
- **Maven** (Gerenciamento de Dependências)
- **Allure** (Relatórios)
- **Docker** (Infraestrutura)

---

# ▶️ Como Executar

## 1️⃣ Pré-requisitos

- Java 21+
- Maven 3.9+
- Appium Server 2.x
- Android Studio / Emulator ou Xcode / Simulator

## 2️⃣ Instalar dependências

```bash
mvn clean install -DskipTests
```

## 3️⃣ Configurar ambiente

Ajuste as propriedades em `src/main/resources/config.properties` ou passe via linha de comando.

## 4️⃣ Executar automação

🔹 **Local (Android):**

```bash
mvn test -Dplatform=Android
```

🔹 **Testes de API:**

```bash
mvn test -Dtest=LoginApiTest
```

🔹 **Infraestrutura Docker (Opcional):**

```bash
docker-compose up -d
```

---

# 📄 Relatórios

Após a execução, o relatório Allure pode ser gerado:

```bash
mvn allure:serve
```

O relatório contém:
- Status por teste
- Tempo de execução
- Screenshots de falhas
- Histórico de tendências

---

# 🚀 Diferenciais Técnicos

- **Arquitetura Staff Level**: Desenhada para escalabilidade e manutenção.
- **Qualidade de Código**: Zero violações de Checkstyle/SpotBugs.
- **Integração Cloud**: Pronta para rodar em Sauce Labs/BrowserStack.

---

# 🤝 Conclusão

Projeto demonstra competências avançadas em automação mobile, indo além do script básico e entregando uma plataforma robusta de qualidade.

---
Copyright © 2024-2026 Bruno Salzani. All Rights Reserved.
