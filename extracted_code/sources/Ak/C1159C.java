package ak;

import B.V0;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import zk.C5431b;
import zk.C5432c;
import zk.C5435f;

/* renamed from: ak.C, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1159C extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f20003c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ V0 f20004d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1159C(V0 v02, int i10) {
        super(1);
        this.f20003c = i10;
        this.f20004d = v02;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC1187f interfaceC1187f;
        switch (this.f20003c) {
            case 0:
                C1157A c1157a = (C1157A) obj;
                Intrinsics.d(c1157a, "<name for destructuring parameter 0>");
                C5431b c5431b = c1157a.f19998a;
                List list = c1157a.f19999b;
                if (c5431b.f59204c) {
                    throw new UnsupportedOperationException("Unresolved local class: " + c5431b);
                }
                C5431b f6 = c5431b.f();
                V0 v02 = this.f20004d;
                if (f6 != null) {
                    interfaceC1187f = v02.t(f6, CollectionsKt.E(list, 1));
                } else {
                    Pk.e eVar = (Pk.e) v02.f1078c;
                    C5432c g8 = c5431b.g();
                    Intrinsics.c(g8, "classId.packageFqName");
                    interfaceC1187f = (InterfaceC1187f) eVar.invoke(g8);
                }
                InterfaceC1187f interfaceC1187f2 = interfaceC1187f;
                boolean z5 = !c5431b.f59203b.e().d();
                Pk.l lVar = (Pk.l) v02.f1080e;
                C5435f i10 = c5431b.i();
                Intrinsics.c(i10, "classId.shortClassName");
                Integer num = (Integer) CollectionsKt.L(list);
                return new C1158B(lVar, interfaceC1187f2, i10, z5, num != null ? num.intValue() : 0);
            default:
                C5432c fqName = (C5432c) obj;
                Intrinsics.d(fqName, "fqName");
                return new Zj.k((InterfaceC1206y) this.f20004d.f1077b, fqName, 1);
        }
    }
}
