import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.lang.reflect.Array;

public class Ejemplo03 {
    public static void main(String[] args) {

        Flux.fromArray(new String[]{"Tom", "Melissa", "Steve", "Megan"})
                .flatMap(Ejemplo03::ponerNombreModificiadoEnMono)
                .subscribe(System.out::println);
    }

    private static Mono<String> ponerNombreModificiadoEnMono(String nombre){
        return Mono.just(nombre.concat(" modificado"));
    }
}
