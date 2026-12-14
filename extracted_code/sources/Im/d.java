package im;

import kotlin.Unit;

/* loaded from: classes4.dex */
public final class d extends b {

    /* renamed from: b, reason: collision with root package name */
    public Object f47274b;

    @Override // im.b
    public final Object a(A8.a aVar) {
        Object obj = this.f47274b;
        if (obj == null) {
            return super.a(aVar);
        }
        if (obj != null) {
            return obj;
        }
        throw new IllegalStateException("Single instance created couldn't return value");
    }

    @Override // im.b
    public final void b() {
        this.f47274b = null;
    }

    @Override // im.b
    public final Object c(A8.a aVar) {
        synchronized (this) {
            if (this.f47274b == null) {
                this.f47274b = a(aVar);
            }
            Unit unit = Unit.INSTANCE;
        }
        Object obj = this.f47274b;
        if (obj != null) {
            return obj;
        }
        throw new IllegalStateException("Single instance created couldn't return value");
    }
}
