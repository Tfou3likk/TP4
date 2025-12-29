<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix='c'%>
<!DOCTYPE html>
<html>
	<head>
		<meta charset="ISO-8859-1">
		<title>Liste Cours</title>
	</head>
	<body>
	
		<h1>Gestion des formations</h1>
	
	
		<a href="ServletController?parametre=Ajout">Ajouter un Cours</a>
		<a href="ListeCours.jsp">Liste des Cours</a>
		
		<h3>Liste Des Cours</h3>
		
		<table border="1" cellpadding="5">
			<thead>
				<tr>
				 	<th>ID</th>
				 	<th>Intitulé</th>
					<th>Coefficient</th>
					<th>Durée</th>
					<th>Action</th>
				</tr>
			</thead>
			<tbody>
				<c:forEach var = "cour" items = "${cours}">
				<tr>
				 	<td><c:out value = "${cour.idCours}"></c:out></td>
				 	<td><c:out value ="${cour.intitule}"></c:out></td>
					<td><c:out value="${cour.coef}"></c:out></td>
					<td><c:out value="${cour.duree}"></c:out></td>
					<td> <a href="ServletController?parametre=Modification&id=${cour.idCours}">Modifier</a> <a href="ServletSupprimer?id=${cour.idCours}">Supprimer</a> </td>
				</tr>
			</c:forEach>
			
			</tbody>
		
		
		
		
		</table>

	</body>
</html>