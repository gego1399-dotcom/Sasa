package V;

import Q0.InterfaceC0716w;
import Rj.J;
import h0.H0;
import kotlin.KotlinNothingValueException;
import q1.o;
import z0.C5365c;

/* loaded from: classes3.dex */
public final class d implements W.e {

    /* renamed from: a, reason: collision with root package name */
    public final long f16417a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f16418b;

    public d(e eVar, long j10) {
        this.f16418b = eVar;
        this.f16417a = j10;
    }

    @Override // W.e
    public final C5365c J(InterfaceC0716w interfaceC0716w) {
        return o.b(O(interfaceC0716w), 0L);
    }

    @Override // W.e
    public final long O(InterfaceC0716w interfaceC0716w) {
        InterfaceC0716w interfaceC0716w2 = (InterfaceC0716w) ((H0) this.f16418b.f16420r).getValue();
        if (interfaceC0716w2 != null) {
            return interfaceC0716w.c(interfaceC0716w2, this.f16417a);
        }
        H.b.d("Tried to open context menu before the anchor was placed.");
        throw new KotlinNothingValueException();
    }

    @Override // W.e
    public final S.c v() {
        return J.j(this.f16418b);
    }
}
