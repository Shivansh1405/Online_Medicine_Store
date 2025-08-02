<!DOCTYPE html>
<html>
<head>
    <title>Add Medicine</title>
    <style>
        body {
            font-family: Arial;
            background: #f5f5f5;
            padding: 30px;
        }
        .form-box {
            background: white;
            padding: 25px;
            border-radius: 10px;
            box-shadow: 0px 0px 10px gray;
            max-width: 400px;
            margin: auto;
        }
        input[type="text"], input[type="number"], input[type="date"] {
            width: 100%;
            padding: 8px;
            margin: 10px 0;
            border-radius: 5px;
            border: 1px solid #ccc;
        }
        input[type="submit"] {
            background-color: #28a745;
            color: white;
            border: none;
            padding: 10px;
            width: 100%;
            cursor: pointer;
            border-radius: 5px;
        }
    </style>
</head>
<body>

<div class="form-box">
    <h2>Add New Medicine</h2>
    <form method="post" action="addMedicine">
        <label>Name:</label>
        <input type="text" name="name" required>

        <label>Price:</label>
        <input type="number" name="price" step="0.01" required>

        <label>Description:</label>
        <input type="text" name="description">

        <label>Expiry Date:</label>
        <input type="date" name="expiryDate" required>

        <label>Stock:</label>
        <input type="number" name="stock" required>

        <input type="submit" value="Add Medicine">
    </form>
</div>

</body>
</html>
