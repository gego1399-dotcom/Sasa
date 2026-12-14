package D;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import nl.AbstractC4453d;
import nl.C4452c;

/* loaded from: classes3.dex */
public final class j0 {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference f2948a = new AtomicReference(null);

    /* renamed from: b, reason: collision with root package name */
    public final C4452c f2949b = AbstractC4453d.a();

    public static final void a(j0 j0Var, h0 h0Var) {
        AtomicReference atomicReference = j0Var.f2948a;
        while (true) {
            h0 h0Var2 = (h0) atomicReference.get();
            if (h0Var2 != null && h0Var.f2915a.compareTo(h0Var2.f2915a) < 0) {
                throw new CancellationException("Current mutation had a higher priority");
            }
            while (!atomicReference.compareAndSet(h0Var2, h0Var)) {
                if (atomicReference.get() != h0Var2) {
                    break;
                }
            }
            if (h0Var2 != null) {
                h0Var2.f2916b.b(new g0());
                return;
            }
            return;
        }
    }
}
