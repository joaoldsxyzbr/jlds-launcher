# Decisões técnicas

Data: 21/12/2026

## Interface

O projeto usa Jetpack Compose com Material 3. A documentação marca RecyclerView em manutenção e recomenda Compose para novas interfaces. ([RecyclerView](https://developer.android.com/jetpack/androidx/releases/recyclerview))

As listas usarão chaves estáveis, estado mínimo por item e carregamento assíncrono de ícones. Isso não comprova fluidez; as metas da especificação ainda serão medidas em aparelho físico.

## Compilação

- AGP 9.5.3, Gradle 9.6.0, JDK 17 e Build Tools 36.0.0. ([Compatibilidade do AGP](https://developer.android.com/build/releases/gradle-plugin))
- `compileSdk 36` e `targetSdk 36` nesta etapa. O AGP suporta até API 37, mas o runner não encontrou `platforms;android-37`; a página de plataformas lista API 36 como a versão estável mais recente. ([SDK Platform](https://developer.android.com/studio/releases/platforms.html))
- `minSdk 26`, pendente de confirmação do aparelho de teste.
- Kotlin 2.2.10 pelo suporte integrado do AGP 9.5. O plugin `org.jetbrains.kotlin.android` não será aplicado, pois o suporte integrado já está ativo por padrão. ([Migração para Kotlin integrado](https://developer.android.com/build/migrate-to-built-in-kotlin))
- Plugin Compose 2.2.10, acompanhando a versão do Kotlin.
- Compose BOM 2026.12.00. A página oficial indica essa BOM como versão atual. ([Compose BOM](https://developer.android.com/jetpack/compose/bom))
- Material 3 1.5.0 e Compose UI 1.13.1 pela tabela de versões estáveis. ([Versões do Compose](https://developer.android.com/jetpack/androidx/releases/compose))
- Room 2.8.5 com KSP 2.3.16. A documentação do Room indica KSP para projetos Kotlin. ([Room](https://developer.android.com/jetpack/androidx/releases/room))
- Corrotinas 1.11.0, última versão estável encontrada; 1.12.0-rc01 foi rejeitada por ser pré-lançamento.

## Testes e CI

O desenvolvimento seguirá vermelho, verde e refatoração. O primeiro commit contém configuração e testes, sem as classes de produção; a CI deve falhar pela ausência dessas classes. Os commits seguintes implementam o mínimo para fazer os testes passarem.

A CI executa testes unitários, lint, `assembleDebug` e testes instrumentados em emulador. O APK e os relatórios ficam nos artifacts da execução.

As actions usam tags exatas. O cache do Gradle usa o provider básico, sem serviço proprietário. ([Gradle Actions](https://github.com/gradle/actions/releases))

O job manual `wrapper` em `ci.yml` gera e versiona `gradlew`, `gradlew.bat` e os arquivos do wrapper na branch selecionada. Ele só executa quando a opção `bootstrap_wrapper` é marcada; não será executado em `main` nesta etapa.

## Privacidade

O app não declarará permissão de internet, anúncios ou telemetria. A visibilidade de pacotes usará `<queries>` com a intent de apps iniciáveis e será validada antes de considerar qualquer permissão ampla. ([Visibilidade de pacotes](https://developer.android.com/training/package-visibility/declaring))

## Riscos em aberto

- Compose precisa ser medido com 200 apps e ícones reais; a escolha da biblioteca não garante 60 fps.
- Arrastar e soltar pode conflitar com rolagem e acessibilidade; haverá botão alternativo para abrir a gaveta e ações por menus de toque longo.
- O aparelho físico, a versão mínima definitiva e os identificadores de publicação continuam pendentes.
