package mr.univ.boutique.web.api;

/** Format d'erreur unique de l'API. */
public record ApiError(int status, String error, String message, String timestamp) { }
