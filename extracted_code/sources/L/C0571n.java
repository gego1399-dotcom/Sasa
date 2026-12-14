package L;

import h0.C3474b;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import h0.O0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p0.C4557b;

/* renamed from: L.n, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0571n implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9479a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9480b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f9481c;

    public /* synthetic */ C0571n(int i10, Object obj, Object obj2) {
        this.f9479a = i10;
        this.f9480b = obj;
        this.f9481c = obj2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f9479a) {
            case 0:
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
                int intValue = ((Number) obj2).intValue();
                C0573p c0573p = (C0573p) this.f9480b;
                C0572o c0572o = (C0572o) this.f9481c;
                Object obj3 = c0572o.f9482a;
                C3507s c3507s = (C3507s) interfaceC3500o;
                if (c3507s.N(intValue & 1, (intValue & 3) != 2)) {
                    K.j jVar = (K.j) c0573p.f9488b.invoke();
                    int i10 = c0572o.f9484c;
                    if ((i10 >= jVar.c() || !Intrinsics.areEqual(jVar.d(i10), obj3)) && (i10 = jVar.f8685d.a(obj3)) != -1) {
                        c0572o.f9484c = i10;
                    }
                    int i11 = i10;
                    if (i11 != -1) {
                        c3507s.W(-1664741271);
                        s.d(jVar, c0573p.f9487a, i11, obj3, c3507s, 0);
                        c3507s.p(false);
                    } else {
                        c3507s.W(-1664505826);
                        c3507s.p(false);
                    }
                    boolean h6 = c3507s.h(c0572o);
                    Object K5 = c3507s.K();
                    if (h6 || K5 == C3498n.f45850a) {
                        K5 = new B9.e(15, c0572o);
                        c3507s.g0(K5);
                    }
                    C3474b.d(obj3, (Function1) K5, c3507s);
                } else {
                    c3507s.Q();
                }
                break;
            case 1:
                InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj;
                int intValue2 = ((Number) obj2).intValue();
                C3507s c3507s2 = (C3507s) interfaceC3500o2;
                if (c3507s2.N(intValue2 & 1, (intValue2 & 3) != 2)) {
                    ((C4557b) this.f9480b).invoke((G) this.f9481c, c3507s2, 0);
                } else {
                    c3507s2.Q();
                }
                break;
            case 2:
                InterfaceC3500o interfaceC3500o3 = (InterfaceC3500o) obj;
                int intValue3 = ((Number) obj2).intValue();
                C3507s c3507s3 = (C3507s) interfaceC3500o3;
                if (c3507s3.N(intValue3 & 1, (intValue3 & 3) != 2)) {
                    boolean f6 = c3507s3.f((W.e) this.f9480b);
                    W.e eVar = (W.e) this.f9480b;
                    Object K9 = c3507s3.K();
                    if (f6 || K9 == C3498n.f45850a) {
                        K9 = androidx.compose.runtime.d.e(new D.I(0, eVar, W.e.class, "data", "data()Landroidx/compose/foundation/text/contextmenu/data/TextContextMenuData;", 0, 3));
                        c3507s3.g0(K9);
                    }
                    U.o.a((S.g) this.f9481c, (S.c) ((O0) K9).getValue(), c3507s3, 0);
                } else {
                    c3507s3.Q();
                }
                break;
            default:
                InterfaceC3500o interfaceC3500o4 = (InterfaceC3500o) obj;
                int intValue4 = ((Number) obj2).intValue();
                C3507s c3507s4 = (C3507s) interfaceC3500o4;
                if (c3507s4.N(intValue4 & 1, (intValue4 & 3) != 2)) {
                    com.bumptech.glide.d.F((String) this.f9480b, (String) this.f9481c, c3507s4, new Object[0]);
                } else {
                    c3507s4.Q();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
