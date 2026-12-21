# Especificação do Launcher Android v1

Status: aprovada em 21/12/2026, com revisões técnicas para Compose e compilação com API 37.2
Data: 21/12/2026

## 1. Resumo executivo

Criar um launcher Android nativo, minimalista e moderno, com código-fonte aberto. A referência de estilo é Smart Launcher, mas a implementação, os desenhos e os recursos visuais serão originais.

Repositório: [joaoldsxyzbr/jlds-launcher](https://github.com/joaoldsxyzbr/jlds-launcher). Nome de trabalho: JLDS Launcher.

A v1 atende João em um aparelho Android pessoal. Premissa assumida: o escopo intermediário inclui o essencial, portanto terá tela inicial, gaveta, busca, pastas e gestos.

A entrega prevista é o projeto-fonte, testes, documentação e um APK de depuração gerado pela CI. O código será enviado apenas à branch de feature autorizada. Não haverá merge em `main` ou publicação em lojas sem autorização explícita.

## 2. Objetivos e não objetivos

Objetivos:

- Permitir abrir apps com poucos toques e sem travamentos perceptíveis no aparelho de referência.
- Oferecer gaveta alfabética, busca tolerante a acentos, pastas persistentes e dois gestos simples.
- Manter dados apenas no aparelho, sem contas, anúncios ou telemetria.
- Disponibilizar o código sob licença open source, proposta inicial MIT.
- Começar pelos testes e registrar decisões em `docs`.

Não objetivos da v1:

- Widgets, pacotes de ícones, temas personalizados e loja de suplementos.
- Apps ocultos, bloqueio com senha, perfis de trabalho e sincronização em nuvem.
- Gestos para bloquear a tela ou abrir a central de notificações.
- Cópia de código, ícones, nomes ou outros recursos do Smart Launcher.
- Assinatura de versão de produção, publicação na Play Store e merge em `main` sem autorização explícita.

## 3. Decisões técnicas propostas

- Linguagem e interface: Kotlin nativo, Jetpack Compose, ViewModel, StateFlow e corrotinas. RecyclerView está em manutenção e a documentação recomenda Compose para novas interfaces. ([RecyclerView](https://developer.android.com/jetpack/androidx/releases/recyclerview))
- Dados locais: Room para favoritos, barra inferior (dock) e pastas; preferências simples para configurações.
- Compatibilidade: `minSdk 26` (Android 8.0), sujeito à confirmação do aparelho; `compileSdk 37.2` com `minorApiLevel = 2`, `targetSdk 36`, AGP 9.5.3, Gradle 9.6.0 e JDK 17. Compose 1.13 exige API 37.1 para compilação. Compilar em 37.2 não altera o comportamento de execução definido pelo `targetSdk` nem reduz a compatibilidade indicada pelo `minSdk`. ([Configuração de build](https://developer.android.com/build)) ([Compose November 2026](https://developer.android.com/blog/posts/jetpack-compose-november-2026-release)) ([Compatibilidade por API](https://developer.android.com/build/releases/about-agp))
- Lista de apps: `LauncherApps` e declaração mínima de visibilidade no `AndroidManifest.xml`. A atividade principal terá as categorias `HOME` e `DEFAULT`, padrão exigido para um app de tela inicial. ([Guia de dispositivos Android](https://developer.android.com/work/dpc/dedicated-devices/cookbook))
- Privacidade: evitar `QUERY_ALL_PACKAGES` e usar `<queries>` com a assinatura de intent necessária. A documentação recomenda a menor visibilidade possível. ([Visibilidade de pacotes](https://developer.android.com/training/package-visibility/declaring))
- Fluidez: ícones carregados fora da thread principal, cache com limite, ícones temporários e listas preguiçosas com chaves estáveis. Quadros de 60 fps dispõem de aproximadamente 16 ms; a meta será medida, não presumida. ([Android Developers](https://developer.android.com/topic/performance/issues/render))
- Testes: testes unitários primeiro para busca, pastas e classificação de gestos; testes instrumentados para manifest, abertura de apps e persistência.

## 4. Requisitos funcionais

RF-01: A tela inicial deve exibir o papel de parede do sistema, uma grade de favoritos e um dock com até cinco apps.

RF-02: O app deve poder ser escolhido como tela inicial padrão pelas configurações do Android.

RF-03: A gaveta deve listar os apps iniciáveis do perfil atual, com ícone e nome, em ordem alfabética, e atualizar após instalações e remoções.

RF-04: A busca deve filtrar por nome, ignorar maiúsculas e acentos, e abrir o app selecionado.

RF-05: O usuário deve criar uma pasta arrastando um ícone sobre outro, renomeá-la, adicionar ou remover apps e excluí-la.

RF-06: Deslizar para cima na tela inicial deve abrir ou fechar a gaveta. Deslizar para baixo deve abrir a busca. O botão voltar deve fechar gaveta, busca ou pasta antes de sair.

RF-07: Um toque em um app deve abri-lo. Se o app tiver sido removido, o launcher deve informar o erro e atualizar a lista sem fechar.

RF-08: Favoritos, dock, pastas e configurações devem ser restaurados após reinício do aparelho ou morte do processo.

## 5. Requisitos não funcionais

Desempenho, com 200 apps e aparelho de referência a confirmar:

- Tela inicial interativa em até 1,5 s no percentil 95 de inicializações a frio.
- Gaveta interativa em até 300 ms no percentil 95, com ícones já carregados; ícones temporários são aceitos durante a carga inicial.
- Rolagem da gaveta com percentil 95 de quadros em até 16,7 ms em tela de 60 Hz e nenhum quadro congelado de 700 ms ou mais durante teste automatizado de cinco minutos.
- Nenhuma consulta ao Room, decodificação de ícone ou operação de rede na thread principal, responsável pela interface.
- Cache de ícones limitado a 32 MB, com liberação sob pressão de memória.

Essas são metas de engenharia para a v1, não garantias já validadas.

Privacidade e segurança:

- Sem permissão de internet, anúncios, coleta de uso ou envio de dados.
- Somente os dados locais necessários ao funcionamento.
- Nenhuma permissão ampla de visibilidade de pacotes sem evidência de necessidade e revisão de política.

Acessibilidade:

- Áreas de toque de pelo menos 48 dp.
- Descrições de conteúdo e ordem de foco adequados ao TalkBack.
- Layout sem cortes com escala de fonte de até 1,3.
- Suporte aos temas claro e escuro do sistema.

Manutenibilidade:

- Código-fonte, `README`, licença, `docs` e testes incluídos.
- Dependências com licenças compatíveis e versões fixadas.

## 6. Critérios de aceite

CA-01, RF-01 e RF-02: Dado o app instalado, quando o usuário o escolher como tela inicial, então o botão Home deve abrir o launcher com papel de parede, favoritos e dock.

CA-02, RF-03: Dados 200 apps iniciáveis, quando a gaveta abrir, então todos devem aparecer ordenados; ao instalar ou remover um app, a lista deve mudar sem reiniciar o launcher.

CA-03, RF-04: Dado um app chamado “Câmera”, quando o usuário buscar “camera”, então o app deve aparecer; ao tocar no resultado, ele deve abrir.

CA-04, RF-05: Dados dois ícones, quando um for arrastado sobre o outro, então uma pasta deve ser criada; renomear, adicionar, remover e excluir deve persistir após reinício.

CA-05, RF-06: Dada a tela inicial parada, quando ocorrer um deslize acima do limiar, então a ação correspondente deve ocorrer; rolar a gaveta ou usar o botão voltar não deve disparar ações incorretas.

CA-06, RF-07: Dado um atalho válido, quando ele for tocado, então o app correto deve abrir; dado um app removido, então deve haver uma mensagem e atualização da lista, sem crash.

CA-07, RF-08: Dados favoritos, dock e pastas personalizados, quando o processo for morto e o aparelho reiniciado, então o estado deve ser restaurado sem duplicações ou perdas.

CA-08, acessibilidade: Dado TalkBack ativo e fonte em 1,3, quando o usuário navegar pela tela inicial e gaveta, então todos os controles devem ter foco, descrição e texto visível sem cortes.

## 7. Riscos e mitigações

- Fabricantes podem alterar a seleção do launcher padrão. Mitigação: testar no aparelho real e documentar o caminho das configurações.
- A visibilidade de pacotes pode ocultar apps. Mitigação: validar `LauncherApps` e `<queries>` em versões reais antes de considerar qualquer permissão ampla.
- Ícones podem causar travamentos e consumo excessivo de memória. Mitigação: carga assíncrona, cache limitado, ícones temporários e testes com 200 apps.
- Gestos podem conflitar com rolagem e navegação do sistema. Mitigação: limiar de toque, cancelamento correto e testes instrumentados.
- Arrastar ícones pode perder ou duplicar dados. Mitigação: identificadores estáveis, transações no Room e teste de morte do processo.
- A referência visual pode gerar cópia indevida. Mitigação: código e recursos originais, sem reutilizar ativos do Smart Launcher.
- O ambiente pode não ter Android SDK. Mitigação: verificar o ambiente antes de prometer um APK e declarar qualquer validação não executada.

## 8. Questões em aberto

- Nome comercial final e `applicationId`: A CONFIRMAR antes de publicar. Serão usados “JLDS Launcher” e `br.joaoldsxyz.jldslauncher` como valores de trabalho.
- Modelo do aparelho, versão do Android e meta de fluidez: A CONFIRMAR. A proposta atual usa `minSdk 26` e testes em 60 Hz.
- Licença MIT: premissa assumida na aprovação da v1.
- Gestos: para cima abre a gaveta e para baixo abre a busca.
- Criação de pastas por arrastar e soltar: confirmada no escopo intermediário.
- APK de depuração incluído na entrega pela CI: premissa assumida; APK assinado para produção fica fora da v1.