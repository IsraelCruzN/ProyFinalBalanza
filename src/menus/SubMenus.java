package menus;

import models.*;
import services.*;
import utils.ConsoleUtils;


public class SubMenus {
    private final ConsoleUtils io;
    private final PersonalService personalSrv;
    private final CatalogServices catalogSrv;


    public SubMenus(ConsoleUtils io, PersonalService personalSrv, CatalogServices catalogSrv){
        this.io = io; this.personalSrv = personalSrv; this.catalogSrv = catalogSrv;
    }


    public void menuPersonal(){
        int op;
        do{
            System.out.println("\n-- Personal --");
            System.out.println("1. Registrar");
            System.out.println("2. Listar");
            System.out.println("0. Volver");
            op = io.readInt("Opción");
            try{
                switch(op){
                    case 1 -> {
                        String cod = io.readLine("Código");
                        String nom = io.readLine("Nombres");
                        String ape = io.readLine("Apellidos");
                        String area = io.readLine("Área");
                        Personal p = personalSrv.crear(cod,nom,ape,area);
                        System.out.println("Creado: "+p);
                    }
                    case 2 -> personalSrv.listar().forEach(System.out::println);
                }
            }catch(Exception e){ System.out.println("Error: "+e.getMessage()); }
        }while(op!=0);
    }

    public void menuEspecie(){
        int op;
        do{
            System.out.println("\n-- Especies --");
            System.out.println("1. Registrar especie");
            System.out.println("2. Listar especies");
            System.out.println("0. Volver");
            op = io.readInt("Opción");
            try{
                switch(op){
                    case 1 -> {
                        String cod = io.readLine("Código");
                        String nom = io.readLine("Nombre");
                        Especie e = catalogSrv.crearEspecie(cod, nom);
                        System.out.println("Creada: "+e);
                    }
                    case 2 -> catalogSrv.listarEspecies().forEach(System.out::println);
                }
            }catch(Exception e){ System.out.println("Error: "+e.getMessage()); }
        }while(op!=0);
    }


    public void menuPresentacion(){
        int op;
        do{
            System.out.println("\n-- Presentaciones --");
            System.out.println("1. Registrar presentación");
            System.out.println("2. Listar por especie");
            System.out.println("0. Volver");
            op = io.readInt("Opción");
            try{
                switch(op){
                    case 1 -> {
                        int espId = io.readInt("ID especie");
                        String cod = io.readLine("Código");
                        String nom = io.readLine("Nombre");
                        Presentacion p = catalogSrv.crearPresentacion(cod, nom, espId);
                        System.out.println("Creada: "+p);
                    }
                    case 2 -> {
                        int espId = io.readInt("ID especie");
                        catalogSrv.listarPresentacionesPorEspecie(espId).forEach(System.out::println);
                    }
                }
            }catch(Exception e){ System.out.println("Error: "+e.getMessage()); }
        }while(op!=0);
    }

    public void menuTalla(){
        int op;
        do{
            System.out.println("\n-- Tallas --");
            System.out.println("1. Registrar talla");
            System.out.println("2. Listar por presentación");
            System.out.println("0. Volver");
            op = io.readInt("Opción");
            try{
                switch(op){
                    case 1 -> {
                        int preId = io.readInt("ID presentación");
                        String cod = io.readLine("Código");
                        String nom = io.readLine("Nombre");
                        Talla t = catalogSrv.crearTalla(cod, nom, preId);
                        System.out.println("Creada: "+t);
                    }
                    case 2 -> {
                        int preId = io.readInt("ID presentación");
                        catalogSrv.listarTallasPorPresentacion(preId).forEach(System.out::println);
                    }
                }
            }catch(Exception e){ System.out.println("Error: "+e.getMessage()); }
        }while(op!=0);
    }
}


