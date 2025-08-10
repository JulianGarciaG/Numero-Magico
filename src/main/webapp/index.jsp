<!--
 * @autor: Julian Andres Garcia Galeano
 * @fecha: 1/11/2024
 * @decripcion: Pagina Principal del aplicativo NumeroMagico
-->
<!-- Importacion del bean para el aplicativo -->
<%@ page import = "beans.NumeroMagicoJAGG"%>

<!-- Definicion de un objeto bea, (importa las clases y los metodos)-->
<jsp:useBean id="numeroMagicoJAGG" class="beans.NumeroMagicoJAGG" scope="session" />
<jsp:setProperty name="numeroMagicoJAGG" property="*" />

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link href="css/Style.css" rel="stylesheet"/>
    <title>Adivina el Numero Magico</title>
</head>

<body>

    <div class="container">
        <% if (numeroMagicoJAGG.isbAdivinadoJAGG()) { %>
            <div class="resultado">
                <p>
                    &iexcl;Bien hecho! <br>
                    Lo has logrado despues de <%= numeroMagicoJAGG.getiNumeroIntentosJAGG() %> intentos... <br>
                    &iexcl;Ahora eres libre!               
                </p>
                <a href="index.jsp">Jugar de nuevo</a>
            </div>
            <% numeroMagicoJAGG.reiniciarJAGG(); %>

        <% } else if (numeroMagicoJAGG.getiNumeroIntentosJAGG() == 0) { %>
            <div class="bienvenida">
                <p>&iexcl;Bienvenido a mi juego!<br>
                    Introduce un numero entero y adivina que numero he elegido para ti 
                </p>
                
                <form method="get">
                    <label for="intento">&iquest;Cual es el numero secreto?</label>
                    <input type="text" name="sIntentoJAGG" id="intento" />
                    <input type="submit" value="Enviar" />
                </form>
            </div>

        <% } else { %>
            <div class="continuar">
                <p>
                    &iexcl;JA, JA, JA!  &iexcl;Estas atrapado!  <br>         
                    Lo has intentado <%= numeroMagicoJAGG.getiNumeroIntentosJAGG() %> veces...   <br>           
                    Intenta con otro numero, <%= numeroMagicoJAGG.getsPistaJAGG() %>
                </p>
                <form method="get">
                    <label for="intento">&iquest;Cual es el numero secreto?</label>
                    <input type="text" name="sIntentoJAGG" id="intento" />
                    <input type="submit" value="Enviar" />
                </form>
            </div>
        <% } %>
    </div>

</body>
</html>