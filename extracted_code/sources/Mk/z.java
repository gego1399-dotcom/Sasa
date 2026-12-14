package Mk;

import ak.AbstractC1204w;
import ak.InterfaceC1188g;
import ak.InterfaceC1206y;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import r3.AbstractC4694c;
import uk.Q;
import wk.InterfaceC5126e;
import zk.C5431b;

/* loaded from: classes4.dex */
public final class z extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f10436c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C f10437d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z(C c2, int i10) {
        super(1);
        this.f10436c = i10;
        this.f10437d = c2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f10436c) {
            case 0:
                int intValue = ((Number) obj).intValue();
                B9.g gVar = this.f10437d.f10353a;
                InterfaceC5126e interfaceC5126e = (InterfaceC5126e) gVar.f1729c;
                i iVar = (i) gVar.f1728b;
                C5431b w6 = jc.g.w(interfaceC5126e, intValue);
                return w6.f59204c ? iVar.b(w6) : AbstractC1204w.e(iVar.f10373b, w6);
            case 1:
                int intValue2 = ((Number) obj).intValue();
                B9.g gVar2 = this.f10437d.f10353a;
                C5431b w10 = jc.g.w((InterfaceC5126e) gVar2.f1729c, intValue2);
                if (!w10.f59204c) {
                    InterfaceC1206y interfaceC1206y = ((i) gVar2.f1728b).f10373b;
                    Intrinsics.d(interfaceC1206y, "<this>");
                    InterfaceC1188g e10 = AbstractC1204w.e(interfaceC1206y, w10);
                    if (e10 instanceof Ok.t) {
                        return (Ok.t) e10;
                    }
                }
                return null;
            default:
                Q it = (Q) obj;
                Intrinsics.d(it, "it");
                return AbstractC4694c.j(it, (I3.k) this.f10437d.f10353a.f1731e);
        }
    }
}
