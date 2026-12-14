package G0;

import A.P;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public abstract class E {

    /* renamed from: a, reason: collision with root package name */
    public Function1 f5289a;

    public abstract void a(C0.d dVar);

    public Function1 b() {
        return this.f5289a;
    }

    public final void c() {
        Function1 b7 = b();
        if (b7 != null) {
            b7.invoke(this);
        }
    }

    public void d(P p10) {
        this.f5289a = p10;
    }
}
