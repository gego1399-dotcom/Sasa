package hl;

import Rd.A0;
import com.shakebugs.shake.internal.V;
import dl.AbstractC3024A;
import dl.G;
import dl.H;
import dl.J;
import fl.EnumC3320a;
import gl.InterfaceC3447i;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public final class l extends e {

    /* renamed from: d, reason: collision with root package name */
    public final Iterable f46459d;

    public l(Iterable iterable, Aj.k kVar, int i10, EnumC3320a enumC3320a) {
        super(kVar, i10, enumC3320a);
        this.f46459d = iterable;
    }

    @Override // hl.e
    public final Object d(fl.w wVar, Continuation continuation) {
        C3609A c3609a = new C3609A(wVar);
        Iterator it = this.f46459d.iterator();
        while (it.hasNext()) {
            J.x(wVar, null, null, new V((InterfaceC3447i) it.next(), c3609a, null, 12), 3);
        }
        return Unit.INSTANCE;
    }

    @Override // hl.e
    public final e e(Aj.k kVar, int i10, EnumC3320a enumC3320a) {
        return new l(this.f46459d, kVar, i10, enumC3320a);
    }

    @Override // hl.e
    public final fl.y g(G g8) {
        Function2 bVar = new G4.b(this, (Continuation) null, 12);
        EnumC3320a enumC3320a = EnumC3320a.f44789a;
        H h6 = H.f42932a;
        fl.v vVar = new fl.v(AbstractC3024A.b(g8, this.f46444a), A0.a(this.f46445b, enumC3320a, null, 4), true, true);
        vVar.j0(h6, vVar, bVar);
        return vVar;
    }
}
