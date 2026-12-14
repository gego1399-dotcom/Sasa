package e0;

import A0.C0067k;
import A0.C0068l;
import A0.C0076u;
import Gl.C0409f;
import M0.C0585d;
import a1.AbstractC1110j;
import a1.C1101a;
import a1.C1111k;
import a1.InterfaceC1098A;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import f0.C3245m;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import q1.AbstractC4630b;
import z0.C5367e;

/* loaded from: classes3.dex */
public final class I extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f43237c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f43238d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f43239e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f43240f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f43241g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f43242h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f43243i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ I(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i10) {
        super(1);
        this.f43237c = i10;
        this.f43238d = obj;
        this.f43239e = obj2;
        this.f43240f = obj3;
        this.f43241g = obj4;
        this.f43242h = obj5;
        this.f43243i = obj6;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C0.d dVar;
        float f6;
        float f10;
        int i10 = this.f43237c;
        Object obj2 = this.f43243i;
        Object obj3 = this.f43242h;
        Object obj4 = this.f43241g;
        Object obj5 = this.f43240f;
        Object obj6 = this.f43239e;
        Object obj7 = this.f43238d;
        switch (i10) {
            case 0:
                C0.d dVar2 = (C0.d) obj;
                float floor = (float) Math.floor(dVar2.i0(M.f43305c));
                long j10 = ((C0076u) ((h0.O0) obj7).getValue()).f328a;
                long j11 = ((C0076u) ((h0.O0) obj6).getValue()).f328a;
                float i02 = dVar2.i0(M.f43306d);
                float f11 = floor / 2.0f;
                C0.h hVar = new C0.h(floor, BitmapDescriptorFactory.HUE_RED, 0, 0, 30);
                float d7 = C5367e.d(dVar2.d());
                boolean c2 = C0076u.c(j10, j11);
                C0.g gVar = C0.g.f2206a;
                if (c2) {
                    dVar = dVar2;
                    dVar.H(j10, (r22 & 2) != 0 ? 0L : 0L, q1.s.a(d7, d7), AbstractC4630b.a(i02), gVar);
                    f6 = floor;
                    f10 = 0.0f;
                } else {
                    float f12 = d7 - (2 * floor);
                    dVar = dVar2;
                    f6 = floor;
                    f10 = 0.0f;
                    dVar.H(j10, (r22 & 2) != 0 ? 0L : q1.j.c(floor, floor), q1.s.a(f12, f12), AbstractC4630b.a(Math.max(BitmapDescriptorFactory.HUE_RED, i02 - floor)), gVar);
                    float f13 = d7 - f6;
                    dVar.H(j11, (r22 & 2) != 0 ? 0L : q1.j.c(f11, f11), q1.s.a(f13, f13), AbstractC4630b.a(i02 - f11), hVar);
                }
                long j12 = ((C0076u) ((h0.O0) obj5).getValue()).f328a;
                float floatValue = ((Number) ((h0.O0) obj4).getValue()).floatValue();
                float floatValue2 = ((Number) ((h0.O0) obj3).getValue()).floatValue();
                E e10 = (E) obj2;
                C0.h hVar2 = new C0.h(f6, BitmapDescriptorFactory.HUE_RED, 2, 0, 26);
                float d8 = C5367e.d(dVar.d());
                float g8 = q1.s.g(0.4f, 0.5f, floatValue2);
                float g9 = q1.s.g(0.7f, 0.5f, floatValue2);
                float g10 = q1.s.g(0.5f, 0.5f, floatValue2);
                float g11 = q1.s.g(0.3f, 0.5f, floatValue2);
                C0067k c0067k = e10.f43182a;
                C0067k c0067k2 = e10.f43184c;
                c0067k.e();
                C0067k c0067k3 = e10.f43182a;
                c0067k3.f309a.moveTo(0.2f * d8, g10 * d8);
                c0067k3.c(g8 * d8, g9 * d8);
                c0067k3.c(0.8f * d8, d8 * g11);
                C0068l c0068l = e10.f43183b;
                c0068l.f313a.setPath(c0067k3 != null ? c0067k3.f309a : null, false);
                c0067k2.e();
                c0068l.a(f10, c0068l.f313a.getLength() * floatValue, c0067k2);
                dVar.n(c0067k2, j12, hVar2);
                break;
            default:
                t1 t1Var = (t1) obj7;
                String str = (String) obj5;
                String str2 = (String) obj4;
                dl.G g12 = (dl.G) obj2;
                Jk.j jVar = new Jk.j(2, (Function0) obj3);
                Rj.x[] xVarArr = a1.x.f19737a;
                C1111k c1111k = (C1111k) ((InterfaceC1098A) obj);
                c1111k.s(AbstractC1110j.u, new C1101a((String) obj6, jVar));
                C3245m c3245m = t1Var.f43756b;
                u1 u1Var = (u1) ((h0.H0) c3245m.f44364g).getValue();
                u1 u1Var2 = u1.f43766c;
                if (u1Var == u1Var2) {
                    c1111k.s(AbstractC1110j.f19648s, new C1101a(str, new C0409f(t1Var, g12, t1Var, 6)));
                } else if (c3245m.d().f44399a.containsKey(u1Var2)) {
                    c1111k.s(AbstractC1110j.f19649t, new C1101a(str2, new C0585d(28, t1Var, g12)));
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
