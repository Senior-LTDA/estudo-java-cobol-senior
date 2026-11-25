# Setup do Ambiente de Estudos — Java 25, Spring Boot 4.2.0 e COBOL/Mainframe

**Atualizado em 20 de novembro de 2026**

**Sistema considerado:** Linux Mint 22.x (base Ubuntu 24.04), terminal Bash e arquitetura x86-64.

**Objetivo:** preparar um ambiente único para estudar as trilhas finais, testar VS Code, IntelliJ IDEA e Eclipse e praticar COBOL localmente e no IBM Z.

---

## 1. O que será instalado

| Componente | Uso | Versão/decisão |
| --- | --- | --- |
| JDK | Compilar e executar Java | Java 25 LTS |
| Maven | Build, dependências e testes | Versão atual compatível; priorizar Maven Wrapper por projeto |
| Git | Versionamento | Recomendado desde a Fase 0 |
| VS Code | Editor leve e extensível | Extensões Java, Spring e IBM Z |
| IntelliJ IDEA | IDE Java completa | Distribuição unificada; recursos essenciais gratuitos e recursos avançados por assinatura |
| Eclipse IDE | IDE Java tradicional | Eclipse 2026-09 + Spring Tools 5.4 |
| Docker Engine + Compose | PostgreSQL, Redis, Kafka, IBM MQ e outros laboratórios | Usar instalação existente; validar antes de instalar novamente |
| GnuCOBOL | Compilar e executar COBOL no Linux | GnuCOBOL 3.2 para alinhar à trilha |
| IBM Z Xplore | Praticar recursos reais de z/OS | Plataforma IBM gratuita, mediante cadastro |

**Regra de compatibilidade:** o `pom.xml` define o projeto; o Maven Wrapper (`./mvnw`) define a execução do build; o JDK 25 é a versão de linguagem usada nos exercícios. Não deixe cada IDE escolher uma versão diferente.

## 2. Preparar o Linux Mint

Atualize os índices e instale ferramentas básicas:

```bash
sudo apt update
sudo apt upgrade -y

sudo apt install -y \
  curl \
  wget \
  unzip \
  zip \
  git \
  build-essential \
  ca-certificates
```

Confira o sistema e a arquitetura:

```bash
cat /etc/linuxmint/info
uname -m
```

O restante deste tutorial considera `x86_64`. Se `uname -m` retornar `aarch64`, escolha os instaladores ARM64 nas páginas oficiais.

## 3. Instalar o JDK 25 com SDKMAN!

O SDKMAN! facilita instalar e alternar versões do JDK sem depender da versão Java fornecida pelo repositório da distribuição.

### 3.1 Instalar SDKMAN!

```bash
curl -s "https://get.sdkman.io" | bash
```

Feche e abra o terminal ou carregue o SDKMAN! na sessão atual:

```bash
source "$HOME/.sdkman/bin/sdkman-init.sh"
sdk version
```

### 3.2 Encontrar e instalar uma distribuição JDK 25

Liste as distribuições disponíveis:

```bash
sdk list java
```

Localize uma distribuição estável da linha **25**, por exemplo Eclipse Temurin (`tem`). Copie o identificador exato que aparecer na listagem. Não copie o texto de exemplo literalmente: o identificador inclui a versão de atualização e o fornecedor.

Instale usando o identificador encontrado:

```bash
sdk install java IDENTIFICADOR_EXATO_DA_LISTA
```

Torne-a a versão padrão:

```bash
sdk default java IDENTIFICADOR_EXATO_DA_LISTA
```

Confira:

```bash
java -version
javac -version
which java
printf 'JAVA_HOME=%s\n' "$JAVA_HOME"
```

Os comandos `java` e `javac` devem apontar para um JDK da linha 25. O SDKMAN! configura o ambiente nos terminais Bash iniciados após sua instalação.

### 3.3 (Opcional) Fixar o JDK por projeto

Para projetos que precisem declarar a versão do SDKMAN! usada, entre no diretório do projeto e execute:

```bash
sdk env init
```

Edite o arquivo `.sdkmanrc` gerado para usar o identificador Java 25 instalado. Depois:

```bash
sdk env install
sdk env
```

