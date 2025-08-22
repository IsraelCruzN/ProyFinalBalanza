package services;

import models.Personal;
import repositories.PersonalRepository;
import java.util.List;


public class PersonalService {
    private final PersonalRepository repo;
    public PersonalService(PersonalRepository repo){ this.repo = repo; }


    public Personal crear(String codigo, String nombres, String apellidos, String area){
        if(codigo==null||codigo.isBlank()) throw new ValidationException("Código personal es requerido");
        Personal p = new Personal(codigo,nombres,apellidos,area);
        return repo.save(p);
    }
    public List<Personal> listar(){ return repo.findAll(); }
}
