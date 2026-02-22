package edu.masanz.da.torneo.dao;

import java.util.Arrays;

import edu.masanz.da.torneo.model.*;

import static edu.masanz.da.torneo.config.Config.*;
import static edu.masanz.da.torneo.dao.DataDaoMock.*;

public class TorneoDaoMock implements ITorneoDao {

    @Override
    public boolean authenticate(String alias, String password) {
        // DONE 01: Implementar la autenticación de usuario
        for (Usuario usuario : usuarios) {
            if (usuario == null) continue;
            if (usuario.getAlias().equalsIgnoreCase(alias)) {
                return usuario.getPassword().equals(password);
            }
        }
        return false;
    }

    @Override
    public Usuario getUsuarioByAlias(String alias) {
        // DONE 02: Implementar la búsqueda de usuario por alias
        for (Usuario usuario : usuarios) {
            if (usuario == null) continue;
            if (usuario.getAlias().equalsIgnoreCase(alias)) {
                return usuario;
            }
        }
        return null;
    }

    @Override
    public Usuario getUsuarioByNombre(String nombre) {
        // DONE 03: Implementar la búsqueda de usuario por nombre
        for (Usuario usuario : usuarios) {
            if (usuario == null) continue;
            if (usuario.getNombre().equalsIgnoreCase(nombre)) {
                return usuario;
            }
        }
        return null;
    }

    @Override
    public TorneoFaseDto[] getTorneosFases() {
        // DONE 04: Implementar la obtención de los torneos con sus fases
        // Este array no debe tener referencias nulas y su tamaño debe ser el justo
        TorneoFaseDto[] a = new TorneoFaseDto[torneos.length];
        int k = 0;
        for (int i = 0; i < torneos.length; i++) {
            if (torneos[i] == null) continue;
            for (int j = 0; j < fases.length; j++) {
                if (fases[j] == null) continue;
                if (fases[j].getId() == torneos[i].getFase()) {
                    TorneoFaseDto dto = new TorneoFaseDto();
                    dto.setIdTorneo(torneos[i].getId());
                    dto.setNombreTorneo(torneos[i].getNombre());
                    dto.setNombreFase(fases[j].getNombre());
                    a[k++] = dto;
                    break;
                }
            }
        }
        return Arrays.copyOfRange(a, 0, k);
    }

    private String getNombreEquipo(int idEquipo) {
        // DONE 05: Implementar la obtención del nombre del equipo por su id
        for (Usuario u : usuarios) {
            if (u==null) continue;
            if (u.getId() == idEquipo && u.getRol() == ROL_EQUIPO_ID) {
                return u.getNombre();
            }
        }
        return "";
    }

    @Override
    public Torneo getTorneo(int idTorneo) {
        // DONE 06: Implementar la búsqueda de torneo por id
        for (Torneo t : torneos) {
            if (t==null) continue;
            if (t.getId() == idTorneo) {
                return t;
            }
        }
        return null;
    }

    @Override
    public Torneo getTorneo(String nombreTorneo) {
        // DONE 07: Implementar la búsqueda de torneo por nombre
        for (Torneo t : torneos) {
            if (t==null) continue;
            if (t.getNombre().equalsIgnoreCase(nombreTorneo)) {
                return t;
            }
        }
        return null;
    }

    @Override
    public Fase getFase(int idTorneo) {
        // DONE 08: Implementar la obtención de la fase actual de un torneo
        Torneo torneo = getTorneo(idTorneo);
        if (torneo == null) { return null; }
        int idFase = torneo.getFase();
        for (Fase f : fases) {
            if (f==null) continue;
            if (f.getId() == idFase) {
                return f;
            }
        }
        return null;
    }

    private int getNumeroRegistrosFase(int idFase) {
        // DONE 09: Implementar la obtención del número de registros (partidos) de una fase
        // Usar el array fases. El número de registros (partidos) es la mitad del número de equipos
        for (Fase f : fases) {
            if (f==null) continue;
            if (f.getId() == idFase) {
                return f.getNumeroEquipos() / 2;
            }
        }
        return 0;
    }