O arquivo `.sdkmanrc` deve ser versionado quando a equipe concordar em padronizar a distribuição do JDK. Caso contrário, documente a versão exigida no README e evite impor o fornecedor a outros desenvolvedores.

## 4. Maven: instalação global e Wrapper

O Spring Boot 4.2.0 aceita Maven 3.6.3 ou superior. Para este setup, o Maven global é útil para comandos gerais, mas **os projetos devem ser construídos preferencialmente pelo Maven Wrapper**, que acompanha cada repositório.

Instale o Maven global pelo SDKMAN!:

```bash
sdk install maven
mvn -version
```

Na saída, confira se o Maven está usando Java 25. Se não estiver, verifique `JAVA_HOME`, `PATH` e a inicialização do SDKMAN!.

**Por que usar `./mvnw` nos projetos?** O Wrapper fixa a versão do Maven definida pelo repositório e reduz diferenças entre máquinas. Em um projeto com Wrapper, use:

```bash
./mvnw -version
./mvnw clean test
./mvnw package
```

No Linux, o script deve ser executável. Se necessário:

```bash
chmod +x mvnw
```

## 5. Instalar e configurar as três IDEs

Instale as três e compare-as com o mesmo projeto. Não crie uma cópia de cada projeto para cada IDE: abra sempre o mesmo diretório.

### 5.1 Visual Studio Code

Baixe o pacote `.deb` apropriado em:

- https://code.visualstudio.com/

Abra o arquivo baixado pelo gerenciador de pacotes ou instale pelo terminal, ajustando o nome do arquivo:

```bash
cd ~/Downloads
sudo apt install ./code_*.deb
```

Se já estiver instalado, não precisa reinstalar.

Abra o VS Code e instale estas extensões pelo painel Extensions (`Ctrl + Shift + X`):

**Java e Spring:**

1. `Extension Pack for Java` — linguagem, navegação, depuração, testes e Maven.
2. `Spring Boot Extension Pack` — ferramentas Spring, Initializr e painel para iniciar/parar aplicações.
3. `SonarQube for IDE` — análise estática e feedback de qualidade.
4. `YAML` — edição de arquivos YAML.

**Ferramentas gerais (opcionais):**

1. `Docker` — visualizar e operar containers.
2. `GitLens` — histórico e contexto do Git.

**COBOL/Mainframe:**

1. `IBM Z Open Editor` — edição e suporte a linguagens IBM Z, incluindo COBOL.
2. `Zowe Explorer` — navegar e trabalhar com recursos z/OS quando houver perfil/acesso IBM Z configurado.

Depois, pressione `Ctrl + Shift + P`, execute `Java: Configure Java Runtime` e confira que o JDK 25 aparece como runtime do projeto. Se necessário, informe o caminho retornado por:

```bash
readlink -f "$HOME/.sdkman/candidates/java/current"
```

Não confunda o JDK usado pelo servidor de linguagem da extensão com o JDK de destino do projeto. Para esta trilha, o projeto deve compilar com Java 25.

### 5.2 IntelliJ IDEA

Baixe o IntelliJ IDEA para Linux:

- https://www.jetbrains.com/idea/download/

A recomendação da JetBrains é usar o Toolbox App para instalar e atualizar o IntelliJ. Evite instalar uma versão antiga de Community Edition a partir de repositórios de terceiros: a JetBrains unificou a distribuição a partir da linha 2025.3. A funcionalidade essencial é gratuita; recursos avançados podem exigir assinatura, após o período de avaliação.

Na primeira abertura:

1. Selecione **New Project** para criar um projeto novo ou **Open** para abrir uma pasta existente.
2. Em **Project Structure**, configure o **Project SDK** para o JDK 25 instalado pelo SDKMAN!.
3. Configure o nível da linguagem do projeto para **25**.
4. Em **Settings → Build, Execution, Deployment → Build Tools → Maven**, confira o JDK usado pelo importador e pelo runner do Maven.
5. Para projetos com Wrapper, configure o Maven para utilizar o **Maven Wrapper** (`mvnw`) quando disponível.

O IntelliJ deve usar o mesmo JDK 25 do terminal. O runtime interno que executa a IDE não substitui o JDK do projeto.

### 5.3 Eclipse IDE

Baixe **Eclipse IDE for Java Developers** na página oficial:

