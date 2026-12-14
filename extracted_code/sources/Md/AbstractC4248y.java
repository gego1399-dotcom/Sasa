package md;

import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;

/* renamed from: md.y, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC4248y extends AbstractC4236l {

    /* renamed from: j, reason: collision with root package name */
    public static final Ol.d f51864j;

    /* renamed from: k, reason: collision with root package name */
    public static final T f51865k = new T(AbstractC4248y.class);

    /* renamed from: h, reason: collision with root package name */
    public volatile Set f51866h;

    /* renamed from: i, reason: collision with root package name */
    public volatile int f51867i;

    static {
        Throwable th2;
        Ol.d c4247x;
        try {
            c4247x = new C4246w(AtomicReferenceFieldUpdater.newUpdater(AbstractC4248y.class, Set.class, "h"), AtomicIntegerFieldUpdater.newUpdater(AbstractC4248y.class, "i"));
            th2 = null;
        } catch (Throwable th3) {
            th2 = th3;
            c4247x = new C4247x();
        }
        f51864j = c4247x;
        if (th2 != null) {
            f51865k.a().log(Level.SEVERE, "SafeAtomicHelper is broken!", th2);
        }
    }
}
