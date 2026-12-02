<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List, model.ProfileBean" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>All Student Profiles</title>
<link rel="stylesheet" href="style.css">
</head>
<body>

<%
List<ProfileBean> profiles = (List<ProfileBean>) request.getAttribute("profiles");
String keyword = (String) request.getAttribute("keyword");
if (keyword == null) {
    keyword = "";
}
%>

<div class="profile-card profile-card-wide">
	<div class="card-header">
		<h1>Student Profiles</h1>
		<p>Manage stored student profile records.</p>
	</div>

	<form action="ProfileServlet" method="get" class="search-form">
		<input type="hidden" name="action" value="search">
		<input type="text" name="keyword" placeholder="Search by Student ID or Name..." value="<%= keyword %>">
		<input type="submit" value="Search" class="btn-primary">
		<a href="ProfileServlet?action=view" class="btn-secondary" style="text-decoration:none;">Reset</a>
	</form>

	<div class="table-wrapper">
		<table class="profile-table">
			<thead>
				<tr>
					<th>Student ID</th>
					<th>Name</th>
					<th>Programme</th>
					<th>Email</th>
					<th>Hobbies</th>
					<th>Introduction</th>
					<th>Actions</th>
				</tr>
			</thead>
			<tbody>
			<%
			if (profiles != null && !profiles.isEmpty()) {
				for (ProfileBean p : profiles) {
			%>
				<tr>
					<td><%= p.getStudentID() %></td>
					<td><%= p.getName() %></td>
					<td><%= p.getProgramme() %></td>
					<td><%= p.getEmail() %></td>
					<td><%= (p.getHobbies() != null && !p.getHobbies().trim().isEmpty()) ? p.getHobbies() : "None" %></td>
					<td><%= (p.getIntroduction() != null && !p.getIntroduction().trim().isEmpty()) ? p.getIntroduction() : "No introduction provided." %></td>
					<td class="action-cell">
						<a href="ProfileServlet?action=edit&studentID=<%= p.getStudentID() %>" class="action-link">Edit</a>
						<a href="ProfileServlet?action=delete&studentID=<%= p.getStudentID() %>" class="action-link action-delete" onclick="return confirm('Delete this profile?');">Delete</a>
					</td>
				</tr>
			<%
				}
			} else {
			%>
				<tr>
					<td colspan="7" style="text-align:center; color: var(--text-muted); padding: 20px;">No profiles found.</td>
				</tr>
			<%
			}
			%>
			</tbody>
		</table>
	</div>

	<div class="card-footer">
		<a href="myprofile.html">Add New Profile</a>
	</div>
</div>

</body>
</html>
