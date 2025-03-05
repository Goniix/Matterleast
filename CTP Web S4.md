# R3.07 + R3.01 + R4.01

## API

### Servlets

- Il y a 5 methodes HTTP

  - GET
  - POST
  - PUT
  - PATCH (pas de methode dans l'objet servlet, il faut utiliser service)

  ```java
  import java.io.IOException;
  import jakarta.servlet.*;
  import jakarta.servlet.http.*;

  public abstract class MyServlet extends HttpServlet {
    public void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
            if (req.getMethod().equalsIgnoreCase("PATCH")) {
                doPatch(req, res);
            } else {
                super.service(req, res);
            }
        }
        public abstract void doPatch(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException;
  }
  ```

  - DELETE

- Des servlets normales, sauf qu'on peut ajouter des arguments dans le end-point (pas de jax-rs)
  - `@WebServlet("/etudiants/*")`
  - On peut ensuite récupérer les arguments avec `req.getPathInfo()` et un split sur les `/`
- Tout sauf GET renvoie des réponses multipart, il faut donc les stringbuild
  ```java
  StringBuilder data = new StringBuilder();
  BufferedReader reader = req.getReader();
  String line;
  while ((line = reader.readLine()) != null) {
    data.append(line);
  }
  ```
- On peut mapper des JSON dans des POJO
  ```java
  ObjectMapper objectMapper = new ObjectMapper();
  Etudiant etu = objectMapper.readValue(jsonstring, Etudiant.class);
  String jsonstring = objectMapper.writeValueAsString(etu);
  ```

## CURL/BRUNO

### Curl

- `-X <METHOD>`: methode a utiliser
- `-i` : afficher les headers en plus de la reponse
  - `curl -i -X GET https://jsonplaceholder.typicode.com/users/8`
- `-l` : afficher juste les headers
- `-H` : les header a envoyer
  - Pour s'authentifier, il faut ajouter le header `Authorization: <type> <token>`
    - `<type>` : Basic, Digest, Bearer
    - `<token>` : Basic: `login:mdp` (en base64, ne pas oublier de le decode)
- `-d` : le JSON a envoyer
  - `curl -i -H 'Content-Type: application/json'
-d '{"email":"jb@is.gb","name":"James Bond", "phone":"+(33) 007"}'
-X POST https://jsonplaceholder.typicode.com/users`
  - `curl -i -H 'Content-Type: application/json'
-d '{"email":"jb@is.gb","name":"James Bond", "phone":"+(33) 007"}'
-X PATCH https://jsonplaceholder.typicode.com/users/8`
  - `curl -i -X DELETE https://jsonplaceholder.typicode.com/users/8`
