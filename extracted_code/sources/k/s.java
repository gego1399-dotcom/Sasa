package K;

import B.AbstractC0130d;
import B.AbstractC0159s;
import B.C0133e0;
import B.C0150n;
import B.Q0;
import D.f0;
import D4.AbstractC0257e;
import F.C0321a;
import F.C0347n;
import F.Z;
import F.z0;
import Fi.N;
import L.B;
import L.C0562e;
import L.v;
import L.x;
import L.z;
import androidx.compose.ui.node.LayoutNode;
import com.google.android.recaptcha.internal.I7;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import dl.E0;
import dl.G;
import dl.J;
import h0.H0;
import h0.InterfaceC3475b0;
import h0.W;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import nf.C4430a;
import q0.AbstractC4628k;
import q1.InterfaceC4633e;
import r0.AbstractC4681f;

/* loaded from: classes3.dex */
public final class s implements z0 {

    /* renamed from: x, reason: collision with root package name */
    public static final I7 f8746x = AbstractC4628k.b(new Aj.c(6, 0), new Z(22));

    /* renamed from: a, reason: collision with root package name */
    public final a f8747a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f8748b;

    /* renamed from: c, reason: collision with root package name */
    public n f8749c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f8750d;

    /* renamed from: e, reason: collision with root package name */
    public final D0.a f8751e;

    /* renamed from: f, reason: collision with root package name */
    public final InterfaceC3475b0 f8752f;

    /* renamed from: g, reason: collision with root package name */
    public final G.j f8753g;

    /* renamed from: h, reason: collision with root package name */
    public float f8754h;

    /* renamed from: i, reason: collision with root package name */
    public final C0347n f8755i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f8756j;

    /* renamed from: k, reason: collision with root package name */
    public LayoutNode f8757k;

    /* renamed from: l, reason: collision with root package name */
    public final q f8758l;
    public final C0562e m;
    public final androidx.compose.foundation.lazy.layout.c n;

    /* renamed from: o, reason: collision with root package name */
    public final C0321a f8759o;

    /* renamed from: p, reason: collision with root package name */
    public final z f8760p;

    /* renamed from: q, reason: collision with root package name */
    public final N f8761q;

    /* renamed from: r, reason: collision with root package name */
    public final v f8762r;

    /* renamed from: s, reason: collision with root package name */
    public final InterfaceC3475b0 f8763s;

    /* renamed from: t, reason: collision with root package name */
    public final InterfaceC3475b0 f8764t;
    public final InterfaceC3475b0 u;

    /* renamed from: v, reason: collision with root package name */
    public final InterfaceC3475b0 f8765v;

    /* renamed from: w, reason: collision with root package name */
    public final Y.i f8766w;

    public s(int i10, int i11) {
        a aVar = new a();
        aVar.f8647a = -1;
        aVar.f8650d = -1;
        this.f8747a = aVar;
        D0.a aVar2 = new D0.a();
        aVar2.f3051b = androidx.compose.runtime.d.g(i10);
        aVar2.f3052c = androidx.compose.runtime.d.g(i11);
        aVar2.f3054e = new L.t(i10);
        this.f8751e = aVar2;
        n nVar = u.f8767a;
        W w6 = W.f45773c;
        this.f8752f = androidx.compose.runtime.d.i(nVar, w6);
        this.f8753g = new G.j();
        this.f8755i = new C0347n(new B9.e(13, this));
        this.f8756j = true;
        this.f8758l = new q(this);
        this.m = new C0562e();
        this.n = new androidx.compose.foundation.lazy.layout.c();
        this.f8759o = new C0321a(1);
        this.f8760p = new z(new p(this, i10));
        this.f8761q = new N(12, this);
        this.f8762r = new v();
        Unit unit = Unit.INSTANCE;
        this.f8763s = androidx.compose.runtime.d.i(unit, w6);
        Boolean bool = Boolean.FALSE;
        this.f8764t = androidx.compose.runtime.d.j(bool);
        this.u = androidx.compose.runtime.d.j(bool);
        this.f8765v = androidx.compose.runtime.d.i(unit, w6);
        Y.i iVar = new Y.i();
        Q0 q02 = AbstractC0130d.f1155j;
        Float valueOf = Float.valueOf(BitmapDescriptorFactory.HUE_RED);
        iVar.f18535b = new C0150n(q02, valueOf, (AbstractC0159s) q02.f1066a.invoke(valueOf), Long.MIN_VALUE, Long.MIN_VALUE, false);
        this.f8766w = iVar;
    }