    @Override
    public RegistroResultadosDto[] getResultadosTorneo(int idTorneo) {
        // DONE 10: Implementar la obtención de los resultados de un torneo
        // Primero comprueba que el torneo existe
        // Siempre habrá 8 registros en un torneo de 8 equipos:
        // cuartos (4), semifinales (2), tercer puesto (1) y final (1)
        if (torneos[idTorneo] == null) {
            return null;
        }
        RegistroResultadosDto[] rrd = new RegistroResultadosDto[8];
        int i = 0;
        for (Registro registro : registros) {
            if (registro == null) continue;
            if (registro.getTorneo() == idTorneo) {
                String equipo1 = getNombreEquipo(registro.getEquipo1());
                String equipo2 = getNombreEquipo(registro.getEquipo2());
                int[] valores = new int[6];
                int idRegistro = registro.getId();
                for (Resultado resultado : resultados) {
                    if (resultado.getRegistro() == idRegistro) {
                        valores[2*(resultado.getNumero()-1)] = resultado.getValor1();
                        valores[2*(resultado.getNumero()-1)+1] = resultado.getValor2();
                    }
                }
                int ganador = registro.getGanador();
                rrd[i++] = new RegistroResultadosDto(equipo1, equipo2, valores, ganador);
            }
        }
        return rrd;
    }

    @Override
    public RegistroResultadosDto[] getResultadosTorneoFase(int idTorneo, int idFase) {
        // DONE 11: Implementar la obtención de los resultados de una fase de un torneo
        int n = getNumeroRegistrosFase(idFase);
        RegistroResultadosDto[] rrd = new RegistroResultadosDto[n];
        int i = 0;
        for (Registro registro : registros) {
            if (registro == null) continue;
            if (registro.getTorneo() == idTorneo && registro.getFase() == idFase) {
                String equipo1 = getNombreEquipo(registro.getEquipo1());
                String equipo2 = getNombreEquipo(registro.getEquipo2());
                int[] valores = new int[6];
                int idRegistro = registro.getId();
                for (Resultado resultado : resultados) {
                    if (resultado.getRegistro() == idRegistro) {
                        valores[2*(resultado.getNumero()-1)] = resultado.getValor1();
                        valores[2*(resultado.getNumero()-1)+1] = resultado.getValor2();
                    }
                }
                int ganador = registro.getGanador();
                rrd[i++] = new RegistroResultadosDto(equipo1, equipo2, valores, ganador);
            }
        }
        return rrd;
    }

    public RegistroResultadosDto[] getResultadosTorneoFases(int idTorneo, int idFase1, int idFase2) {
        // DONE 12: Implementar la obtención de los resultados de dos fases de un torneo
        RegistroResultadosDto[] rrd1 = getResultadosTorneoFase(idTorneo, idFase1);
        RegistroResultadosDto[] rrd2 = getResultadosTorneoFase(idTorneo, idFase2);
        RegistroResultadosDto[] rrd = new RegistroResultadosDto[rrd1.length + rrd2.length];
        int i = 0;
        for (RegistroResultadosDto dto : rrd1) {
            rrd[i++] = dto;
        }
        for (RegistroResultadosDto dto : rrd2) {
            rrd[i++] = dto;
        }
        return rrd;
    }

    @Override
    public void revolverEquipos(int idTorneo) {
        // DONE 13: Implementar la función de revolver los equipos en la fase Sin Empezar
        // Solo se pueden revolver los equipos si el torneo está en fase Sin Empezar
        // Buscar los registros del torneo (de la fase Sin Empezar únicamente)
        //  - En un array guardar las posiciones de esos registros
        //  - En otro array guardar los ids de los equipos de esos registros
        // Revolver los equipos entre esos registros
        //  - Hacer 32 intercambios aleatorios entre los ids de los equipos
        // Fijar los equipos revueltos en los registros del torneo
        //  - Recorrer las posiciones de los registros y asignar los ids de los equipos revueltos
        int[] posRegistros = new int[4];
        int i = 0;
        int[] equipoIds = new int[8];
        int j = 0;
        for (int k = 0; k < registros.length; k++) {
            if (registros[k] == null) continue;
            if (registros[k].getTorneo() == idTorneo && registros[k].getFase() == FASE_SIN_EMPEZAR_ID) {
                posRegistros[i++] = k;
                equipoIds[j++] = registros[k].getEquipo1();
                equipoIds[j++] = registros[k].getEquipo2();
            }
        }
        for (int k = 0; k < 32; k++) {
            int a = (int)(Math.random() * 8);
            int b = (int)(Math.random() * 8);
            int temp = equipoIds[a];
            equipoIds[a] = equipoIds[b];
            equipoIds[b] = temp;
        }
        j = 0;
        for (int k = 0; k < 4; k++) {
            registros[posRegistros[k]].setEquipo1(equipoIds[j++]);
            registros[posRegistros[k]].setEquipo2(equipoIds[j++]);
        }
    }

