package mr.univ.boutique.infrastructure;

import jakarta.annotation.Priority;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;
import mr.univ.boutique.application.Logged;

/** Intercepteur : code transversal exécuté autour des méthodes annotées @Logged. */
@Logged
@Interceptor
@Priority(Interceptor.Priority.APPLICATION)   // active l'intercepteur sans beans.xml
public class LoggingInterceptor {

    @AroundInvoke
    public Object log(InvocationContext ctx) throws Exception {
        long start = System.nanoTime();
        try {
            return ctx.proceed();
        } finally {
            long ms = (System.nanoTime() - start) / 1_000_000;
            System.out.printf("[LOG] %s.%s exécutée en %d ms%n",
                    ctx.getMethod().getDeclaringClass().getSimpleName(), ctx.getMethod().getName(), ms);
        }
    }
}