    public static Object i(s sVar, int i10, Cj.i iVar) {
        sVar.getClass();
        Object a2 = sVar.a(f0.f2907a, new C0133e0(sVar, i10, null, 4), iVar);
        return a2 == Bj.h.getCOROUTINE_SUSPENDED() ? a2 : Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0061, code lost:
    
        if (r5.f8755i.a(r6, r7, r0) != r1) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0063, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0051, code lost:
    
        if (r5.m.h(r0) == r1) goto L21;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // F.z0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(D.f0 r6, kotlin.jvm.functions.Function2 r7, Cj.c r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof K.r
            if (r0 == 0) goto L13
            r0 = r8
            K.r r0 = (K.r) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            K.r r0 = new K.r
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.f8745l
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.n
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3f
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.a(r8)
            goto L64
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            Cj.i r6 = r0.f8744k
            r7 = r6
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            D.f0 r6 = r0.f8743j
            kotlin.ResultKt.a(r8)
            goto L54
        L3f:
            kotlin.ResultKt.a(r8)
            r0.f8743j = r6
            r8 = r7
            Cj.i r8 = (Cj.i) r8
            r0.f8744k = r8
            r0.n = r4
            L.e r8 = r5.m
            java.lang.Object r8 = r8.h(r0)
            if (r8 != r1) goto L54
            goto L63
        L54:
            r8 = 0
            r0.f8743j = r8
            r0.f8744k = r8
            r0.n = r3
            F.n r8 = r5.f8755i
            java.lang.Object r6 = r8.a(r6, r7, r0)
            if (r6 != r1) goto L64
        L63:
            return r1
        L64:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: K.s.a(D.f0, kotlin.jvm.functions.Function2, Cj.c):java.lang.Object");
    }

    @Override // F.z0
    public final boolean b() {
        return this.f8755i.b();
    }

    @Override // F.z0
    public final boolean c() {
        return ((Boolean) ((H0) this.u).getValue()).booleanValue();
    }

    @Override // F.z0
    public final boolean d() {
        return ((Boolean) ((H0) this.f8764t).getValue()).booleanValue();
    }

    @Override // F.z0
    public final float e(float f6) {
        return this.f8755i.e(f6);
    }