- https://www.eclipse.org/downloads/packages/

A página também oferece o Eclipse Installer. Para Java, o pacote **Eclipse IDE for Java Developers** já inclui Java Development Tools, integração Git e integração Maven.

Para suporte Spring, instale o Spring Tools:

- https://spring.io/tools/

Você pode baixar a distribuição Spring Tools for Eclipse, que já vem preparada, ou instalar o Spring Tools no Eclipse pelo **Help → Eclipse Marketplace** pesquisando `Spring Tools`. A versão Spring Tools 5.4.0 foi atualizada para o Eclipse 2026-09.

Configure o JDK:

1. Acesse **Window → Preferences → Java → Installed JREs**.
2. Clique em **Add → Standard VM**.
3. Informe o diretório do JDK 25:
    
    ```bash
    readlink -f "$HOME/.sdkman/candidates/java/current"
    ```
    
4. Marque o JDK 25 como padrão do workspace.
5. Em **Java → Compiler**, confira o nível de conformidade `25`.
6. Ao importar um projeto Maven, escolha **File → Import → Maven → Existing Maven Projects** e selecione a pasta que contém `pom.xml`.

### 5.4 Evitar configurações divergentes entre IDEs

Para todos os projetos Java da trilha:

- JDK de projeto: 25.
- Linguagem/compilação: 25.
- Build: Maven.
- Fonte de verdade das dependências: `pom.xml`.
- Build preferencial: `./mvnw`.
- Testes preferenciais: `./mvnw test`.

Não marque opções próprias de uma IDE que alterem o projeto sem refletir a mudança no `pom.xml`.

## 6. Criar a estrutura de pastas dos estudos

No terminal:

```bash
mkdir -p ~/estudos/java/{fundamentos-java,poo,collections,concurrency,spring-boot,software-engineering,capstone}
mkdir -p ~/estudos/cobol/{fundamentos,arquivos,jcl,db2,cics,mq,modernizacao}
mkdir -p ~/estudos/materiais/anotacoes
mkdir -p ~/estudos/laboratorios/{docker,postgres,redis,kafka,ibm-mq}
```

Estrutura sugerida:

```
~/estudos/
├── java/
│   ├── fundamentos-java/
│   ├── poo/
│   ├── collections/
│   ├── concurrency/
│   ├── spring-boot/
│   ├── software-engineering/
│   └── capstone/
├── cobol/
│   ├── fundamentos/
│   ├── arquivos/
│   ├── jcl/
│   ├── db2/
│   ├── cics/
│   ├── mq/
│   └── modernizacao/
├── materiais/
│   └── anotacoes/
└── laboratorios/
    ├── docker/
    ├── postgres/
    ├── redis/
    ├── kafka/
    └── ibm-mq/
```

Copie as duas trilhas finais para `~/estudos/materiais/`. Mantenha os projetos em seus diretórios e não dentro da pasta de instalação de uma IDE.

## 7. Primeiro laboratório Java puro — Fase 0

Este projeto não usa Spring. Ele serve para os fundamentos da linguagem e para comparar as três IDEs.

### 7.1 Criar o projeto

```bash
cd ~/estudos/java/fundamentos-java
git init
mkdir -p src/main/java/br/com/estudos
```

Crie `src/main/java/br/com/estudos/Main.java`:

```java
package br.com.estudos;

public class Main {
    public static void main(String[] args) {
        String nome = "Estudante Java";
        System.out.println("Olá, " + nome);
    }
}
```

Crie `pom.xml`:

```xml
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>
    <groupId>br.com.estudos</groupId>
    <artifactId>fundamentos-java</artifactId>
    <version>1.0-SNAPSHOT</version>

    <properties>
        <maven.compiler.release>25</maven.compiler.release>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>

    <build>
        <plugins>
            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-compiler-plugin</artifactId>
                <version>3.14.1</version>
                <configuration>
                    <release>25</release>
                </configuration>
            </plugin>
        </plugins>
    </build>
</project>
```

Compile e execute:

```bash
mvn clean compile
java -cp target/classes br.com.estudos.Main
```

Saída esperada:

```
Olá, Estudante Java
```

### 7.2 Abrir o mesmo projeto nas três IDEs

