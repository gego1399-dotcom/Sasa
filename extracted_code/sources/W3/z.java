package W3;

import A.InterfaceC0049s;
import B.C0143j0;
import V3.C0983m;
import h0.H0;
import h0.InterfaceC3475b0;
import h0.InterfaceC3500o;
import h0.O0;
import java.util.List;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import q0.C4621d;
import q0.InterfaceC4620c;

/* loaded from: classes3.dex */
public final class z extends Lambda implements Kj.o {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0143j0 f17537c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0983m f17538d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4620c f17539e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3475b0 f17540f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ O0 f17541g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(C0143j0 c0143j0, C0983m c0983m, C4621d c4621d, InterfaceC3475b0 interfaceC3475b0, O0 o02) {
        super(4);
        this.f17537c = c0143j0;
        this.f17538d = c0983m;
        this.f17539e = c4621d;
        this.f17540f = interfaceC3475b0;
        this.f17541g = o02;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v9 */
    @Override // Kj.o
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        C0983m c0983m;
        InterfaceC0049s interfaceC0049s = (InterfaceC0049s) obj;
        C0983m c0983m2 = (C0983m) obj2;
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj3;
        ((Number) obj4).intValue();
        boolean areEqual = Intrinsics.areEqual(((H0) this.f17537c.f1203c).getValue(), this.f17538d);
        if (!((Boolean) this.f17540f.getValue()).booleanValue() && !areEqual) {
            List list = (List) this.f17541g.getValue();
            ListIterator listIterator = list.listIterator(list.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    c0983m = 0;
                    break;
                }
                c0983m = listIterator.previous();
                if (Intrinsics.areEqual(c0983m2, (C0983m) c0983m)) {
                    break;
                }
            }
            c0983m2 = c0983m;
        }
        if (c0983m2 != null) {
            Mj.a.d(c0983m2, this.f17539e, p0.h.d(-1263531443, new Ck.b(7, c0983m2, interfaceC0049s), interfaceC3500o), interfaceC3500o, 384);
        }
        return Unit.INSTANCE;
    }
}
