package edu.masanz.da.torneo.controller;

import io.javalin.http.Context;

import static edu.masanz.da.torneo.config.Config.SES_ATT_ALIAS_USUARIO;
import static edu.masanz.da.torneo.config.Config.SES_ATT_ROL_USUARIO;

public class SecController {

    public static void comprobarUsuarioRol(Context context, int rol) {
        String aliasUsuario = context.sessionAttribute(SES_ATT_ALIAS_USUARIO);
        if (aliasUsuario == null) {
            context.redirect("/error");
        }
        try {
            int sessionRol = context.sessionAttribute(SES_ATT_ROL_USUARIO);
            if (sessionRol != rol) {
                context.redirect("/error");
            }
        }catch (Exception e) {
            context.redirect("/error");
        }
    }

}
