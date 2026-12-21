# JLDS Launcher

Launcher Android nativo, minimalista e moderno, com código-fonte aberto. O projeto usa Kotlin e Jetpack Compose, não coleta dados e não solicita acesso à internet.

Status: v1 em desenvolvimento na branch `feat/launcher-v1`. A fluidez ainda precisa ser validada em aparelho físico.

## Requisitos

- JDK 17.
- Android SDK Platform 37.2 para compilar; `targetSdk` permanece em 36.
- Android SDK Build Tools 36.0.0.
- Gradle 9.6.0. O wrapper será versionado pelo fluxo manual de CI.

## Verificar o projeto

A CI executa testes unitários, lint, geração do APK de depuração e testes instrumentados em emulador. Os resultados e o APK ficam disponíveis nos artifacts da execução.

## Escopo da v1

Tela inicial com favoritos e dock, gaveta alfabética, busca sem sensibilidade a acentos, pastas, gestos, persistência local e suporte aos temas claro e escuro do sistema.

## Documentação

A especificação e as decisões técnicas ficam em `docs`.

## Licença

MIT. Consulte o arquivo `LICENSE`.
