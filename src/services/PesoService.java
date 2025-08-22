package services;

import models.Peso;
import repositories.*;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;


public class PesoService {
    private final PesoRepository pesoRepo;
    private final PersonalRepository personalRepo;
    private final EspecieRepository especieRepo;
    private final PresentacionRepository presentacionRepo;
    private final TallaRepository tallaRepo;


    public PesoService(PesoRepository pr, PersonalRepository per, EspecieRepository er, PresentacionRepository prr, TallaRepository tr){
        this.pesoRepo=pr; this.personalRepo=per; this.especieRepo=er; this.presentacionRepo=prr; this.tallaRepo=tr;
    }


    public Peso registrar(LocalDate fechaProd, int personalId, int especieId, int presentacionId, int tallaId, double pesoKg){
        if (pesoKg<=0) throw new ValidationException("El peso debe ser > 0");
        personalRepo.findById(personalId).orElseThrow(() -> new ValidationException("Personal no existe"));
        especieRepo.findById(especieId).orElseThrow(() -> new ValidationException("Especie no existe"));
        presentacionRepo.findById(presentacionId).orElseThrow(() -> new ValidationException("Presentación no existe"));
        tallaRepo.findById(tallaId).orElseThrow(() -> new ValidationException("Talla no existe"));


        Peso p = new Peso();
        p.setFechaProduccion(fechaProd);
        p.setFechaHoraPesada(LocalDateTime.now());
        p.setPersonalId(personalId);
        p.setEspecieId(especieId);
        p.setPresentacionId(presentacionId);
        p.setTallaId(tallaId);
        p.setPesoKg(pesoKg);
        return pesoRepo.save(p);
    }


    public List<Peso> listarPorFechaProduccion(LocalDate fecha){
        return pesoRepo.findAll().stream().filter(p->p.getFechaProduccion().equals(fecha)).collect(Collectors.toList());
    }
    public double totalKgPorFecha(LocalDate fecha){
        return listarPorFechaProduccion(fecha).stream().mapToDouble(Peso::getPesoKg).sum();
    }
}
