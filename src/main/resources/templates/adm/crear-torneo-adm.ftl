<!DOCTYPE html>
<html lang="es">
<head>
    <#include "/templates/inc/head.html"/>
  <script src="/js/crear-torneo.js"></script>
  <title>Crear torneo</title>
</head>
<body>
<div class="menu-container"></div>
  <h1>Torneos Paddle</h1>
  <h2>Crear torneo</h2>

  <form class="menu" method="post" action="/adm/crear-torneo">
    <input class="txt" type="text" placeholder="Nombre del torneo" name="nombreTorneo" required>

    <#if error>
      <div class="msg-error">${txtError}</div>
    </#if>

    <fieldset>
      <div class="line">
        <input type="checkbox" class="check" name="arbitro" id="arbitro" checked>
        <label for="arbitro" class="lbl">
          Crear usuario árbitro del torneo
        </label>
      </div>
      <div class="cols">
          <input type="text" class="txt" id="alias" name="alias" placeholder="Alias"/>
          <input type="password" class="txt" id="password" name="password" placeholder="Password"/>
      </div>
    </fieldset>


    <div class="line">
    <input type="submit" class="btn" value="Crear torneo"/>
    </div>

  </form>

    <#assign rol="adm">
    <#include "/templates/inc/post-regresar-salir.ftl"/>

    <#include "/templates/inc/menu_exit.html"/>

</div>
</body>
</html>