    public final void f(n nVar, boolean z5, boolean z6) {
        String str;
        long j10;
        AbstractC4681f j11;
        Function1 e10;
        AbstractC4681f n;
        Q0 q02 = AbstractC0130d.f1155j;
        List list = nVar.f8719k;
        int i10 = nVar.n;
        int i11 = nVar.f8710b;
        o oVar = nVar.f8709a;
        this.f8760p.f9512e = list.size();
        Y.i iVar = this.f8766w;
        D0.a aVar = this.f8751e;
        Continuation continuation = null;
        if (!z5 && this.f8748b) {
            this.f8749c = nVar;
            j11 = C4430a.j();
            e10 = j11 != null ? j11.e() : null;
            n = C4430a.n(j11);
            try {
                if (((Number) ((H0) ((C0150n) iVar.f18535b).f1235b).getValue()).floatValue() != BitmapDescriptorFactory.HUE_RED && oVar != null && oVar.f8724a == aVar.i() && i11 == aVar.j()) {
                    E0 e02 = (E0) iVar.f18534a;
                    if (e02 != null) {
                        e02.b(null);
                    }
                    iVar.f18535b = new C0150n(q02, Float.valueOf(BitmapDescriptorFactory.HUE_RED), null, 60);
                }
                Unit unit = Unit.INSTANCE;
                C4430a.r(j11, n, e10);
                return;
            } finally {
            }
        }
        if (z5) {
            this.f8748b = true;
        }
        ((H0) this.u).setValue(Boolean.valueOf(((oVar != null ? oVar.f8724a : 0) == 0 && i11 == 0) ? false : true));
        ((H0) this.f8764t).setValue(Boolean.valueOf(nVar.f8711c));
        this.f8754h -= nVar.f8712d;
        ((H0) this.f8752f).setValue(nVar);
        if (z6) {
            aVar.getClass();
            if (!(((float) i11) >= BitmapDescriptorFactory.HUE_RED)) {
                H.b.c("scrollOffset should be non-negative");
            }
            ((h0.E0) aVar.f3052c).g(i11);
        } else {
            o oVar2 = (o) CollectionsKt.L(list);
            o oVar3 = (o) CollectionsKt.W(list);
            if (oVar2 != null) {
                str = "scrollOffset should be non-negative";
                j10 = oVar2.f8724a;
            } else {
                str = "scrollOffset should be non-negative";
                j10 = -1;
            }
            AbstractC0257e.p(j10, "firstVisibleItem:index");
            AbstractC0257e.p(oVar3 != null ? oVar3.f8724a : -1L, "lastVisibleItem:index");
            aVar.getClass();
            aVar.f3053d = oVar != null ? oVar.f8732i : null;
            if (aVar.f3050a || i10 > 0) {
                aVar.f3050a = true;
                if (!(((float) i11) >= BitmapDescriptorFactory.HUE_RED)) {
                    H.b.c(str);
                }
                aVar.o(oVar != null ? oVar.f8724a : 0, i11);
            }
            if (this.f8756j) {
                a aVar2 = this.f8747a;
                int i12 = aVar2.f8647a;
                boolean z10 = aVar2.f8649c;
                if (i12 != -1 && !list.isEmpty() && i12 != a.a(nVar, z10)) {
                    aVar2.f8647a = -1;
                    x xVar = aVar2.f8648b;
                    if (xVar != null) {
                        xVar.cancel();
                    }
                    aVar2.f8648b = null;
                }
                int i13 = aVar2.f8650d;
                if (i13 != -1 && aVar2.f8651e != BitmapDescriptorFactory.HUE_RED && i13 != i10 && !list.isEmpty()) {
                    int a2 = a.a(nVar, aVar2.f8651e < BitmapDescriptorFactory.HUE_RED);
                    if (a2 >= 0 && a2 < i10) {
                        aVar2.f8647a = a2;
                        aVar2.f8648b = N.F(this.f8761q, a2);
                    }
                }
                aVar2.f8650d = i10;
            }
        }
        if (z5) {
            float f6 = nVar.f8714f;
            InterfaceC4633e interfaceC4633e = nVar.f8717i;
            G g8 = nVar.f8716h;
            iVar.getClass();
            if (f6 <= interfaceC4633e.i0(B.f9400a)) {
                return;
            }
            j11 = C4430a.j();
            e10 = j11 != null ? j11.e() : null;
            n = C4430a.n(j11);
            try {
                float floatValue = ((Number) ((H0) ((C0150n) iVar.f18535b).f1235b).getValue()).floatValue();
                E0 e03 = (E0) iVar.f18534a;
                if (e03 != null) {
                    e03.b(null);
                }
                C0150n c0150n = (C0150n) iVar.f18535b;
                if (c0150n.f1239f) {
                    iVar.f18535b = AbstractC0130d.f(c0150n, floatValue - f6);
                } else {
                    iVar.f18535b = new C0150n(q02, Float.valueOf(-f6), null, 60);
                }
                iVar.f18534a = J.x(g8, null, null, new C0133e0(iVar, continuation, 5), 3);
                Unit unit2 = Unit.INSTANCE;
                C4430a.r(j11, n, e10);
            } finally {
            }
        }
    }

    public final n g() {
        return (n) ((H0) this.f8752f).getValue();
    }

    public final void h(float f6, n nVar) {
        x xVar;
        x xVar2;
        if (this.f8756j) {
            List list = nVar.f8719k;
            List list2 = nVar.f8719k;
            boolean isEmpty = list.isEmpty();
            a aVar = this.f8747a;
            if (!isEmpty) {
                boolean z5 = f6 < BitmapDescriptorFactory.HUE_RED;
                int a2 = a.a(nVar, z5);
                if (a2 >= 0 && a2 < nVar.n) {
                    if (a2 != aVar.f8647a) {
                        if (aVar.f8649c != z5) {
                            aVar.f8647a = -1;
                            x xVar3 = aVar.f8648b;
                            if (xVar3 != null) {
                                xVar3.cancel();
                            }
                            aVar.f8648b = null;
                        }
                        aVar.f8649c = z5;
                        aVar.f8647a = a2;
                        aVar.f8648b = N.F(this.f8761q, a2);
                    }
                    if (z5) {
                        o oVar = (o) CollectionsKt.V(list2);
                        if (((oVar.f8735l + oVar.m) + nVar.f8723q) - nVar.m < (-f6) && (xVar2 = aVar.f8648b) != null) {
                            xVar2.a();
                        }
                    } else if (nVar.f8720l - ((o) CollectionsKt.J(list2)).f8735l < f6 && (xVar = aVar.f8648b) != null) {
                        xVar.a();
                    }
                }
            }
            aVar.f8651e = f6;
        }
    }
}
