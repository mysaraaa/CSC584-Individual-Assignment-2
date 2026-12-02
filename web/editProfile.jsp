<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="model.ProfileBean" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Edit Profile</title>
<link rel="stylesheet" href="style.css">
</head>
<body>

<%
ProfileBean profile = (ProfileBean) request.getAttribute("profile");
if (profile == null) {
    response.sendRedirect("ProfileServlet?action=view");
    return;
}
%>

<div class="profile-card">
	<div class="card-header">
		<h1>Edit Profile</h1>
		<p>Update student details below.</p>
	</div>

	<form action="ProfileServlet" method="post">
		<input type="hidden" name="action" value="update">

		<div class="form-group">
			<label for="studentId">Student ID</label>
			<input type="text" id="studentId" name="studentId" value="<%= profile.getStudentID() %>" readonly>
		</div>

		<div class="form-group">
			<label for="name">Name</label>
			<input type="text" id="name" name="name" value="<%= profile.getName() %>" required>
		</div>

		<div class="form-group">
			<label for="programme">Programme</label>
			<input type="text" id="programme" name="programme" value="<%= profile.getProgramme() %>" required>
		</div>

		<div class="form-group">
			<label for="email">Email</label>
			<input type="email" id="email" name="email" value="<%= profile.getEmail() %>" required>
		</div>

		<div class="form-group">
			<label for="hobbies">Hobbies</label>
			<input type="text" id="hobbies" name="hobbies" value="<%= profile.getHobbies() != null ? profile.getHobbies() : "" %>">
		</div>

		<div class="form-group">
			<label for="intro">Short Self-Introduction</label>
			<textarea id="intro" name="intro" rows="4"><%= profile.getIntroduction() != null ? profile.getIntroduction() : "" %></textarea>
		</div>

		<div class="button-group">
			<input type="submit" value="Update Profile" class="btn-primary">
			<a href="ProfileServlet?action=view" class="btn-secondary" style="text-decoration:none; display:inline-block;">Cancel</a>
		</div>
	</form>
</div>

</body>
</html>
