package e0;

import B.AbstractC0130d;
import B.AbstractC0173z;
import B.C0145k0;
import c1.EnumC1547a;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.internal.Lambda;
import q1.AbstractC4632d;
import q1.C4631c;

/* loaded from: classes3.dex */
public final class K extends Lambda implements Kj.n {

    /* renamed from: d, reason: collision with root package name */
    public static final K f43260d;

    /* renamed from: e, reason: collision with root package name */
    public static final K f43261e;

    /* renamed from: f, reason: collision with root package name */
    public static final K f43262f;

    /* renamed from: g, reason: collision with root package name */
    public static final K f43263g;

    /* renamed from: h, reason: collision with root package name */
    public static final K f43264h;

    /* renamed from: i, reason: collision with root package name */
    public static final K f43265i;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f43266c;

    static {
        int i10 = 3;
        f43260d = new K(i10, 0);
        f43261e = new K(i10, 1);
        f43262f = new K(i10, 2);
        f43263g = new K(i10, 3);
        f43264h = new K(i10, 4);
        f43265i = new K(i10, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ K(int i10, int i11) {
        super(i10);
        this.f43266c = i11;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f43266c) {
            case 0:
                B.C0 c0 = (B.C0) obj;
                ((Number) obj3).intValue();
                C3507s c3507s = (C3507s) ((InterfaceC3500o) obj2);
                c3507s.W(-1324481169);
                Object b7 = c0.b();
                EnumC1547a enumC1547a = EnumC1547a.f23253b;
                Object c0145k0 = b7 == enumC1547a ? new C0145k0(0) : c0.a() == enumC1547a ? new C0145k0(100) : AbstractC0130d.j(100, 0, null, 6);
                c3507s.p(false);
                return c0145k0;
            case 1:
                B.C0 c02 = (B.C0) obj;
                ((Number) obj3).intValue();
                C3507s c3507s2 = (C3507s) ((InterfaceC3500o) obj2);
                c3507s2.W(1373301606);
                Object b8 = c02.b();
                EnumC1547a enumC1547a2 = EnumC1547a.f23253b;
                Object j10 = b8 == enumC1547a2 ? AbstractC0130d.j(100, 0, null, 6) : c02.a() == enumC1547a2 ? new C0145k0(100) : AbstractC0130d.i(BitmapDescriptorFactory.HUE_RED, null, 7);
                c3507s2.p(false);
                return j10;
            case 2:
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj2;
                if ((((Number) obj3).intValue() & 17) == 16) {
                    C3507s c3507s3 = (C3507s) interfaceC3500o;
                    if (c3507s3.z()) {
                        c3507s3.Q();
                    }
                }
                return Unit.INSTANCE;
            case 3:
                ((Number) obj3).intValue();
                C3507s c3507s4 = (C3507s) ((InterfaceC3500o) obj2);
                c3507s4.W(-1355418157);
                B.P0 j11 = ((B.C0) obj).c(Boolean.FALSE, Boolean.TRUE) ? AbstractC0130d.j(30, 0, null, 6) : AbstractC0130d.j(75, 0, null, 6);
                c3507s4.p(false);
                return j11;
            case 4:
                ((Number) obj3).intValue();
                C3507s c3507s5 = (C3507s) ((InterfaceC3500o) obj2);
                c3507s5.W(1033023423);
                B.P0 j12 = ((B.C0) obj).c(Boolean.FALSE, Boolean.TRUE) ? AbstractC0130d.j(120, 0, AbstractC0173z.f1320b, 2) : AbstractC0130d.j(1, 74, null, 4);
                c3507s5.p(false);
                return j12;
            default:
                Q0.O o3 = (Q0.O) obj;
                long j13 = ((C4631c) obj3).f54243a;
                int F5 = o3.F(AbstractC3091a1.f43516a);
                int i10 = F5 * 2;
                Q0.b0 L10 = ((Q0.L) obj2).L(AbstractC4632d.i(0, i10, j13));
                return o3.Q(L10.f12597a, L10.f12598b - i10, kotlin.collections.t.f50853a, new Z0(L10, F5));
        }
    }
}
