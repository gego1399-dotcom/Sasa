package s0;

import Aj.k;
import Rd.A0;
import h0.C3507s;
import i0.K;
import java.util.List;
import kotlin.jvm.functions.Function2;
import nf.C4430a;

/* renamed from: s0.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4761d implements K, Aj.i {

    /* renamed from: b, reason: collision with root package name */
    public static final C4430a f54718b = new C4430a(29);

    /* renamed from: a, reason: collision with root package name */
    public final C3507s f54719a;

    public C4761d(C3507s c3507s) {
        this.f54719a = c3507s;
    }

    @Override // Aj.k
    public final Object fold(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // Aj.k
    public final Aj.i get(Aj.j jVar) {
        return A0.u(this, jVar);
    }

    @Override // Aj.i
    public final Aj.j getKey() {
        return f54718b;
    }

    @Override // i0.K
    public final List j(Integer num) {
        return this.f54719a.D();
    }

    @Override // Aj.k
    public final k minusKey(Aj.j jVar) {
        return A0.G(this, jVar);
    }

    @Override // Aj.k
    public final k plus(k kVar) {
        return A0.L(this, kVar);
    }
}
