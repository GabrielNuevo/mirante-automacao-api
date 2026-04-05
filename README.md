# Dog API - Testes Automatizados

Suite de testes automatizados para validar os endpoints da [Dog API](https://dog.ceo/dog-api/documentation), desenvolvida em Java com JUnit 5, REST Assured e relatório Allure.

---

## Tecnologias utilizadas

| Tecnologia   | Versão | Finalidade                             |
| ------------ | ------- | -------------------------------------- |
| Java         | 21      | Linguagem base                         |
| Maven        | 3.8+    | Gerenciamento de dependências e build |
| JUnit 5      | 5.10.2  | Framework de testes                    |
| REST Assured | 5.4.0   | Chamadas HTTP e validações           |
| Hamcrest     | 2.2     | Matchers para assertions               |
| Allure       | 2.25.0  | Geração de relatórios               |

---

## Pré-requisitos

Antes de rodar o projeto, certifique-se de ter instalado:

- [JDK 21](https://adoptium.net)
- [Apache Maven 3.8+](https://maven.apache.org/download.cgi)

### Verificando a instalação

```bash
java -version
mvn --version
```

Certifique-se de que o Maven está usando o JDK 21:

```
Apache Maven 3.x.x
Java version: 21.x.x
```

### Configurando o JAVA_HOME (Windows)

Caso o Maven não esteja usando o JDK 21, configure a variável de ambiente:

1. Pesquise "variáveis de ambiente" no Windows
2. Em **Variáveis do sistema**, edite `JAVA_HOME`
3. Defina o valor para o caminho do JDK 21, ex: `C:\Program Files\Java\jdk-21`
4. Reinicie o terminal e verifique com `mvn --version`

---

## Instalação

Clone o repositório e entre na pasta do projeto:

```bash
git clone https://github.com/GabrielNuevo/mirante-automacao-web.git
cd dog-api-tests
```

As dependências serão baixadas automaticamente pelo Maven na primeira execução.

---

## Estrutura do projeto

```
dog-api-tests/
├── src/
│   └── test/
│       └── java/
│           └── com/dogapi/tests/
│               ├── SmokeTest.java          # Verifica disponibilidade da API
│               ├── BreedListTest.java      # Testa GET /breeds/list/all
│               ├── BreedImagesTest.java    # Testa GET /breed/{breed}/images
│               └── RandomImageTest.java    # Testa GET /breeds/image/random
├── run-tests.sh                            # Script para rodar testes e abrir relatório
├── pom.xml                                 # Configurações e dependências Maven
└── README.md
```

---

## Endpoints testados

| Endpoint                      | Descrição                              |
| ----------------------------- | ---------------------------------------- |
| `GET /breeds/list/all`      | Retorna todas as raças disponíveis     |
| `GET /breed/{breed}/images` | Retorna imagens de uma raça específica |
| `GET /breeds/image/random`  | Retorna uma imagem aleatória            |

---

## Como rodar

### Todos os testes + relatório automático

> **Atenção:** o script abaixo requer **Git Bash** para ser executado no Windows.

Antes da primeira execução, dê permissão de execução ao script:

```bash
chmod +x run-tests.sh
```

Depois, sempre que quiser rodar:

```bash
./run-tests.sh
```

Esse comando executa todos os testes e abre o relatório Allure no navegador automaticamente.

### Apenas os testes

```bash
mvn test
```

### Uma classe específica

```bash
mvn test -Dtest=SmokeTest
```

### Um método específico

```bash
mvn test -Dtest=BreedListTest
```

### Apenas o relatório (após rodar os testes)

```bash
mvn allure:serve
```

---

## Testes implementados

### SmokeTest

| Teste                      | Descrição                               |
| -------------------------- | ----------------------------------------- |
| `apiDeveEstarDisponivel` | Verifica se a API responde com status 200 |

### BreedListTest

| Teste                        | Descrição                                     |
| ---------------------------- | ----------------------------------------------- |
| `deveRetornarStatus200`    | Verifica status 200                             |
| `deveConterStatusSuccess`  | Verifica campo status = success                 |
| `deveRetornarListaDeRacas` | Verifica se a lista de raças não está vazia |

### BreedImagesTest

| Teste                                   | Descrição                                     |
| --------------------------------------- | ----------------------------------------------- |
| `deveRetornarStatus200ParaRacaValida` | Verifica status 200 para raça válida          |
| `deveConterStatusSuccess`             | Verifica campo status = success                 |
| `deveRetornarListaDeImagens`          | Verifica se a lista de imagens não está vazia |
| `todasImagensDevemSerUrlsValidas`     | Verifica se todas as URLs são válidas         |
| `deveRetornar404ParaRacaInexistente`  | Verifica status 404 para raça inválida        |

### RandomImageTest

| Teste                                          | Descrição                            |
| ---------------------------------------------- | -------------------------------------- |
| `deveRetornarStatus200`                      | Verifica status 200                    |
| `deveConterStatusSuccess`                    | Verifica campo status = success        |
| `deveRetornarUrlDeImagemValida`              | Verifica se a URL retornada é válida |
| `duasChamadasDevemRetornarImagensDiferentes` | Verifica aleatoriedade das imagens     |

---

## Relatório Allure

Após rodar os testes, o relatório exibe:

- **Overview** - Resumo geral com total de testes, sucessos e falhas
- **Suites** - Testes organizados por classe
- **Graphs** - Gráficos de resultado e duração
- **Timeline** - Linha do tempo de execução
- **Behaviors** - Testes agrupados por funcionalidade
