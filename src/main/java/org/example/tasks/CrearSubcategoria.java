package org.example.tasks;


import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import org.example.userinterfaces.crearSubcategorias;

import java.util.List;

public class CrearSubcategoria implements Task {

    private  List<CrearSubcategoria> datos;

    public CrearSubcategoria(List<CrearSubcategoria> datos) {
        this.datos =  datos;
    }

    public static CrearSubcategoria crearSubcategoria(
            List<CrearSubcategoria> datos) {
        return  new CrearSubcategoria(datos);

    }

    @Override
    public <T extends Actor> void performAs(T actor) {




        actor.attemptsTo(
                Click.on(crearSubcategorias.BTN_SUBCATEGORIA),
                Click.on(crearSubcategorias.BTN_NUEVA_SUBCATEGORIA),
                Click.on(crearSubcategorias.SELECT_CATEGORIA),
                Click.on(crearSubcategorias.OPCION_SELECT_CATEGORIA),
                Click.on(crearSubcategorias.INPUT_NOMBRE),
                Click.on(crearSubcategorias.BTN_CREAR)
        );
    }
}