- VS Code: `code ~/estudos/java/fundamentos-java`.
- IntelliJ: **File → Open** e escolha a pasta `fundamentos-java`.
- Eclipse: **File → Import → Maven → Existing Maven Projects**.

Faça o teste nas três. Não copie a pasta. O conteúdo deve continuar igual.

### 7.3 Checklist para comparar as IDEs

Em cada IDE, faça as mesmas tarefas:

- Criar uma classe e um pacote.
- Navegar até a declaração de um método.
- Renomear um método e verificar as referências.
- Criar breakpoint, usar Step Over/Into e inspecionar variáveis.
- Executar um teste JUnit quando ele for adicionado.
- Identificar e corrigir erro de compilação.
- Executar `mvn clean test` no terminal integrado ou na view Maven.

Avalie navegação, refatoração, depuração, importação Maven, consumo de memória e conforto de uso. Não escolha apenas pela aparência.

## 8. Criar o primeiro projeto Spring Boot 4.2.0

A Fase 0 de Java deve ser estudada em Java puro. Só comece a usar Spring Boot quando a trilha chegar à fase correspondente.

### 8.1 Gerar o projeto no Spring Initializr

Acesse:

- https://start.spring.io/

Escolha:

| Campo | Valor |
| --- | --- |
| Project | Maven |
| Language | Java |
| Spring Boot | **4.2.0** |
| Group | `br.com.estudos` |
| Artifact | `spring-lab` |
| Name | `spring-lab` |
| Package name | `br.com.estudos.springlab` |
| Packaging | Jar |
| Java | **25** |

Para o primeiro laboratório, selecione apenas dependências que serão usadas imediatamente, por exemplo:

- Spring Web (para criar endpoint HTTP).
- Validation (para validar entradas).
- Spring Boot Actuator (para observar a aplicação).

JPA, PostgreSQL, Security, Redis, Kafka, Spring Batch e outras dependências devem entrar quando a fase da trilha pedir. Isso mantém o primeiro projeto simples e evita adicionar componentes antes de entender o motivo.

Baixe o ZIP, extraia para:

```
~/estudos/java/spring-boot/spring-lab
```

Abra a mesma pasta nas três IDEs. O projeto gerado deve conter `pom.xml` e, normalmente, `mvnw` / `mvnw.cmd`.

### 8.2 Validar o projeto no terminal

```bash
cd ~/estudos/java/spring-boot/spring-lab
chmod +x mvnw
./mvnw -version
./mvnw clean test
./mvnw spring-boot:run
```

Se a aplicação iniciar, acesse `http://localhost:8080`. Ainda não haverá uma página ou rota personalizada.

Crie um endpoint simples em uma classe `HelloController.java` no pacote base ou em um subpacote:

```java
package br.com.estudos.springlab;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Olá, Spring Boot 4.2.0!";
    }
}
```

Com a aplicação em execução, teste:

```bash
curl http://localhost:8080/hello
```

Resultado esperado:

```
Olá, Spring Boot 4.2.0!
```

Pare a aplicação com `Ctrl + C`. Faça também o build empacotado:

```bash
./mvnw clean package
```

O nome exato do JAR estará dentro de `target/`. Execute-o com:

```bash
java -jar target/NOME-DO-ARQUIVO.jar
```

### 8.3 Atenção às versões e migrações

Na data deste documento, Spring Boot 4.2.0 é a versão GA recém-publicada. Spring Boot 4.1.3 também está disponível como atualização da linha 4.1. O material da trilha deve permanecer alinhado ao Boot 4.2.0, e a comparação/migração a partir da linha 4.1 serve como exercício de atualização.

O Boot 4.2.0 descontinua o suporte a `RestTemplate` e `TestRestTemplate` no ecossistema Spring Boot, favorecendo `RestClient` e `RestTestClient`. Ao estudar código legado ou exemplos antigos, confira a versão do Spring Boot antes de copiar APIs.

## 9. Docker e serviços de laboratório

Não instale Docker novamente se já estiver funcionando. Verifique:

```bash
docker --version
docker compose version
docker run --rm hello-world
```

Se o Docker não estiver instalado, siga a documentação oficial de instalação do Docker Engine para Ubuntu e confira a compatibilidade com a base Ubuntu do seu Linux Mint:

- https://docs.docker.com/engine/install/ubuntu/

