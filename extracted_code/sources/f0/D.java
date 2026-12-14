package f0;

import A0.AbstractC0073q;
import A0.C0076u;
import A0.O;
import A0.P;
import A0.T;
import B.E0;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import d1.C2839j;
import h0.C3507s;
import h0.InterfaceC3500o;
import h0.O0;
import h1.AbstractC3530i;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import o1.C4464a;
import o1.C4465b;
import o1.C4466c;
import o1.C4467d;
import o1.C4468e;
import o1.C4472i;
import o1.C4474k;
import o1.C4475l;

/* loaded from: classes3.dex */
public final class D extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d1.M f44274c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d1.M f44275d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f44276e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ O0 f44277f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Function2 f44278g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f44279h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ O0 f44280i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(d1.M m, d1.M m6, float f6, E0 e02, Function2 function2, boolean z5, E0 e03) {
        super(2);
        this.f44274c = m;
        this.f44275d = m6;
        this.f44276e = f6;
        this.f44277f = e02;
        this.f44278g = function2;
        this.f44279h = z5;
        this.f44280i = e03;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        d1.v vVar;
        d1.u uVar;
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
        if ((((Number) obj2).intValue() & 3) == 2) {
            C3507s c3507s = (C3507s) interfaceC3500o;
            if (c3507s.z()) {
                c3507s.Q();
                return Unit.INSTANCE;
            }
        }
        d1.M m = this.f44274c;
        d1.E e10 = m.f41649a;
        d1.M m6 = this.f44275d;
        d1.E e11 = m6.f41649a;
        o1.o oVar = d1.F.f41621d;
        o1.o oVar2 = e10.f41604a;
        o1.o oVar3 = e11.f41604a;
        boolean z5 = oVar2 instanceof C4465b;
        o1.o oVar4 = o1.n.f53344a;
        float f6 = this.f44276e;
        if (!z5 && !(oVar3 instanceof C4465b)) {
            long p10 = A0.M.p(oVar2.a(), oVar3.a(), f6);
            if (p10 != 16) {
                oVar4 = new C4466c(p10);
            }
        } else if (z5 && (oVar3 instanceof C4465b)) {
            C4465b c4465b = (C4465b) oVar2;
            C4465b c4465b2 = (C4465b) oVar3;
            AbstractC0073q abstractC0073q = (AbstractC0073q) d1.F.b(c4465b.f53320a, c4465b2.f53320a, f6);
            float g8 = q1.s.g(c4465b.f53321b, c4465b2.f53321b, f6);
            if (abstractC0073q != null) {
                if (abstractC0073q instanceof T) {
                    long O6 = Hf.c.O(g8, ((T) abstractC0073q).f279a);
                    if (O6 != 16) {
                        oVar4 = new C4466c(O6);
                    }
                } else {
                    if (!(abstractC0073q instanceof O)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    oVar4 = new C4465b((O) abstractC0073q, g8);
                }
            }
        } else {
            oVar4 = (o1.o) d1.F.b(oVar2, oVar3, f6);
        }
        o1.o oVar5 = oVar4;
        AbstractC3530i abstractC3530i = (AbstractC3530i) d1.F.b(e10.f41609f, e11.f41609f, f6);
        long c2 = d1.F.c(e10.f41605b, e11.f41605b, f6);
        h1.s sVar = e10.f41606c;
        if (sVar == null) {
            sVar = h1.s.f46066f;
        }
        h1.s sVar2 = e11.f41606c;
        if (sVar2 == null) {
            sVar2 = h1.s.f46066f;
        }
        h1.s sVar3 = new h1.s(androidx.room.I.U(q1.s.h(f6, sVar.f46071a, sVar2.f46071a), 1, 1000));
        h1.o oVar6 = (h1.o) d1.F.b(e10.f41607d, e11.f41607d, f6);
        h1.p pVar = (h1.p) d1.F.b(e10.f41608e, e11.f41608e, f6);
        String str = (String) d1.F.b(e10.f41610g, e11.f41610g, f6);
        long c4 = d1.F.c(e10.f41611h, e11.f41611h, f6);
        C4464a c4464a = e10.f41612i;
        float f10 = BitmapDescriptorFactory.HUE_RED;
        float f11 = c4464a != null ? c4464a.f53319a : 0.0f;
        C4464a c4464a2 = e11.f41612i;
        if (c4464a2 != null) {
            f10 = c4464a2.f53319a;
        }
        float g9 = q1.s.g(f11, f10, f6);
        o1.p pVar2 = e10.f41613j;
        o1.p pVar3 = o1.p.f53345c;
        if (pVar2 == null) {
            pVar2 = pVar3;
        }
        o1.p pVar4 = e11.f41613j;
        if (pVar4 != null) {
            pVar3 = pVar4;
        }
        o1.p pVar5 = new o1.p(q1.s.g(pVar2.f53346a, pVar3.f53346a, f6), q1.s.g(pVar2.f53347b, pVar3.f53347b, f6));
        k1.b bVar = (k1.b) d1.F.b(e10.f41614k, e11.f41614k, f6);
        long p11 = A0.M.p(e10.f41615l, e11.f41615l, f6);
        C4475l c4475l = (C4475l) d1.F.b(e10.m, e11.m, f6);
        P p12 = e10.n;
        if (p12 == null) {
            p12 = new P();
        }
        P p13 = e11.n;
        if (p13 == null) {
            p13 = new P();
        }
        long p14 = A0.M.p(p12.f265a, p13.f265a, f6);
        long j10 = p12.f266b;
        long j11 = p13.f266b;
        P p15 = new P(p14, (Float.floatToRawIntBits(q1.s.g(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j11 >> 32)), f6)) << 32) | (Float.floatToRawIntBits(q1.s.g(Float.intBitsToFloat((int) (j10 & 4294967295L)), Float.intBitsToFloat((int) (j11 & 4294967295L)), f6)) & 4294967295L), q1.s.g(p12.f267c, p13.f267c, f6));
        d1.v vVar2 = e10.f41616o;
        d1.v vVar3 = e11.f41616o;
        if (vVar2 == null && vVar3 == null) {
            vVar = null;
        } else {
            if (vVar2 == null) {
                vVar2 = d1.v.f41722a;
            }
            vVar = vVar2;
        }
        d1.E e12 = new d1.E(oVar5, c2, sVar3, oVar6, pVar, abstractC3530i, str, c4, new C4464a(g9), pVar5, bVar, p11, c4475l, p15, vVar, (C0.e) d1.F.b(e10.f41617p, e11.f41617p, f6));
        d1.s sVar4 = m.f41650b;
        d1.s sVar5 = m6.f41650b;
        int i10 = d1.t.f41719b;
        int i11 = ((C4474k) d1.F.b(new C4474k(sVar4.f41709a), new C4474k(sVar5.f41709a), f6)).f53338a;
        int i12 = ((o1.m) d1.F.b(new o1.m(sVar4.f41710b), new o1.m(sVar5.f41710b), f6)).f53343a;
        long c10 = d1.F.c(sVar4.f41711c, sVar5.f41711c, f6);
        o1.q qVar = sVar4.f41712d;
        if (qVar == null) {
            qVar = o1.q.f53348c;
        }
        o1.q qVar2 = sVar5.f41712d;
        if (qVar2 == null) {
            qVar2 = o1.q.f53348c;
        }
        o1.q qVar3 = new o1.q(d1.F.c(qVar.f53349a, qVar2.f53349a, f6), d1.F.c(qVar.f53350b, qVar2.f53350b, f6));
        d1.u uVar2 = sVar4.f41713e;
        d1.u uVar3 = sVar5.f41713e;
        if (uVar2 == null && uVar3 == null) {
            uVar = null;
        } else {
            d1.u uVar4 = d1.u.f41720b;
            d1.u uVar5 = uVar2 == null ? uVar4 : uVar2;
            boolean z6 = uVar5.f41721a;
            if (uVar3 == null) {
                uVar3 = uVar4;
            }
            boolean z10 = uVar3.f41721a;
            if (z6 != z10) {
                ((C2839j) d1.F.b(new C2839j(), new C2839j(), f6)).getClass();
                uVar5 = new d1.u(((Boolean) d1.F.b(Boolean.valueOf(z6), Boolean.valueOf(z10), f6)).booleanValue());
            }
            uVar = uVar5;
        }
        d1.M m8 = new d1.M(e12, new d1.s(i11, i12, c10, qVar3, uVar, (C4472i) d1.F.b(sVar4.f41714f, sVar5.f41714f, f6), ((C4468e) d1.F.b(new C4468e(sVar4.f41715g), new C4468e(sVar5.f41715g), f6)).f53326a, ((C4467d) d1.F.b(new C4467d(sVar4.f41716h), new C4467d(sVar5.f41716h), f6)).f53323a, (o1.s) d1.F.b(sVar4.f41717i, sVar5.f41717i, f6)));
        if (this.f44279h) {
            m8 = d1.M.a(m8, ((C0076u) this.f44280i.getValue()).f328a, 0L, null, null, 0L, 0, 0L, null, null, 16777214);
        }
        K.b(((C0076u) this.f44277f.getValue()).f328a, m8, this.f44278g, interfaceC3500o, 0);
        return Unit.INSTANCE;
    }
}
