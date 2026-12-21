package mr.univ.boutique.web.api;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;

/** Active Jakarta REST : toutes les ressources sont servies sous /api */
@ApplicationPath("/api")
public class BoutiqueApi extends Application { }
