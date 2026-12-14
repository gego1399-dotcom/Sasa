package C4;

import java.util.concurrent.Executor;

/* loaded from: classes3.dex */
public abstract class e {
    public static void b() {
        if (!d.b("PROXY_OVERRIDE")) {
            throw new UnsupportedOperationException("Proxy override not supported");
        }
    }

    public abstract void a(Runnable runnable, Executor executor);

    public abstract void c(c cVar, Executor executor, Runnable runnable);
}