    @Override
    public boolean avanzarFase(int idTorneo) {
        Torneo torneo = getTorneo(idTorneo);
        if (torneo == null) { return false; }
        int idFaseActual = torneo.getFase();
        switch (idFaseActual) {
            case FASE_SIN_EMPEZAR_ID:
                return avanzarFaseSinEmpezar(torneo);
            case FASE_CUARTOS_ID:
                return avanzarFaseCuartos(torneo);
            case FASE_SEMIFINALES_ID:
                return avanzarFaseSemifinales(torneo);
            case FASE_TERCER_CUARTO_ID:
            case FASE_FINAL_ID:
                return avanzarFaseFinales(torneo);
            case FASE_TERMINADO_ID:
                return false;// Nunca se puede avanzar desde Terminado
            default:
                return false;
        }
    }

    private boolean checkFinFase(int idTorneo, int idFaseActual) {
        // DONE 14: Implementar la comprobación de si se puede avanzar de fase
        // Nunca se puede avanzar desde Terminado
        // Se puede avanzar de fase si todos los registros de la fase actual tienen un ganador distinto de cero
        // Para ello, recorrer todos los registros buscando los del torneo y fase actual
        // Si la fase actual es tercer y cuarto puesto o final, comprobar ambos registros
        if (idFaseActual == FASE_TERMINADO_ID) {
            return false; // Nunca se puede avanzar desde Terminado
        }
        int f1 = idFaseActual, f2 = idFaseActual;
        if (idFaseActual == FASE_TERCER_CUARTO_ID || idFaseActual == FASE_FINAL_ID) {
            f1 = FASE_TERCER_CUARTO_ID; f2 = FASE_FINAL_ID;
        }
        for (Registro registro : registros) {
            if (registro == null) continue;
            if (registro.getTorneo() == idTorneo &&
                    (registro.getFase() == f1 || registro.getFase() == f2)) {
                if (registro.getGanador() == 0) {
                    return false; // Hay un registro sin ganador
                }
            }
        }
        return true;
    }

    /**
     * Se supone que los equipos jugarán emparejados como están en los registros,
     * si no, antes se tenía que revolver los equipos en otra opción de la app
     * @param torneo El torneo a avanzar de fase
     * @return true Siempre se puede avanzar desde Sin Empezar
     */
    private boolean avanzarFaseSinEmpezar(Torneo torneo) {
        // DONE 15: Implementar el avance de fase desde Sin Empezar a Cuartos
        // Poner la fase de todos los registros del torneo que estuviesen en Sin Empezar a Cuartos
        int idTorneo = torneo.getId();
        int idFaseAnterior = torneo.getFase();// FASE_SIN_EMPEZAR_ID 0
        int idFaseNueva = torneo.avanzarFase();// FASE_CUARTOS_ID 1
        for (Registro registro : registros) {
            if (registro == null) continue;
            if (registro.getTorneo() == idTorneo && registro.getFase() == idFaseAnterior) {
                registro.setFase(idFaseNueva); // Avanzar a cuartos
            }
        }
        return true;
    }

