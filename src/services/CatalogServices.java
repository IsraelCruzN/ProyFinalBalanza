package services;

import models.*;
import repositories.*;


import java.util.List;
import java.util.stream.Collectors;


public class CatalogServices {
    private final EspecieRepository especieRepo;
    private final PresentacionRepository presentacionRepo;
    private final TallaRepository tallaRepo;


    public CatalogServices(EspecieRepository e, PresentacionRepository p, TallaRepository t) {
        this.especieRepo = e; this.presentacionRepo = p; this.tallaRepo = t;
    }


    // ESPECIE
    public Especie crearEspecie(String codigo, String nombre) {
        validarTexto(codigo, "Código especie");
        validarTexto(nombre, "Nombre especie");
        Especie esp = new Especie(codigo, nombre);
        return especieRepo.save(esp);
    }
    public List<Especie> listarEspecies(){ return especieRepo.findAll(); }


    // PRESENTACION
    public Presentacion crearPresentacion(String codigo, String nombre, int especieId) {
        especieRepo.findById(especieId).orElseThrow(() -> new ValidationException("Especie no existe"));
        Presentacion p = new Presentacion(codigo, nombre, especieId);
        return presentacionRepo.save(p);
    }
    public List<Presentacion> listarPresentacionesPorEspecie(int especieId){
        return presentacionRepo.findAll().stream().filter(p->p.getEspecieId()==especieId).collect(Collectors.toList());
    }


    // TALLA
    public Talla crearTalla(String codigo, String nombre, int presentacionId) {
        presentacionRepo.findById(presentacionId).orElseThrow(() -> new ValidationException("Presentación no existe"));
        Talla t = new Talla(codigo, nombre, presentacionId);
        return tallaRepo.save(t);
    }
    public List<Talla> listarTallasPorPresentacion(int presentacionId){
        return tallaRepo.findAll().stream().filter(t->t.getPresentacionId()==presentacionId).collect(Collectors.toList());
    }


    private void validarTexto(String v, String campo){
        if (v==null || v.isBlank()) throw new ValidationException(campo+" es requerido");
    }
}
