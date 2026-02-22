package edu.masanz.da.torneo.controller;

import edu.masanz.da.torneo.model.RegistroResultadosDto;
import edu.masanz.da.torneo.model.Torneo;
import edu.masanz.da.torneo.model.Usuario;
import edu.masanz.da.torneo.service.TorneoService;
import io.javalin.http.Context;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.HashMap;
import java.util.Map;

import static edu.masanz.da.torneo.config.Config.*;
import static edu.masanz.da.torneo.config.Config.ROL_ESPEC_ID;

public class MainController {

    private static Logger logger = LogManager.getLogger();

    private  static TorneoService torneoService = new TorneoService();


    // app.get("/", MainController::iniciar);
    // app.get("/login", MainController::iniciar);
    // app.get("/exit", MainController::iniciar);
    public static void iniciar(Context context) {
        logger.info("iniciar");
        context.req().getSession().invalidate();
        Map<String, Object> model = new HashMap<>();
        model.put("username", "");
        model.put("error", false);
        context.render("/templates/login.ftl", model);
    }

    // app.post("/autenticar", MainController::autenticar);
    public static void autenticar(Context context) {
        logger.info("autenticar");
        String alias = null;
        String password = null;
        boolean authenticated = false;
        Usuario usuario = null;
        try {
            alias = context.formParam("alias").trim();
            password = context.formParam("password");
            authenticated = torneoService.authenticate(alias, password);
            logger.info("alias: " + alias  + " " + (authenticated?"AUTH":"NO AUTH"));
            if (authenticated) {
                usuario = torneoService.getUsuarioByAlias(alias);
            }
        }catch (Exception e) {
            logger.error("Error: " + e.getMessage());
        }
        Map<String, Object> model = new HashMap<>();
        if (!authenticated || usuario == null) {
            model.put("username", alias);
            model.put("error", true);
            context.render("/templates/login.ftl", model);
        }else {
            context.sessionAttribute(SES_ATT_ALIAS_USUARIO, usuario.getAlias());
            context.sessionAttribute(SES_ATT_ROL_USUARIO, usuario.getRol());
            Torneo torneo = torneoService.getTorneo(usuario.getTorneo());
            if (torneo == null) {
                context.sessionAttribute(SES_ATT_ID_TORNEO, 0);
                context.sessionAttribute(SES_ATT_NOMBRE_TORNEO, "");
            }else {
                context.sessionAttribute(SES_ATT_ID_TORNEO, torneo.getId());
                context.sessionAttribute(SES_ATT_NOMBRE_TORNEO, torneo.getNombre());
            }
            context.req().changeSessionId();
            switch (usuario.getRol()) {
                case ROL_ADMIN_ID -> context.redirect("/adm/menu");
                case ROL_ARBIT_ID -> context.redirect("/arb/menu");
                case ROL_EQUIPO_ID -> context.redirect("/jug/menu");
                case ROL_ESPEC_ID -> context.redirect("/esp/resultados");
                default -> context.redirect("/error");
            }
        }
    }


}