    private boolean avanzarFaseCuartos(Torneo torneo) {
        // DONE 16: Implementar el avance de fase desde Cuartos a Semifinales
        // Comprobar si se puede avanzar de fase
        // Si se puede avanzar la fase del torneo
        // idFaseAnterior = FASE_CUARTOS_ID = 1, idFaseNueva = FASE_SEMIFINALES_ID = 2
        // Obtener un array auxiliar con los ids de los equipos ganadores de cuartos de los registros
        // Definir los partidos de semifinales con los ganadores de cuartos en los registros
        int idTorneo = torneo.getId();
        int idFaseAnterior = torneo.getFase();// FASE_CUARTOS_ID 1
        if (!checkFinFase(idTorneo, idFaseAnterior)) {
            return false; // No se puede avanzar, hay registros sin ganador
        }
        int idFaseNueva = torneo.avanzarFase();// FASE_SEMIFINALES_ID 2
        // Definir partidos que se van a jugar en semifinales
        int[] ganadoresCuartos = new int[4];
        // Obtener ganadores de cuartos
        int i = 0;
        for (Registro registro : registros) {
            if (registro == null) continue;
            if (registro.getTorneo() == idTorneo && registro.getFase() == idFaseAnterior) {
                ganadoresCuartos[i++] = registro.getGanador()==1 ? registro.getEquipo1() : registro.getEquipo2();
            }
        }
        // Definir partidos de semifinales
        int j = 0;
        for (Registro registro : registros) {
            if (registro == null) continue;
            if (registro.getTorneo() == idTorneo && registro.getFase() == idFaseNueva) {
                registro.setEquipo1(ganadoresCuartos[j++]);
                registro.setEquipo2(ganadoresCuartos[j++]);
            }
        }
        return true;
    }

    private boolean avanzarFaseSemifinales(Torneo torneo) {
        // DONE 17: Implementar el avance de fase desde Semifinales a Final y Tercer y Cuarto Puesto
        // Comprobar si se puede avanzar de fase
        // Avanzar de fase el torneo
        // idFaseAnterior = FASE_SEMIFINALES_ID = 2, idFaseNueva = FASE_FINAL_ID = 4
        // Obtener un array auxiliar con los ids de los equipos ganadores de semifinales de los registros
        // Definir los partidos de tercer puesto y final con los ganadores y perdedores de semifinales en los registros
        int idTorneo = torneo.getId();
        int idFaseAnterior = torneo.getFase();// FASE_SEMIFINALES_ID 2
        if (!checkFinFase(idTorneo, idFaseAnterior)) {
            return false; // No se puede avanzar, hay registros sin ganador
        }
        int idFaseNueva = torneo.avanzarFase();// FASE_FINAL_ID = 4
        // Definir partidos que se van a jugar en tercer y cuarto puesto y final
        int[] ganadoresSemifinales = new int[2];
        int[] perdedoresSemifinales = new int[2];
        // Obtener ganadores y perdedores de semifinales
        int i = 0, j = 0;
        for (Registro registro : registros) {
            if (registro == null) continue;
            if (registro.getTorneo() == idTorneo && registro.getFase() == idFaseAnterior) {
                if (registro.getGanador() == 1) {
                    ganadoresSemifinales[i++] = registro.getEquipo1();
                    perdedoresSemifinales[j++] = registro.getEquipo2();
                } else {
                    ganadoresSemifinales[i++] = registro.getEquipo2();
                    perdedoresSemifinales[j++] = registro.getEquipo1();
                }
            }
        }
        // Definir partidos de tercer y cuarto puesto y final
        i = 0; j = 0;
        for (Registro registro : registros) {
            if (registro == null) continue;
            if (registro.getTorneo() == idTorneo) {
                if (registro.getFase() == FASE_TERCER_CUARTO_ID) {
                    registro.setEquipo1(perdedoresSemifinales[i++]);
                    registro.setEquipo2(perdedoresSemifinales[i++]);
                } else if (registro.getFase() == FASE_FINAL_ID) {
                    registro.setEquipo1(ganadoresSemifinales[j++]);
                    registro.setEquipo2(ganadoresSemifinales[j++]);
                }
            }
        }
        return true;
    }

    private boolean avanzarFaseFinales(Torneo torneo) {
        // DONE 18: Implementar el avance de fase desde Tercer y Cuarto Puesto o Final a Terminado
        // Comprobar si se puede avanzar de fase
        // idFaseAnterior = FASE_TERCER_CUARTO_ID 3 o FASE_FINAL_ID 4, idFaseNueva = FASE_TERMINADO_ID 5
        // Si se puede, avanzar la fase del torneo a Terminado
        int idTorneo = torneo.getId();
        int idFaseAnterior = torneo.getFase();// FASE_TERCER_CUARTO_ID 3 o FASE_FINAL_ID 4
        if (!checkFinFase(idTorneo, idFaseAnterior)) {
            return false; // No se puede avanzar, hay registros sin ganador
        }
        torneo.avanzarFase();// FASE_TERMINADO_ID 5
        return true;
    }

