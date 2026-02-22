package edu.masanz.da.torneo.controller;

import edu.masanz.da.torneo.model.TorneoFaseDto;
import edu.masanz.da.torneo.service.TorneoService;
import io.javalin.http.Context;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static edu.masanz.da.torneo.config.Config.*;
import static edu.masanz.da.torneo.config.Config.MENU_ACCION_SALIR;

public class AdmController {

    private static Logger logger = LogManager.getLogger();

    private  static TorneoService torneoService = new TorneoService();

    //app.get("/adm/menu", AdmController::mostrarMenuAdm);
    public static void mostrarMenuAdm(Context context) {
        int idTorneo = context.sessionAttribute(SES_ATT_ID_TORNEO);
        TorneoFaseDto[] torneosFases = torneoService.getTorneosFases();
        List<String> acciones = torneoService.getAccionesMenuAdm();
        Map<String, Object> model = new HashMap<>();
        model.put("torneosFases", torneosFases);
        model.put("acciones", acciones);
        model.put("idTorneo", idTorneo);
        context.render("/templates/adm/menu-adm.ftl", model);
    }

    //app.post("/adm/menu", AdmController::gestionarMenuAdm);
    public static void gestionarMenuAdm(Context context) {
        String accion = context.formParam(FRM_PAR_ACCION);
        int idTorneo = context.sessionAttribute(SES_ATT_ID_TORNEO);
        try {
            idTorneo = Integer.parseInt(context.formParam(FRM_PAR_TORNEO));
            context.sessionAttribute(SES_ATT_ID_TORNEO, idTorneo);
        } catch (Exception e) { }
        String nombreTorneo = torneoService.getTorneo(idTorneo).getNombre();
        context.sessionAttribute(SES_ATT_NOMBRE_TORNEO, nombreTorneo);
        logger.info("gestionarMenuAdm: " + accion + " " + idTorneo);
        switch (accion) {
            case MENU_ACCION_VER_RESULTADOS:
                context.redirect("/adm/resultados");
                break;
            case MENU_ACCION_AVANZAR_FASE:
                context.redirect("/adm/avanzar-fase");
                break;
            case MENU_ACCION_CREAR_TORNEO:
                context.redirect("/adm/crear-torneo");
                break;
            case MENU_ACCION_GESTIONAR_EQUIPOS:
                context.redirect("/adm/gestionar-equipos");
                break;
            case MENU_ACCION_GESTIONAR_USUARIOS:
                context.redirect("/adm/gestionar-usuarios");
                break;
            case MENU_ACCION_BORRAR_TORNEO:
                context.redirect("/adm/borrar-torneo");
                break;
            case MENU_ACCION_REGRESAR:
                context.redirect("/adm/menu");
                break;
            case MENU_ACCION_SALIR:
                context.redirect("/exit");
                break;
        }
    }


    //app.get("/adm/crear-torneo", AdmController::mostrarCrearTorneo);
    public static void mostrarCrearTorneo(Context context) {
        mostrarCrearTorneo(context, false, "");
    }

    //app.get("/adm/crear-torneo", AdmController::mostrarCrearTorneo);
    private static void mostrarCrearTorneo(Context context, boolean error, String txtError) {
        Map<String, Object> model = new HashMap<>();
        model.put("error", error);
        model.put("txtError", txtError);
        context.render("/templates/adm/crear-torneo-adm.ftl", model);

    }

    //app.post("/adm/crear-torneo", AdmController::gestionarCrearTorneo);
    public static void gestionarCrearTorneo(Context context) {
        String nombreTorneo = context.formParam(FRM_PAR_NOMBRE_TORNEO);
        String arbitro = context.formParam(FRM_PAR_ARBITRO);
        String alias = context.formParam(FRM_PAR_ALIAS);
        String password = context.formParam(FRM_PAR_PASSWORD);
        logger.info("gestionarCrearTorneo: " +
                nombreTorneo + " " +
                arbitro + " " +
                alias + " " +
                password + " ");
        if (nombreTorneo == null || nombreTorneo.isEmpty()) {
            mostrarCrearTorneo(context, true, "El nombre del torneo <br/>no puede estar vacío");
        } else if (torneoService.getTorneo(nombreTorneo) != null) {
            mostrarCrearTorneo(context, true, "Ya existe un torneo con <br/>el nombre " + nombreTorneo);
        } else if (arbitro != null && torneoService.getUsuarioByAlias(alias) != null) {
            mostrarCrearTorneo(context, true, "Ya existe un usuario con <br/>el alias " + alias);
        } else if (arbitro != null && alias.isEmpty()) {
            mostrarCrearTorneo(context, true, "El nombre del árbitro <br/>no puede estar vacío.");
        } else {
            if (torneoService.crearTorneo(nombreTorneo, arbitro, alias, password)) {
                context.redirect("/adm/menu");
            } else {
                mostrarCrearTorneo(context, true, "Error al crear el torneo <br/>" + nombreTorneo);
            }
        }
    }

}
