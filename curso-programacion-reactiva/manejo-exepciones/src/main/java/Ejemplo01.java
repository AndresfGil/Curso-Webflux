import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class Ejemplo01 {
    public static void main(String[] args) {

        Flux.just(2,7,10)
                .concatWith(Flux.error(new RuntimeException("Execption ocurred")))
                .concatWith(Mono.just(12))
                //.onErrorReturn(72)
                .onErrorResume(err -> {
                    System.out.println("Error :" + err);
                    return Mono.just(12);
                })
                .log()
                .subscribe();




    }
}
