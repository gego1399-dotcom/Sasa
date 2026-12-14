package nc;

import java.util.Objects;

/* loaded from: classes.dex */
public final class E0 extends AbstractC4398l {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f52266e = 1;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f52267f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E0(E3.d dVar, InterfaceC4409p0 interfaceC4409p0) {
        super(interfaceC4409p0);
        this.f52267f = dVar;
    }

    @Override // nc.AbstractC4398l
    public final void a() {
        switch (this.f52266e) {
            case 0:
                ((O0) this.f52267f).H();
                break;
            default:
                E3.d dVar = (E3.d) this.f52267f;
                q1 q1Var = (q1) dVar.f3795d;
                q1Var.B();
                C4390i0 c4390i0 = (C4390i0) q1Var.f50144b;
                dVar.a(c4390i0.f52678l.elapsedRealtime(), false, false);
                r rVar = c4390i0.f52679o;
                C4390i0.j(rVar);
                rVar.E(c4390i0.f52678l.elapsedRealtime());
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E0(O0 o02, InterfaceC4409p0 interfaceC4409p0) {
        super(interfaceC4409p0);
        Objects.requireNonNull(o02);
        this.f52267f = o02;
    }
}
