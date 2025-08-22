package menus;

import models.Peso;
import services.PesoService;
import utils.ConsoleUtils;


import java.time.LocalDate;


public class PesoMenu {
    private final ConsoleUtils io;
    private final PesoService pesoSrv;


    public PesoMenu(ConsoleUtils io, PesoService pesoSrv){ this.io=io; this.pesoSrv=pesoSrv; }


    public void menu(){
        int op;
        do{
            System.out.println("\n-- Pesajes --");
            System.out.println("1. Registrar peso");
            System.out.println("2. Listar por fecha producción");
            System.out.println("3. Total Kg por fecha producción");
            System.out.println("0. Volver");
            op = io.readInt("Opción");
            try{
                switch(op){
                    case 1 -> {
                        LocalDate f = io.readDate("Fecha producción");
                        int perId = io.readInt("ID personal");
                        int espId = io.readInt("ID especie");
                        int preId = io.readInt("ID presentación");
                        int talId = io.readInt("ID talla");
                        double kg = io.readDouble("Peso (kg)");
                        Peso p = pesoSrv.registrar(f, perId, espId, preId, talId, kg);
                        System.out.println("Registrado con ID: "+p.getId());
                    }
                    case 2 -> {
                        LocalDate f = io.readDate("Fecha producción");
                        pesoSrv.listarPorFechaProduccion(f).forEach(pe-> System.out.printf("[%d] %s per=%d esp=%d pre=%d tal=%d kg=%.3f%n",
                                pe.getId(), pe.getFechaHoraPesada(), pe.getPersonalId(), pe.getEspecieId(), pe.getPresentacionId(), pe.getTallaId(), pe.getPesoKg()));
                    }
                    case 3 -> {
                        LocalDate f = io.readDate("Fecha producción");
                        System.out.println("Total kg: "+ pesoSrv.totalKgPorFecha(f));
                    }
                }
            }catch(Exception e){ System.out.println("Error: "+e.getMessage()); }
        }while(op!=0);
    }
}
