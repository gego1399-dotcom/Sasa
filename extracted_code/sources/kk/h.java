package kk;

import Pk.l;
import Rj.x;
import Xj.m;
import gk.C3411f;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.w;
import mk.C4327a;

/* loaded from: classes4.dex */
public final class h extends C4054c {

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ x[] f50739g;

    /* renamed from: f, reason: collision with root package name */
    public final Pk.i f50740f;

    static {
        kotlin.jvm.internal.x xVar = w.f50902a;
        f50739g = new x[]{xVar.h(new p(xVar.b(h.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;"))};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(C3411f c3411f, Km.f c2) {
        super(c2, c3411f, m.m);
        Intrinsics.d(c2, "c");
        this.f50740f = ((l) ((C4327a) c2.f9360b).f52081a).b(g.f50738c);
    }

    @Override // kk.C4054c, bk.InterfaceC1530b
    public final Map a() {
        return (Map) io.sentry.config.a.M(this.f50740f, f50739g[0]);
    }
}
