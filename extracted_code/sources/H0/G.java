package h0;

import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final class G implements s0 {

    /* renamed from: a, reason: collision with root package name */
    public final Function1 f45724a;

    /* renamed from: b, reason: collision with root package name */
    public H f45725b;

    public G(Function1 function1) {
        this.f45724a = function1;
    }

    @Override // h0.s0
    public final void a() {
        this.f45725b = (H) this.f45724a.invoke(C3474b.f45782b);
    }

    @Override // h0.s0
    public final void j() {
    }

    @Override // h0.s0
    public final void n() {
        H h6 = this.f45725b;
        if (h6 != null) {
            h6.dispose();
        }
        this.f45725b = null;
    }
}