    @Override
    public boolean crearTorneo(String nombreTorneo, String arbitro, String alias, String password) {
        // DONE 19: Implementar la creación de un nuevo torneo
        int idxTorneo = -1;
        // Buscar índice de torneo vacío para crear el torneo
        for (int j = 1; j < torneos.length; j++) {
            if (torneos[j] == null) {
                idxTorneo = j;
                break;
            }
        }
        // Si no hay espacio para un nuevo torneo devolver false
        if (idxTorneo == -1) {
            return false;
        }
        // Crear un nuevo torneo en fase sin empezar y asignarlo al array de torneos en su índice correspondiente
        Torneo nuevoTorneo = new Torneo(idxTorneo, nombreTorneo, FASE_SIN_EMPEZAR_ID);
        torneos[idxTorneo] = nuevoTorneo;
        // Crear los 8 registros para los equipos en el array de usuarios
        // en base al id del torneo asigna las posiciones correspondientes
        // utiliza como alias, password y nombre el formato: tX_equipoY
        // siendo x el id del torneo e y el número de equipo del 1 al 8
        // el rol es de equipo
        for (int i = (idxTorneo-1)*10+1; i < (idxTorneo-1)*10+9; i++) {
            usuarios[i] = new Usuario(i, "t" + idxTorneo + "_equipo" + (i-(idxTorneo-1)*10),
                    "t" + idxTorneo + "_equipo" + (i-(idxTorneo-1)*10),
                    "t" + idxTorneo + "_equipo" + (i-(idxTorneo-1)*10),
                    ROL_EQUIPO_ID, idxTorneo, true);
        }
        // Crear el usuario árbitro si se ha indicado, sino ponlo a null
        if (arbitro != null) {
            usuarios[(idxTorneo-1)*10+9] = new Usuario((idxTorneo-1)*10+9, alias, password, alias, ROL_ARBIT_ID, idxTorneo, false);
        } else {
            usuarios[(idxTorneo-1)*10+9] = null;
        }
        // Crear el usuario espectador por defecto en el índice idTorneo*10
        usuarios[(idxTorneo-1)*10+10] = new Usuario((idxTorneo-1)*10+10,
                "t" + idxTorneo + "_espectador",
                "t" + idxTorneo + "_espectador",
                "t" + idxTorneo + "_espectador",
                ROL_ESPEC_ID, idxTorneo, false);
        // Resetea los registros de los partidos del torneo
        for (int i = (idxTorneo-1)*8+1; i < (idxTorneo-1)*8+1+8; i++) {
            registros[i].setEquipo1(0);
            registros[i].setEquipo2(0);
            registros[i].setGanador(0);
            registros[i].setArbitro((idxTorneo-1)*10+9);
        }
        // pon los equipos que van a jugar en cuartos a priori (sin revolver)
        // el equipo 1 contra el 2, el 3 contra el 4, etc.
        // establece la fase de esos registros a sin empezar
        int e = (idxTorneo-1)*10 + 1;
        for (int i = (idxTorneo-1)*8+1; i < (idxTorneo-1)*8+1+4; i++) {
            registros[i].setEquipo1(e++);
            registros[i].setEquipo2(e++);
            registros[i].setFase(FASE_SIN_EMPEZAR_ID);
        }
        // Resetea todos los resultados a 0-0
        for (int i = (idxTorneo-1)*24+1; i < (idxTorneo-1)*24+1+24; i++) {
            resultados[i-1].setValor1(0);
            resultados[i-1].setValor2(0);
        }
        return true;
    }

    @Override
    public EquipoDto[] getEquiposTorneo(int idTorneo) {
        // DONE 20: Implementar la obtención de los equipos de un torneo
        // Devuelve un array con la referencia a los 8 equipos del torneo
        EquipoDto[] equipos = new EquipoDto[8];
        int i = 0;
        for (Usuario usuario : usuarios) {
            if (usuario == null) continue;
            if (usuario.getTorneo() == idTorneo && usuario.getRol() == ROL_EQUIPO_ID) {
                equipos[i++] = new EquipoDto(usuario.getId(), usuario.getNombre());
            }
        }
        return equipos;
    }

