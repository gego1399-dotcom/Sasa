package Wi;

import com.google.android.gms.internal.auth.AbstractC2083t;
import java.util.Objects;

/* loaded from: classes4.dex */
public abstract class b implements c {
    public final void a(d dVar) {
        Objects.requireNonNull(dVar, "observer is null");
        try {
            b(dVar);
        } catch (NullPointerException e10) {
            throw e10;
        } catch (Throwable th2) {
            AbstractC2083t.O(th2);
            K0.c.J(th2);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th2);
            throw nullPointerException;
        }
    }

    public abstract void b(d dVar);
}
