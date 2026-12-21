# Decisões técnicas

Data: 21/12/2026

## Interface

O projeto usa Jetpack Compose com Material 3. A documentação marca RecyclerView em manutenção e recomenda Compose para novas interfaces. ([RecyclerView](https://developer.android.com/jetpack/androidx/releases/recyclerview))

As listas usarão chaves estáveis, estado mínimo por item e carregamento assíncrono de ícones. Isso não comprova fluidez; as metas da especificação ainda serão medidas em aparelho físico.

## Compilação

- AGP 9.5.3, Gradle 9.6.0, JDK 17 e Build Tools 36.0.0. ([Compatibilidade do AGP](https://developer.android.com/build/releases/gradle-plugin))
- `compileSdk 37.2`, com `minorApiLevel = 2`, e `targetSdk 36`. Compose 1.13 exige compilação com API 37.1, e as versões atuais de Core e Lifecycle exigem API 37. A documentação oficial permite compilar e definir o alvo em APIs diferentes. O AGP 9.5.3 supera o mínimo 9.4.0 exigido para API 37.2. ([Configuração de build](https://developer.android.com/build)) ([Compose November 2026](https://developer.android.com/blog/posts/jetpack-compose-november-2026-release)) ([Compatibilidade por API](https://developer.android.com/build/releases/about-agp))
- A tentativa anterior com `platforms;android-37` falhou. A CI usa `platforms;android-37.2`; a execução 13 validou a instalação, a compilação e o fluxo completo.
- `minSdk 26`, pendente de confirmação do aparelho de teste.
- Kotlin 2.2.10 pelo suporte integrado do AGP 9.5. O plugin `org.jetbrains.kotlin.android` não será aplicado, pois o suporte integrado já está ativo por padrão. ([Migração para Kotlin integrado](https://developer.android.com/build/migrate-to-built-in-kotlin))
- Plugin Compose 2.2.10, acompanhando a versão do Kotlin.
- Compose BOM 2026.12.00. A página oficial indica essa BOM como versão atual. ([Compose BOM](https://developer.android.com/jetpack/compose/bom))
- Material 3 1.5.0 e Compose UI 1.13.1 pela tabela de versões estáveis. ([Versões do Compose](https://developer.android.com/jetpack/androidx/releases/compose))
- Room 2.8.5 com KSP 2.3.16. A documentação do Room indica KSP para projetos Kotlin. ([Room](https://developer.android.com/jetpack/androidx/releases/room))
- Corrotinas 1.11.0, última versão estável encontrada; 1.12.0-rc01 foi rejeitada por ser pré-lançamento.

## Testes e CI

O desenvolvimento seguiu vermelho, verde e refatoração. A execução 6 parou em `checkDebugAarMetadata` porque as dependências exigem API 37 ou 37.1 e o projeto usava API 36. A execução 8 confirmou o RED dos testes unitários pela ausência das classes de núcleo; o job de testes da execução 9 validou o GREEN com testes unitários, lint e geração do APK. A execução 10 confirmou o RED dos testes instrumentados pela ausência das classes de produção.

A CI executa testes unitários, lint, `assembleDebug`, compilação dos testes instrumentados e testes no emulador. O APK e os relatórios ficam nos artifacts da execução. A execução 13 concluiu todo o fluxo com sucesso em 7 min 53 s.

O job instrumentado libera o KVM antes de iniciar o emulador, como recomendado pela documentação do executor. ([Android Emulator Runner](https://github.com/reactivecircus/android-emulator-runner/blob/v2.38.0/README.md)) O script `.github/scripts/run-instrumented-tests.sh` preserva o código de saída do Gradle e publica erros como anotações. Ele ficou em arquivo porque a execução 12 mostrou que o action executa cada linha inline separadamente, sem preservar variáveis entre elas. Naquela execução, o emulador inicializou em aproximadamente 39 s e os testes instrumentados terminaram com `BUILD SUCCESSFUL`; a falha foi somente no script de log. Testes locais com Gradle simulado validaram os retornos 0 e 42 e a ausência de falso erro para `0 failed`.

As actions usam tags exatas. O cache do Gradle usa o provider básico, sem serviço proprietário. ([Gradle Actions](https://github.com/gradle/actions/releases))

O job manual `wrapper` em `ci.yml` gera e versiona `gradlew`, `gradlew.bat` e os arquivos do wrapper na branch selecionada. Ele só executa quando a opção `bootstrap_wrapper` é marcada; não será executado em `main` nesta etapa.

## Pré-release v0.0.1

O job `release` publica a v0.0.1 somente em um push para `feat/launcher-v1` cujo commit contenha o marcador `[release v0.0.1]`, e somente depois do sucesso do job instrumentado. Ele baixa o APK da mesma execução com `actions/download-artifact` v8.0.2. ([Releases do action](https://github.com/actions/download-artifact/releases))

O script `.github/scripts/publish-release.sh` valida a versão, o APK, o commit e as notas, recusa uma release existente e publica como pré-release no SHA validado. Testes locais com GitHub CLI simulado cobriram versão inválida, APK ausente, commit inválido, release duplicada, falha de publicação e integridade do anexo. Não há assinatura de produção, publicação em loja ou merge em `main`.

A execução 14 concluiu todo o fluxo com sucesso em 8 min 1 s e publicou a [v0.0.1](https://github.com/joaoldsxyzbr/jlds-launcher/releases/tag/v0.0.1) em 21/12/2026. A tag aponta para o commit `673e6893a03df0b176829e226d86cbc50e5e047d`. O anexo `jlds-launcher-v0.0.1-debug.apk` tem 13,7 MB e SHA-256 `055c18c85292eb94979fadcd22b97a55c16ab038b5954b2057fe75e9e9e23780`.

## Privacidade

O app não declarará permissão de internet, anúncios ou telemetria. A visibilidade de pacotes usará `<queries>` com a intent de apps iniciáveis e será validada antes de considerar qualquer permissão ampla. ([Visibilidade de pacotes](https://developer.android.com/training/package-visibility/declaring))

## Riscos em aberto

- Compose precisa ser medido com 200 apps e ícones reais; a escolha da biblioteca não garante 60 fps.
- Arrastar e soltar pode conflitar com rolagem e acessibilidade; haverá botão alternativo para abrir a gaveta e ações por menus de toque longo.
- O aparelho físico, a versão mínima definitiva e os identificadores de publicação continuam pendentes.
