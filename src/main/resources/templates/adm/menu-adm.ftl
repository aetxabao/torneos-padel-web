<!DOCTYPE html>
<html lang="es">
<head>
    <#include "/templates/inc/head.html"/>
    <title>Menú</title>
</head>
<body>
<div class="menu-container"></div>
<h1>Torneos de Paddle</h1>
<h2>Menú</h2>

<form class="menu" method="post" action="/adm/menu">
    <select class="sel" name="torneo">
        <#list torneosFases as tf>
            <option value="${tf.idTorneo}"
            <#if tf.idTorneo == idTorneo>
                selected
            </#if>
            >${tf.descripcion}</option>
        </#list>
    </select>

    <#list acciones as accion>
        <input type="submit" class="btn" name="accion" value="${accion}"/>
    </#list>
</form>

</div>
</body>
</html>
