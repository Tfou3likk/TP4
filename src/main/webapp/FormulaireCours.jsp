<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
     <%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix='c'%>
<!DOCTYPE html>
<html>
	<head>
		<meta charset="ISO-8859-1">
		<title>Formulaire Ajout</title>
	</head>
	<body>
		<c:if test="${parametre == 'Ajout'}">
		<form action="ServletAjout" method = 'post' >
			<label>Intitule</label>
			<input type = "text" name = 'intitule'><br>
			<label>Coefficient</label>
			<input type = "number" name = 'coefficient'><br>
			<label>Duree</label>
			<input type = "number" name = 'duree'><br>
			<input type = "submit" value = 'Ajout'><br>
		
		</form>
		</c:if>
		<c:if test="${parametre == 'Modification'}">
		<form action="ServletModification" method = 'post' >
			<label>Intitule</label>
			<input type = "text" value = "${coursEnCours.intitule }"name = 'intitule'><br>
			<label>Coefficient</label>
			<input type = "number" value = "${coursEnCours.coef }" name = 'coefficient'><br>
			<label>Duree</label>
			<input type = "number" value = "${coursEnCours.duree }" name = 'duree'><br>
			<input type = "submit" value = 'Modifier'><br>
		
		</form>
		</c:if>
		

	</body>
</html>