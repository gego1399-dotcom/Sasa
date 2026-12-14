package Y;

import P.A;
import P.Z;
import P.y0;
import a1.InterfaceC1098A;
import d1.C2836g;
import d1.D;
import d1.L;
import h0.H0;
import h0.InterfaceC3475b0;
import i1.C3640C;
import i1.C3645a;
import i1.C3652h;
import i1.C3653i;
import i1.w;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final /* synthetic */ class d implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18519a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f18520b;

    public /* synthetic */ d(e eVar, int i10) {
        this.f18519a = i10;
        this.f18520b = eVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i10 = this.f18519a;
        boolean z5 = false;
        e eVar = this.f18520b;
        switch (i10) {
            case 0:
                InterfaceC3475b0 interfaceC3475b0 = eVar.f18523s.f11767t;
                Boolean bool = Boolean.TRUE;
                ((H0) interfaceC3475b0).setValue(bool);
                ((H0) eVar.f18523s.f11766s).setValue(bool);
                e.N0(eVar.f18523s, ((C2836g) obj).f41673b, eVar.f18524t);
                return bool;
            case 1:
                List list = (List) obj;
                if (eVar.f18523s.d() != null) {
                    y0 d7 = eVar.f18523s.d();
                    Intrinsics.checkNotNull(d7);
                    list.add(d7.f11994a);
                    z5 = true;
                }
                return Boolean.valueOf(z5);
            case 2:
                e.N0(eVar.f18523s, ((C2836g) obj).f41673b, eVar.f18524t);
                return Boolean.TRUE;
            default:
                C2836g c2836g = (C2836g) obj;
                if (eVar.f18524t) {
                    C3640C c3640c = eVar.f18523s.f11754e;
                    if (c3640c != null) {
                        List listOf = CollectionsKt.listOf(new C3653i(), new C3645a(c2836g, 1));
                        Z z6 = eVar.f18523s;
                        C3652h c3652h = z6.f11753d;
                        A a2 = z6.f11768v;
                        w a10 = c3652h.a(listOf);
                        c3640c.a(null, a10);
                        a2.invoke(a10);
                    } else {
                        w wVar = eVar.f18522r;
                        String str = wVar.f46637a.f41673b;
                        long j10 = wVar.f46638b;
                        int i11 = L.f41646c;
                        String obj2 = StringsKt.P1(str, (int) (j10 >> 32), (int) (j10 & 4294967295L), c2836g).toString();
                        int length = c2836g.f41673b.length() + ((int) (eVar.f18522r.f46638b >> 32));
                        eVar.f18523s.f11768v.invoke(new w(4, D.b(length, length), obj2));
                    }
                    z5 = true;
                }
                return Boolean.valueOf(z5);
        }
    }

    public /* synthetic */ d(e eVar, InterfaceC1098A interfaceC1098A) {
        this.f18519a = 3;
        this.f18520b = eVar;
    }
}