Não é necessário iniciar PostgreSQL, Redis, Kafka e IBM MQ no primeiro dia. Eles serão instalados/ativados por laboratório, quando aparecerem na trilha. Prefira `compose.yaml` por laboratório, com volumes nomeados e credenciais locais de desenvolvimento — nunca reutilize senhas reais.

## 10. Ambiente COBOL local — GnuCOBOL 3.2

A trilha usa GnuCOBOL 3.2. Atenção: no Ubuntu 24.04 (base do Mint 22.x), o pacote `gnucobol3` dos repositórios Ubuntu é da linha 3.1.2. Portanto, instalar o pacote pelo APT pode não entregar exatamente a versão prevista na trilha.

### 10.1 Instalar dependências de compilação

```bash
sudo apt update
sudo apt install -y \
  build-essential \
  wget \
  tar \
  libgmp-dev \
  libdb-dev \
  libncurses-dev \
  libreadline-dev
```

### 10.2 Baixar e compilar GnuCOBOL 3.2

O guia do projeto documenta a compilação do código-fonte. Baixe a versão 3.2 no SourceForge:

- https://sourceforge.net/projects/gnucobol/files/gnucobol/3.2/gnucobol-3.2.tar.gz/download

No terminal:

```bash
mkdir -p ~/src
cd ~/src
wget -O gnucobol-3.2.tar.gz \
  https://sourceforge.net/projects/gnucobol/files/gnucobol/3.2/gnucobol-3.2.tar.gz/download

tar -xzf gnucobol-3.2.tar.gz
cd gnucobol-3.2
./configure
make -j"$(nproc)"
make check
make test
sudo make install
sudo ldconfig
```

Os testes podem levar algum tempo. Não pule `make check` e `make test`: são verificações da compilação antes da instalação. Se `./configure` indicar dependência ausente, instale a biblioteca de desenvolvimento indicada e execute `./configure` novamente.

Confira:

```bash
cobc --version
which cobc
```

A primeira linha deve indicar GnuCOBOL 3.2. Caso ainda apareça 3.1.2, verifique a prioridade do `PATH` e se há outra instalação em `/usr/bin` ou `/usr/local/bin`.

### 10.3 Primeiro programa COBOL

Crie uma pasta:

```bash
mkdir -p ~/estudos/cobol/fundamentos
cd ~/estudos/cobol/fundamentos
```

Crie `OLA.cob` mantendo o alinhamento do formato fixo:

```
       IDENTIFICATION DIVISION.
       PROGRAM-ID. OLA.
       PROCEDURE DIVISION.
           DISPLAY "OLA, COBOL!"
           STOP RUN.
```

Compile e execute:

```bash
cobc -x -fixed OLA.cob -o ola
./ola
```

Saída esperada:

```
OLA, COBOL!
```

```bash
cobc -x -fixed -debug OLA.cob -o ola
```

Para praticar verificações de depuração em exercícios locais:

O GnuCOBOL serve para a linguagem e para parte dos laboratórios locais. Ele **não** transforma Linux em z/OS e não executa JCL, DFSORT, CICS ou Db2 for z/OS.

## 11. Praticar Mainframe real com IBM Z Xplore

Cadastre-se gratuitamente:

- https://www.ibm.com/br-pt/products/z/resources/zxplore

Use a plataforma para avançar nos desafios de datasets, JCL, COBOL, VSAM, Db2 e outros tópicos disponibilizados no ambiente. A plataforma é baseada em desafios e não exige experiência prévia.

A trilha diferencia os exercícios que podem ser feitos com GnuCOBOL local daqueles que exigem z/OS. Não assuma que um container Linux, GnuCOBOL ou Db2 LUW substitui Db2 for z/OS, CICS ou VSAM.

Para usar VS Code com um ambiente IBM Z, configure Zowe Explorer e IBM Z Open Editor conforme as instruções e credenciais do IBM Z Xplore ou do ambiente Mainframe ao qual você tenha acesso.

## 12. Git: padrão desde o primeiro exercício

Configure seu identificador uma vez (substitua os valores de exemplo pelos seus):

No início de cada projeto:

```bash
git config --global user.name "Seu Nome"
git config --global user.email "seu-email@example.com"
git config --global init.defaultBranch main
```

