package cinema.dominio.pricing;

import cinema.dominio.CinemaTheater;

import java.util.List;

public class TicketPricingStrategyFactory {

    private final List<CinemaPricingStrategy> strategies;

    public TicketPricingStrategyFactory(List<CinemaPricingStrategy> strategies){
        this.strategies = strategies;
    }

    public CinemaPricingStrategy getStrategy(CinemaTheater cinema){
       return strategies.stream()
               .filter(s -> s.supports(cinema))
               .findFirst()
               .orElseThrow();
    }
}
