<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Student Registration Form</title>
  <style>
    body {
      font-family: Arial, sans-serif;
      background: #f2f2f2;
      padding: 20px;
    }
    .container {
      max-width: 500px;
      background: white;
      padding: 30px;
      border-radius: 10px;
      box-shadow: 0 0 10px #aaa;
      margin: auto;
    }
    h2 {
      text-align: center;
      color: #333;
    }
    label {
      display: block;
      margin-top: 10px;
      font-weight: bold;
    }
    input, select {
      width: 100%;
      padding: 8px;
      margin-top: 5px;
      box-sizing: border-box;
    }
    .gender {
      display: flex;
      gap: 10px;
      margin-top: 5px;
    }
    .gender label {
      font-weight: normal;
    }
    button {
      margin-top: 20px;
      width: 100%;
      padding: 10px;
      background-color: #4CAF50;
      color: white;
      border: none;
      border-radius: 5px;
      font-size: 16px;
      cursor: pointer;
    }
    button:hover {
      background-color: #45a049;
    }
  </style>
</head>
<body>

	<% 
	    String user = (String) session.getAttribute("userName");
	    if(user == null) 
	    {
	        response.sendRedirect("login.html");
	        return;
	    }
	%>
	<a href="LogoutServlet">Logout</a>

  <div class="container">
    <h2>Student Registration</h2>
    <form action="insertStudent" method="post">
      <label for="fullname">Full Name:</label> ${fullNameErr} 
      <input type="text" id="fullname" name="fullname">

      <label for="email">Email ID:</label> ${emailErr} 
      <input type="email" id="email" name="email">

      <label for="dob">Date of Birth:</label>${dobErr}
      <input type="date" id="dob" name="dob">

      <label>Gender:</label> ${genderErr}
      <div class="gender">
        <label><input type="radio" name="gender" value="Male"> Male</label>
        <label><input type="radio" name="gender" value="Female"> Female</label>
        <label><input type="radio" name="gender" value="Other"> Other</label>
      </div>

      <label for="course">Select Course:</label> ${courseErr}
      <select id="course" name="course">
        <option value="">--Select Course--</option>
        <option value="BCA">BCA</option>
        <option value="MCA">MCA</option>
        <option value="BSc IT">BSc IT</option>
        <option value="MSc IT">MSc IT</option>
        <option value="BE CSE">BE CSE</option>
      </select>

      <label for="phone">Mobile Number:</label>${phoneErr}
      <input type="tel" id="phone" name="phone" placeholder="10-digit number" >

      <button type="submit">Register</button>
    </form>
  </div>

</body>
</html>