```bash
git init
git status
```

Faça commits pequenos, por assunto, e evite incluir:

- senhas, tokens, chaves privadas e arquivos `.env` com segredos;
- arquivos gerados (`target/`, binários COBOL, caches de IDE);
- dados pessoais ou dados reais de clientes.

Crie um `.gitignore` adequado a Java/Maven, sua IDE e COBOL. Cada projeto deve ter um README com objetivo, pré-requisitos, comandos para compilar/testar/executar e decisões relevantes.

## 13. Como estudar usando as trilhas

### Java

1. Leia a Fase 0 e faça o Teste de Nivelamento. Como você já programa em PHP, pode avançar à Fase 1 se demonstrar domínio dos fundamentos; faça o Projeto 0 como aquecimento.
2. Faça os exercícios na ordem, do fácil ao difícil. Não pule o exercício difícil apenas porque o código compila: documente decisões, testes e trade-offs.
3. Antes de Spring, trabalhe Java puro. Use o projeto `fundamentos-java` para os módulos iniciais.
4. Ao chegar a Spring Boot, gere projetos pelo Initializr com Java 25 e Spring Boot 4.2.0. Use Maven Wrapper.
5. Abra o mesmo projeto no VS Code, IntelliJ e Eclipse para compará-los.

### COBOL/Mainframe

1. Percorra a Fase 0 usando GnuCOBOL 3.2 local.
2. Na Fase 1, comece a estudar z/OS, TSO/ISPF, EBCDIC e ferramentas; use IBM Z Xplore para os exercícios que exigem Mainframe real.
3. Em cada fase, identifique o ambiente indicado no Mapa de Ambientes da trilha.
4. Não trate GnuCOBOL como substituto de Enterprise COBOL, JCL, CICS, VSAM ou Db2 for z/OS.

### Revisão com IA local

Para cada exercício:

1. Escreva uma solução por conta própria antes de pedir ajuda.
2. Execute os testes e registre o resultado.
3. Solicite à IA local uma revisão crítica do código e dos testes, não apenas uma solução pronta.
4. Peça que ela separe: defeito comprovado, risco potencial, preferência de estilo e sugestão opcional.
5. Corrija o que fizer sentido, rode os testes novamente e registre o que aprendeu.

Não forneça segredos, tokens, dados pessoais ou arquivos de clientes a modelos locais ou externos sem autorização e sem sanitização.

## 14. Checklist final de ambiente

### Java

- [ ]  `java -version` mostra Java 25.
- [ ]  `javac -version` mostra Java 25.
- [ ]  `mvn -version` mostra Maven e Java 25.
- [ ]  VS Code abre e importa projeto Maven.
- [ ]  IntelliJ usa Project SDK 25 e Maven Wrapper.
- [ ]  Eclipse usa JDK 25 e compliance level 25.
- [ ]  O projeto Java puro compila e executa.
- [ ]  O projeto Spring Boot 4.2.0 inicia com `./mvnw spring-boot:run`.
- [ ]  O mesmo projeto abre nas três IDEs sem alterar o `pom.xml` automaticamente.

### COBOL/Mainframe

- [ ]  `cobc --version` mostra GnuCOBOL 3.2.
- [ ]  O programa `OLA.cob` compila e executa.
- [ ]  O código está versionado no Git.
- [ ]  Cadastro IBM Z Xplore criado.
- [ ]  Zowe Explorer/IBM Z Open Editor configurados quando houver acesso ao z/OS.

### Containers

- [ ]  `docker --version` funciona.
- [ ]  `docker compose version` funciona.
- [ ]  `docker run --rm hello-world` termina sem erro.

---

## 15. Fontes oficiais

- SDKMAN! — instalação e uso.
- Spring Boot 4.2.0 — anúncio oficial.
- Spring Boot 4.2 — requisitos de sistema.
- Spring Boot — primeiro projeto.
- Spring Initializr.
- VS Code — Java e Spring Boot.
- JetBrains — IntelliJ IDEA e instalação.
- Eclipse — pacotes e Spring Tools.
- Docker Engine — instalação no Ubuntu.
- Apache Maven — instalação.
- GnuCOBOL — FAQ de compilação 3.2 e código-fonte 3.2.
- IBM Z Xplore.