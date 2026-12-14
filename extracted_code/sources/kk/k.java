package kk;

import Pk.l;
import Rj.x;
import Uj.o0;
import Xj.m;
import gk.C3411f;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.w;
import mk.C4327a;

/* loaded from: classes4.dex */
public final class k extends C4054c {

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ x[] f50746g;

    /* renamed from: f, reason: collision with root package name */
    public final Pk.i f50747f;

    static {
        kotlin.jvm.internal.x xVar = w.f50902a;
        f50746g = new x[]{xVar.h(new p(xVar.b(k.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;"))};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(C3411f annotation, Km.f c2) {
        super(c2, annotation, m.f18469t);
        Intrinsics.d(annotation, "annotation");
        Intrinsics.d(c2, "c");
        this.f50747f = ((l) ((C4327a) c2.f9360b).f52081a).b(new o0(21, this));
    }

    @Override // kk.C4054c, bk.InterfaceC1530b
    public final Map a() {
        return (Map) io.sentry.config.a.M(this.f50747f, f50746g[0]);
    }
}
