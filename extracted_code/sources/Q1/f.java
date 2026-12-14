package Q1;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class f extends e {

    /* renamed from: d, reason: collision with root package name */
    public final Object f12708d;

    public f(int i10) {
        super(i10);
        this.f12708d = new Object();
    }

    @Override // Q1.e, Q1.d
    public final boolean a(Object instance) {
        boolean a2;
        Intrinsics.d(instance, "instance");
        synchronized (this.f12708d) {
            a2 = super.a(instance);
        }
        return a2;
    }

    @Override // Q1.e, Q1.d
    public final Object b() {
        Object b7;
        synchronized (this.f12708d) {
            b7 = super.b();
        }
        return b7;
    }
}
