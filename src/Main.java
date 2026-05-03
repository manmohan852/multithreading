import java.util.concurrent.*;

public class Main {

    static class Service {

        String getUser() {
            sleep(1000);
            return "User";
        }

        String getOrders() {
            sleep(1000);
            return "Orders";
        }

        String getRecommendations() {
            sleep(1000);
            return "Recs";
        }

        void sleep(int ms) {
            try { Thread.sleep(ms); } catch (Exception e) {}
        }
    }

    public static void main(String[] args) {

        Service s = new Service();

        long start = System.currentTimeMillis();

        CompletableFuture<String> userF =
                CompletableFuture.supplyAsync(() -> s.getUser());

        CompletableFuture<String> ordersF =
                CompletableFuture.supplyAsync(() -> s.getOrders());

        CompletableFuture<String> recsF =
                CompletableFuture.supplyAsync(() -> s.getRecommendations());

        CompletableFuture<String> result =
                userF.thenCombine(ordersF, (u, o) -> u + " + " + o)
                        .thenCombine(recsF, (uo, r) -> uo + " + " + r);

        System.out.println(result.join());

//        String user = s.getUser();
//        String orders = s.getOrders();
//        String recs = s.getRecommendations();
//
//        System.out.println(user + " + " + orders + " + " + recs);



        long end = System.currentTimeMillis();

        System.out.println("Time: " + (end - start) + " ms");
    }
}