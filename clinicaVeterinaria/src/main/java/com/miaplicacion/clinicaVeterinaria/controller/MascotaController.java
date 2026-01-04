package com.miaplicacion.clinicaVeterinaria.controller;

import com.miaplicacion.clinicaVeterinaria.model.Mascota;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class MascotaController {
private List<Mascota> listaMascotas=new ArrayList<>();
    public MascotaController() {
        listaMascotas.add(new Mascota("1", "Firulais", "Perro", 2018, "Juan Perez"));
        listaMascotas.add(new Mascota("2", "Michi", "Gato", 2019, "Ana Gomez"));
        listaMascotas.add(new Mascota("3", "Nemo", "Pez", 2020, "Carlos Lopez"));
    }

    @GetMapping("/mascotas")
    public List<Mascota> obtenerMascotas() {
        return listaMascotas;
    }
    @GetMapping("/mascotas/{id}")
    public Mascota obtenerMascotaPorId(@PathVariable String id){
      for(Mascota m:listaMascotas){
          if(m.getId().equals(id)){
              return m;
          }
      }
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Mascota no encontrada");
    }
    @GetMapping("/mascotas/buscar")
    public List<Mascota> buscarMascotas(@RequestParam int edad) {
        List<Mascota> resultados = new ArrayList<>();
        for (Mascota m : listaMascotas) {
            //Lógica de búsqueda por edad (no implementada en este ejemplo)
            if (m.calcularEdad() < edad) {
                resultados.add(m);
            }
        }
        return resultados;
    }

        @PostMapping("/nuevaMascotas")
        public ResponseEntity<Mascota> agregarLibro(@RequestBody Mascota nuevaMascota){
            listaMascotas.add(nuevaMascota);
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(nuevaMascota);
    }

}
