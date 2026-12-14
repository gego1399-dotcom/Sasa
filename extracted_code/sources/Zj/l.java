package Zj;

import A.P;
import Ek.w;
import bk.AbstractC1533e;
import bk.C1535g;
import bk.C1537i;
import bk.C1538j;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.y;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import zk.C5431b;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class l extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f19368c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f19369d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(o oVar, int i10) {
        super(0);
        this.f19368c = i10;
        this.f19369d = oVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i10 = this.f19368c;
        o oVar = this.f19369d;
        switch (i10) {
            case 0:
                return oVar.f19375a.f42745d.e();
            default:
                Xj.h hVar = oVar.f19375a.f42745d;
                C5435f c5435f = AbstractC1533e.f23173a;
                Intrinsics.d(hVar, "<this>");
                List h6 = kotlin.collections.o.h(new C1538j(hVar, Xj.m.m, y.q(new Pair(AbstractC1533e.f23173a, new w("This member is not fully supported by Kotlin compiler, so it may be absent or have different signature in next major version")), new Pair(AbstractC1533e.f23174b, new Ek.a((Object) new C1538j(hVar, Xj.m.f18464o, y.q(new Pair(AbstractC1533e.f23176d, new w("")), new Pair(AbstractC1533e.f23177e, new Ek.b(CollectionsKt.emptyList(), new P(28, hVar))))))), new Pair(AbstractC1533e.f23175c, new Ek.i(C5431b.j(Xj.m.n), C5435f.e("WARNING"))))));
                return h6.isEmpty() ? C1535g.f23178a : new C1537i(0, h6);
        }
    }
}
