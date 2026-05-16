# WSEstacao - Web Service para Estação Meteorológica

Este projeto é um Web Service desenvolvido em Java para receber, armazenar e processar dados meteorológicos provenientes de estações de sensores. O sistema utiliza uma arquitetura RESTful para a comunicação e realiza o processamento agendado de médias para diversas métricas ambientais.

## 🚀 Funcionalidades

- **Recepção de Dados:** Endpoint REST (`/server/sensores`) para receber leituras em tempo real dos sensores via JSON.
- **Armazenamento:** Persistência de leituras brutas em banco de dados PostgreSQL.
- **Processamento Agendado:** O servidor executa tarefas automáticas para calcular médias e totais em diferentes intervalos:
    - **Temperatura, Umidade e Ponto de Orvalho:** Processamento a cada 30 minutos.
    - **Vento (Velocidade e Direção):** Processamento a cada 5 minutos.
    - **Pressão Atmosférica:** Processamento a cada 1 hora.
    - **Volume de Chuva:** Processamento a cada 6 horas.
- **Sensores Suportados:**
    - DHT11 (Temperatura e Umidade)
    - BMP180 (Temperatura e Pressão)
    - Anemômetro (Velocidade do Vento)
    - Biruta (Direção do Vento)
    - Pluviômetro (Volume de Chuva)

## 🛠 Tecnologias Utilizadas

- **Linguagem:** Java
- **Framework REST:** Jersey (JAX-RS)
- **Gerenciamento de Dependências:** Maven
- **Banco de Dados:** PostgreSQL
- **Formato de Dados:** JSON
- **Servidor de Aplicação:** Compatível com containers Servlet (ex: Apache Tomcat)

## 📂 Estrutura do Projeto

- `src/main/java/app`: Lógica central do servidor e agendadores.
- `src/main/java/dao`: Camada de acesso a dados (Data Access Objects).
- `src/main/java/modelo`: Classes de modelo (POJOs) que representam as entidades do sistema.
- `src/main/webapp/WEB-INF`: Configurações web e bibliotecas legadas.

## ⚙️ Configuração e Execução

### Pré-requisitos
- JDK 8 ou superior.
- Maven instalado.
- Banco de dados PostgreSQL configurado.

### Instalação
1. Clone o repositório.
2. Configure as credenciais do banco de dados nos arquivos DAO em `src/main/java/dao`.
3. Compile o projeto com Maven:
   ```bash
   mvn clean install
   ```
4. O arquivo `app.war` será gerado na pasta `target/`.
5. Faça o deploy do `.war` em um servidor como o Apache Tomcat.

## 📡 Endpoints Principais

- **POST `/server/sensores`**: Recebe um objeto JSON contendo as leituras atuais dos sensores.

---
*Este projeto faz parte de um Integrador para uma Estação Meteorológica.*
