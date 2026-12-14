package D;

import S0.AbstractC0882q;
import a0.C1067V;
import gl.InterfaceC3448j;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class D implements InterfaceC3448j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2809a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2810b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2811c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2812d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2813e;

    public /* synthetic */ D(Object obj, Object obj2, Object obj3, Object obj4, int i10) {
        this.f2809a = i10;
        this.f2810b = obj;
        this.f2811c = obj2;
        this.f2812d = obj3;
        this.f2813e = obj4;
    }

    @Override // gl.InterfaceC3448j
    public final Object emit(Object obj, Continuation continuation) {
        switch (this.f2809a) {
            case 0:
                G.i iVar = (G.i) obj;
                kotlin.jvm.internal.u uVar = (kotlin.jvm.internal.u) this.f2812d;
                kotlin.jvm.internal.u uVar2 = (kotlin.jvm.internal.u) this.f2811c;
                kotlin.jvm.internal.u uVar3 = (kotlin.jvm.internal.u) this.f2810b;
                boolean z5 = true;
                if (iVar instanceof G.l) {
                    uVar3.f50900a++;
                } else if (iVar instanceof G.m) {
                    uVar3.f50900a--;
                } else if (iVar instanceof G.k) {
                    uVar3.f50900a--;
                } else if (iVar instanceof G.g) {
                    uVar2.f50900a++;
                } else if (iVar instanceof G.h) {
                    uVar2.f50900a--;
                } else if (iVar instanceof G.d) {
                    uVar.f50900a++;
                } else if (iVar instanceof G.e) {
                    uVar.f50900a--;
                }
                int i10 = uVar3.f50900a;
                boolean z6 = false;
                boolean z10 = i10 > 0;
                boolean z11 = uVar2.f50900a > 0;
                boolean z12 = uVar.f50900a > 0;
                E e10 = (E) this.f2813e;
                if (e10.f2815p != z10) {
                    e10.f2815p = z10;
                    z6 = true;
                }
                if (e10.f2816q != z11) {
                    e10.f2816q = z11;
                    z6 = true;
                }
                if (e10.f2817r != z12) {
                    e10.f2817r = z12;
                } else {
                    z5 = z6;
                }
                if (z5) {
                    AbstractC0882q.i(e10);
                }
                break;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                C1067V c1067v = (C1067V) this.f2812d;
                P.Z z13 = (P.Z) this.f2810b;
                if (booleanValue && z13.b()) {
                    P.W.w((i1.x) this.f2811c, z13, c1067v.o(), (i1.k) this.f2813e, c1067v.f19482b);
                } else {
                    P.W.p(z13);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
