<%-- 
    Document   : confirmation.jsp
    Created on : Feb 6, 2023, 9:37:44 PM
    Author     : Tripti FNU (A20503656)
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Film Confirmation Page</title>
    </head>
    <body>
        <h1>You have successfully created this Film!</h1>
        
        <ul>
            <li>${requestScope.film.filmId}</li>
            <li>${requestScope.film.title}</li>
            <li>${requestScope.film.languageId}</li>
            <li>${requestScope.film.rentalDuration}</li>
            <li>${requestScope.film.rentalRate}</li>
            <li>${requestScope.film.replacementCost}</li>
            <li>${requestScope.film.lastUpdate}</li>
            <li>${requestScope.film.description}</li>
            
        </ul>
    </body>
</html>
