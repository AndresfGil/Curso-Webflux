import org.junit.Test;
import reactor.core.publisher.Flux;
import reactor.test.StepVerifier;

public class EjemplosTest {

    @Test
    public void testFlux(){
        Flux<Integer> fluxToTest = Flux.just(1,2,3,4,5);

        //Creamos prueba
        StepVerifier.create(fluxToTest)
                .expectNext(1)
                .expectNext(2)
                .expectNext(3)
                .expectNext(4)
                .expectNext(5)
                .expectComplete()
                .verify();
    }

    @Test
    public void testFluxString(){
        Flux<String> fluxToTest = Flux.just("Tomas", "Jessica", "Andres", "Juan", "Monica", "Steve")
                .filter(nombre -> nombre.length() <= 5)
                        .map(String::toUpperCase);

        //Crear prueba

        StepVerifier.create(fluxToTest)
                .expectNext("TOMAS")
                .expectNext("JUAN")
                .expectNextMatches(nombre -> nombre.startsWith("ST"))
                .expectComplete()
                .verify();
    }
}
