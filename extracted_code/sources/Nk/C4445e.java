package nk;

import Fi.N;
import ak.AbstractC1204w;
import ak.InterfaceC1186e;
import gk.AbstractC3410e;
import gk.AbstractC3412g;
import gk.C3411f;
import java.util.ArrayList;
import java.util.Iterator;
import jk.AbstractC3960B;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import mk.C4327a;
import qk.InterfaceC4668a;
import zk.C5431b;
import zk.C5432c;
import zk.C5435f;

/* renamed from: nk.e, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4445e extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f53225c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C4446f f53226d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4445e(C4446f c4446f, int i10) {
        super(0);
        this.f53225c = i10;
        this.f53226d = c4446f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f53225c) {
            case 0:
                C4446f c4446f = this.f53226d;
                ArrayList b7 = c4446f.f53229b.b();
                ArrayList arrayList = new ArrayList();
                Iterator it = b7.iterator();
                while (it.hasNext()) {
                    InterfaceC4668a interfaceC4668a = (InterfaceC4668a) it.next();
                    C5435f c5435f = ((AbstractC3412g) interfaceC4668a).f45500a;
                    if (c5435f == null) {
                        c5435f = AbstractC3960B.f50158b;
                    }
                    Ek.g d7 = c4446f.d(interfaceC4668a);
                    Pair pair = d7 != null ? new Pair(c5435f, d7) : null;
                    if (pair != null) {
                        arrayList.add(pair);
                    }
                }
                return kotlin.collections.y.x(arrayList);
            case 1:
                return AbstractC3410e.a(A2.k.A(A2.k.r(this.f53226d.f53229b.f45499a))).b();
            default:
                C4446f c4446f2 = this.f53226d;
                C5432c c2 = c4446f2.c();
                C3411f c3411f = c4446f2.f53229b;
                Km.f fVar = c4446f2.f53228a;
                if (c2 == null) {
                    return Sk.i.c(Sk.h.NOT_FOUND_FQNAME_FOR_JAVA_ANNOTATION, c3411f.toString());
                }
                C4327a c4327a = (C4327a) fVar.f9360b;
                C4327a c4327a2 = (C4327a) fVar.f9360b;
                InterfaceC1186e b8 = Zj.e.b(c2, c4327a.f52093o.i());
                if (b8 == null) {
                    gk.r rVar = new gk.r(A2.k.A(A2.k.r(c3411f.f45499a)));
                    io.flutter.plugin.platform.y yVar = c4327a2.f52091k;
                    yVar.getClass();
                    N n = (N) yVar.f47495b;
                    if (n == null) {
                        Intrinsics.k("resolver");
                        throw null;
                    }
                    b8 = n.E(rVar);
                    if (b8 == null) {
                        b8 = AbstractC1204w.f(c4327a2.f52093o, C5431b.j(c2), c4327a2.f52084d.c().f10383l);
                    }
                }
                return b8.m();
        }
    }
}
