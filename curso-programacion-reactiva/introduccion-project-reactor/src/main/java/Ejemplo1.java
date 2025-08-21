import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.List;


public class Ejemplo1 {


    public static void main(String[] args) {

        List<Integer> elementosFromMono = new ArrayList<>();
        List<Integer> elementosFromFlux = new ArrayList<>();

    //MONO  Y  FLUX
//        Creamos un Mono
        Mono<Integer> mono = Mono.just(121);

//        Creamos un Flux
        Flux<Integer> flux = Flux.just(12, 14, 15, 11, 6, 3);

//        Suscripcion al mono
        mono.subscribe(elementosFromMono::add);

//        Suscripcion a flux
        flux.subscribe(elementosFromFlux::add);

        System.out.println(elementosFromMono);
        System.out.println(elementosFromFlux);
    }


}
