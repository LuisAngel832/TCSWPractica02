
package org.uv.tcswpractica02;

import java.util.List;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

public class TCSWPractica02 {
    public static void main(String[] args){
        
        DAOEmpleado dao = new DAOEmpleado();
        PojoEmpleado pojo = new PojoEmpleado();
        pojo.setClave(10);
        pojo.setNombre("William");
        pojo.setDireccion("Av 69");
        pojo.setTelefono("77777777");
        boolean res = dao.guardar(pojo);
        if (res) {
          Logger.getLogger(TCSWPractica02.class.getName()).log(Level.INFO,"Se guardo");
        }else{
          Logger.getLogger(TCSWPractica02.class.getName()).log(Level.INFO,"No se guardo");
        }

//        ControllerMensaje controller = new ControllerMensaje();
//        
//        IMensaje msg = new SaludoI();
//        controller.mostrar(msg);
//        controller.mostrar(new SaludoI());
//        controller.mostrar(new DespedidaI());
//    
//    
//    controller.mostrar(new IMensaje()){
//        @Override
//        public void imprimir(){
//        Logger.getLogger(IMensaje.class.getName()).log(Level.INFO,"Otro";
//        
//    }
//    }
}
}

//    private static final Logger LOGGER = Logger.getLogger(TCSWPractica02.class.getName());
//    private static final DAOEmpleado dao = new DAOEmpleado();
//    private static final Scanner sc = new Scanner(System.in);
//
//    public static void main(String[] args) {
//        boolean running = true;
//        while (running) {
//            mostrarMenu();
//            int opcion = leerEntero("Elige una opcion: ");
//            running = procesarOpcion(opcion);
//        }
//        sc.close();
//    }
//
//    private static boolean procesarOpcion(int opcion) {
//        switch (opcion) {
//            case 1:
//                agregarEmpleado();
//                break;
//            case 2:
//                buscarEmpleado();
//                break;
//            case 3:
//                modificarEmpleado();
//                break;
//            case 4:
//                eliminarEmpleado();
//                break;
//            case 5:
//                listarEmpleados();
//                break;
//            case 0:
//                LOGGER.log(Level.INFO, "Saliendo...");
//                return false;
//            default:
//                LOGGER.log(Level.WARNING, "Opcion no valida");
//        }
//        return true;
//    }
//
//    private static void agregarEmpleado() {
//        PojoEmpleado nuevo = new PojoEmpleado();
//        nuevo.setClave(leerLong("Clave: "));
//        nuevo.setNombre(leerLinea("Nombre: "));
//        nuevo.setDireccion(leerLinea("Direccion: "));
//        nuevo.setTelefono(leerLinea("Telefono: "));
//
//        boolean res = dao.guardar(nuevo);
//        if (res) {
//            LOGGER.log(Level.INFO, "Empleado guardado con exito");
//        } else {
//            LOGGER.log(Level.WARNING, "No se pudo guardar");
//        }
//    }
//
//    private static void buscarEmpleado() {
//        long id = leerLong("Clave a buscar: ");
//        PojoEmpleado encontrado = dao.findByID(id);
//        if (encontrado != null) {
//            LOGGER.log(Level.INFO,
//                    "Empleado encontrado: {0} ({1}, Tel: {2})",
//                    new Object[]{encontrado.getNombre(), encontrado.getDireccion(), encontrado.getTelefono()});
//        } else {
//            LOGGER.log(Level.INFO, "No se encontro el empleado.");
//        }
//    }
//
//    private static void modificarEmpleado() {
//        long id = leerLong("Clave del empleado a modificar: ");
//        PojoEmpleado modificado = new PojoEmpleado();
//        modificado.setNombre(leerLinea("Nuevo nombre: "));
//        modificado.setDireccion(leerLinea("Nueva direccion: "));
//        modificado.setTelefono(leerLinea("Nuevo telefono: "));
//
//        PojoEmpleado actualizado = dao.modificar(modificado, id);
//        if (actualizado != null) {
//            LOGGER.log(Level.INFO, "Empleado actualizado: {0}", actualizado.getNombre());
//        } else {
//            LOGGER.log(Level.WARNING, "No se pudo actualizar.");
//        }
//    }
//
//    private static void eliminarEmpleado() {
//        long id = leerLong("Clave del empleado a eliminar: ");
//        PojoEmpleado eliminado = dao.eliminar(id);
//        if (eliminado != null) {
//            LOGGER.log(Level.INFO, "Empleado eliminado: {0}", eliminado.getNombre());
//        } else {
//            LOGGER.log(Level.WARNING, "No se pudo eliminar.");
//        }
//    }
//
//    private static void listarEmpleados() {
//        List<PojoEmpleado> lista = dao.findAll();
//        LOGGER.log(Level.INFO, "--- LISTA DE EMPLEADOS ---");
//        for (PojoEmpleado e : lista) {
//            LOGGER.log(Level.INFO, "{0} - {1} | {2} | {3}",
//                    new Object[]{e.getClave(), e.getNombre(), e.getDireccion(), e.getTelefono()});
//        }
//    }
//
//    private static void mostrarMenu() {
//        LOGGER.log(Level.INFO, ""); 
//        LOGGER.log(Level.INFO, "=== MENU EMPLEADOS ===");
//        LOGGER.log(Level.INFO, "1. Agregar empleado");
//        LOGGER.log(Level.INFO, "2. Buscar empleado por ID");
//        LOGGER.log(Level.INFO, "3. Modificar empleado");
//        LOGGER.log(Level.INFO, "4. Eliminar empleado");
//        LOGGER.log(Level.INFO, "5. Listar todos");
//        LOGGER.log(Level.INFO, "0. Salir");
//    }
//
//    private static String leerLinea(String prompt) {
//        LOGGER.log(Level.INFO, "{0}", prompt);
//        String s = sc.nextLine();
//        while (s == null || s.trim().isEmpty()) {
//            LOGGER.log(Level.WARNING, "Entrada vacia. Intenta de nuevo.");
//            LOGGER.log(Level.INFO, "{0}", prompt);
//            s = sc.nextLine();
//        }
//        return s.trim();
//    }
//
//    private static int leerEntero(String prompt) {
//        while (true) {
//            LOGGER.log(Level.INFO, "{0}", prompt);
//            String s = sc.nextLine();
//            try {
//                return Integer.parseInt(s.trim());
//            } catch (NumberFormatException ex) {
//                LOGGER.log(Level.WARNING, "Debes ingresar un numero entero.");
//            }
//        }
//    }
//
//    private static long leerLong(String prompt) {
//        while (true) {
//            LOGGER.log(Level.INFO, "{0}", prompt);
//            String s = sc.nextLine();
//            try {
//                return Long.parseLong(s.trim());
//            } catch (NumberFormatException ex) {
//                LOGGER.log(Level.WARNING, "Debes ingresar un numero valido (long).");
//            }
//        }
//    }
//}
