<style>
    body {
        font-family: Arial;
        margin: 20px;
    }
    input, select, textarea {
        margin-bottom: 10px;
    }
</style>

<h2>Registro de Observación</h2>

<form action="ObservacionServlet" method="post">
    Nombre estudiante: <input type="text" name="nombre"><br><br>
    Grado: <input type="text" name="grado"><br><br>

    Acudiente: <input type="text" name="acudiente"><br><br>
    Teléfono: <input type="text" name="telefono"><br><br>

    Periodo:
    <select name="periodo">
        <option>1</option>
        <option>2</option>
        <option>3</option>
    </select><br><br>

    Tipo de falta:
    <select name="tipo">
        <option>I</option>
        <option>II</option>
        <option>III</option>
    </select><br><br>

    Observación:<br>
    <textarea name="descripcion"></textarea><br><br>

    <input type="submit" value="Guardar">
</form>