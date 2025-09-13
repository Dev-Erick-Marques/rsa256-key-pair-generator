# Gerador de Chaves RSA256

## Descrição
Este projeto tem como objetivo **gerar pares de chaves RSA256** (pública e privada).  
Após a execução, os arquivos de chave serão disponibilizados na **raiz do projeto**.

[Leia em Inglês](README.md)

---

## Uso das Chaves

- **Auth-Service**
    - Deve conter **a chave pública e a chave privada** no *classpath*.

- **Demais Microsserviços / Other Microservices**
    - Devem conter apenas **a chave pública** no *classpath*. 
---

## Como Executar 

### Pré-requisitos
- Java 17+ instalado 

### Execução
No IntelliJ, basta executar a classe principal (`Main`).  
Ou via terminal:

````bash
javac Main.java
java Main
````
Após a execução, os arquivos public.pub e private.key serão criados na raiz do projeto.

----
## Estrutura esperada

````
/auth-service
   └── src
       └── main
           └── resources
               ├── public.pub
               └── private.key

/outros microsserviços
   └── src
       └── main
           └── resources
               └── public.pub

````
----
## Observações
- Nunca versione a chave privada em repositórios públicos.