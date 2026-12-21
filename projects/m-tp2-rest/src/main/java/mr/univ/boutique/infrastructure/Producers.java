package mr.univ.boutique.infrastructure;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;

import java.time.Clock;
import java.time.ZoneId;

/** Producteurs : fabriquent des objets qu'on ne peut pas annoter (classes du JDK). */
@ApplicationScoped
public class Producers {

    @Produces
    @ApplicationScoped
    Clock clock() {
        return Clock.system(ZoneId.of("Africa/Nouakchott"));
    }
}