    @Override
    public UsuarioRolDto[] getUsuariosRolsEaj(int idTorneo) {
        // DONE 21: Implementar la obtención de los usuarios con rol equipo, árbitro o espectador de un torneo
        // Si el torneo no existe devolver un array de tamaño 0
        // El array devuelto no debe tener referencias nulas y su tamaño debe ser el justo
        int i = 0;
        Torneo torneo = getTorneo(idTorneo);
        if (torneo == null) {
            return new UsuarioRolDto[0];
        }
        UsuarioRolDto[] sel = new UsuarioRolDto[usuarios.length];
        for (Usuario usuario : usuarios) {
            if (usuario == null) continue;
            if (usuario.getTorneo() == idTorneo &&
                    (usuario.getRol() == ROL_JUGAD_ID ||
                            usuario.getRol() == ROL_ARBIT_ID ||
                            usuario.getRol() == ROL_ESPEC_ID)) {
                UsuarioRolDto urd = new UsuarioRolDto(usuario.getAlias(),usuario.getRol());
                sel[i++] = urd;
            }
        }
        return Arrays.copyOfRange(sel, 0, i);
    }

    @Override
    public Usuario getUsuarioById(int idUsuario) {
        // DONE 22: Implementar la obtención de un usuario por su id
        // Si no existe devolver null, asegurarse de que el id está en rango
        if (idUsuario < 0 || idUsuario >= usuarios.length) {
            return null;
        }
        return usuarios[idUsuario];
    }

    @Override
    public boolean insertUsuario(Usuario usuario) {
        // DONE 23: Implementar la inserción de un nuevo usuario de rol equipo, árbitro o espectador
        // Buscar espacio en el array de usuarios entre los id 51 y 60 (ambos incluidos)
        for (int i = 51; i < 61; i++) {
            if (usuarios[i] == null) {
                usuario.setId(i);
                usuarios[i] = usuario;
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean updateUsuario(Usuario usuario) {
        // DONE 24: Implementar la actualización de un usuario existente
        try {
            usuarios[usuario.getId()] = usuario;
        }catch (Exception e) {  return false; }
        return true;
    }

    @Override
    public boolean deleteUsuarioEaj(String alias) {
        // DONE 25: Implementar el borrado de un usuario de rol equipo, árbitro o espectador por su alias
        // Devuelve true si se borra (podría ser que no existiese)
        for (int i = 0; i < usuarios.length; i++) {
            Usuario usuario = usuarios[i];
            if (usuario == null) continue;
            if ( usuario.getAlias().equals(alias) &&
                    (usuario.getRol() == ROL_EQUIPO_ID ||
                            usuario.getRol() == ROL_ARBIT_ID ||
                            usuario.getRol() == ROL_ESPEC_ID) ) {
                usuarios[i] = null;
                return true;
            }
        }
        return false;
    }

    @Override
    public void borrarTorneo(int idTorneo) {
        // DONE 26: Implementar el borrado de un torneo por su id
        // Borrar el torneo y todos sus datos asociados
        // Poner a null la referencia de torneos
        for (int i = 0; i < torneos.length; i++) {
            Torneo torneo = torneos[i];
            if (torneo == null) continue;
            if (torneo.getId() == idTorneo) {
                torneos[i] = null;
            }
        }
        // Poner a null la referencia de los usuarios del torneo
        for (int i = 0; i < usuarios.length; i++) {
            Usuario usuario = usuarios[i];
            if (usuario == null) continue;
            if (usuario.getTorneo() == idTorneo) {
                usuarios[i] = null;
            }
        }
        // Resetea los registros de los partidos del torneo
        for (int i = (idTorneo-1)*8+1; i < (idTorneo-1)*8+1+8; i++) {
            registros[i].setEquipo1(0);
            registros[i].setEquipo2(0);
            registros[i].setGanador(0);
            registros[i].setArbitro(0);
        }
        // Resetea todos los resultados a 0-0
        for (int i = (idTorneo-1)*24+1; i < (idTorneo-1)*24+1+24; i++) {
            resultados[i-1].setValor1(0);
            resultados[i-1].setValor2(0);
        }
    }

}
