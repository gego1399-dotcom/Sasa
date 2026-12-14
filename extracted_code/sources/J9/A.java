package J9;

import V3.I;
import V3.L;
import V3.Z;
import com.checkout.components.rememberme.di.DiComponent;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p0.C4557b;

/* loaded from: classes3.dex */
public final /* synthetic */ class A implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8278a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ L f8279b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ DiComponent f8280c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q1.t f8281d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C4557b f8282e;

    public /* synthetic */ A(L l10, DiComponent diComponent, q1.t tVar, C4557b c4557b, int i10) {
        this.f8278a = i10;
        this.f8279b = l10;
        this.f8280c = diComponent;
        this.f8281d = tVar;
        this.f8282e = c4557b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        I NavHost = (I) obj;
        switch (this.f8278a) {
            case 0:
                Intrinsics.d(NavHost, "$this$NavHost");
                C4557b c4557b = this.f8282e;
                L l10 = this.f8279b;
                C4557b c4557b2 = new C4557b(true, 1241298288, new B(c4557b, l10));
                List emptyList = CollectionsKt.emptyList();
                Z z5 = NavHost.f16594g;
                z5.getClass();
                W3.j jVar = new W3.j((W3.i) z5.b(com.bumptech.glide.d.A(W3.i.class)), kotlin.jvm.internal.w.f50902a.b(com.checkout.components.rememberme.model.i.class), c4557b2);
                Iterator it = emptyList.iterator();
                while (it.hasNext()) {
                    jVar.b((V3.A) it.next());
                }
                NavHost.f16597j.add(jVar.a());
                jc.g.C(NavHost, l10, this.f8280c, this.f8281d);
                break;
            default:
                Intrinsics.d(NavHost, "$this$NavHost");
                q1.t tVar = this.f8281d;
                C4557b c4557b3 = this.f8282e;
                L l11 = this.f8279b;
                C4557b c4557b4 = new C4557b(true, -1875776336, new g(tVar, c4557b3, l11, 2));
                List emptyList2 = CollectionsKt.emptyList();
                Z z6 = NavHost.f16594g;
                z6.getClass();
                W3.j jVar2 = new W3.j((W3.i) z6.b(com.bumptech.glide.d.A(W3.i.class)), kotlin.jvm.internal.w.f50902a.b(com.checkout.components.rememberme.model.i.class), c4557b4);
                Iterator it2 = emptyList2.iterator();
                while (it2.hasNext()) {
                    jVar2.b((V3.A) it2.next());
                }
                NavHost.f16597j.add(jVar2.a());
                jc.g.C(NavHost, l11, this.f8280c, tVar);
                break;
        }
        return Unit.INSTANCE;
    }
}
