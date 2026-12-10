# Asad Book Center

A responsive bookshop website for Asad Book Center in Vehari, Pakistan. It includes a small Java HTTP server, book browsing and filtering, animated visuals, Google Books title searches, and an embedded Google Maps search for bookshops in Vehari.

## Run locally

Requires JDK 11 or later.

From the project directory in PowerShell:

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out .\src\main\java\pk\asadbookcenter\BookCenterServer.java
Copy-Item -Recurse -Force .\src\main\resources\* .\out\
java -cp out pk.asadbookcenter.BookCenterServer
```

Then open http://localhost:8080. To use another port, pass it after the class name, for example `java -cp out pk.asadbookcenter.BookCenterServer 8090`.

Book cover photographs, Google Fonts, Google Books searches, and the embedded Google Map use external providers and require an internet connection.
