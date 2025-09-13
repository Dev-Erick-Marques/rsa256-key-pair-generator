# RSA256 Key Generator

## Description
This project aims to **generate RSA256 key pairs** (public and private).  
After execution, the key files will be available in the **root directory** of the project.

[Read in Portuguese](README-PT.md)

---

## Keys Usage

- **Auth-Service**
    - Will contain **both the public and private key** in the *classpath*.

- **Other Microservices**
    - Should contain only **the public key** in the *classpath*.

---

## How to Run

### Prerequisites
- Java 17+ installed

### Execution
- directly through the IDE (``Run → Run 'Main'``) or via the command line with:
```bash
javac Main.java
java Main
```
After execution, the files public.pub and private.key will be created in the project root.

---
## Expected Structure
````
/auth-service
   └── src
       └── main
           └── resources
               ├── public.pub
               └── private.key


/Other Microservices
   └── src
       └── main
           └── resources
               └── public.pub

````
----
## Notes
- Never commit the private key into public repositories.