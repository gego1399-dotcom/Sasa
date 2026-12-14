package h4;

import Pd.c;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final c f46138a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicInteger f46139b = new AtomicInteger(0);

    /* renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f46140c = new AtomicBoolean(false);

    public a(c cVar) {
        this.f46138a = cVar;
    }

    public final boolean a() {
        synchronized (this) {
            if (this.f46140c.get()) {
                return false;
            }
            this.f46139b.incrementAndGet();
            return true;
        }
    }

    public final void b() {
        synchronized (this) {
            this.f46139b.decrementAndGet();
            if (this.f46139b.get() < 0) {
                throw new IllegalStateException("Unbalanced call to unblock() detected.");
            }
            Unit unit = Unit.INSTANCE;
        }
    }
}
