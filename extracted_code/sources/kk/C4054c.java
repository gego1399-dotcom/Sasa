package kk;

import Pk.l;
import Qk.AbstractC0744z;
import Qk.F;
import Rj.x;
import ak.InterfaceC1170N;
import bk.InterfaceC1530b;
import gk.C3411f;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.w;
import mk.C4327a;
import qk.InterfaceC4668a;
import zk.C5432c;

/* renamed from: kk.c, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public class C4054c implements InterfaceC1530b, lk.g {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ x[] f50726e;

    /* renamed from: a, reason: collision with root package name */
    public final C5432c f50727a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1170N f50728b;

    /* renamed from: c, reason: collision with root package name */
    public final Pk.i f50729c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC4668a f50730d;

    static {
        kotlin.jvm.internal.x xVar = w.f50902a;
        f50726e = new x[]{xVar.h(new p(xVar.b(C4054c.class), "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;"))};
    }

    public C4054c(Km.f c2, C3411f c3411f, C5432c fqName) {
        Intrinsics.d(c2, "c");
        C4327a c4327a = (C4327a) c2.f9360b;
        Intrinsics.d(fqName, "fqName");
        this.f50727a = fqName;
        this.f50728b = c3411f != null ? c4327a.f52090j.c(c3411f) : InterfaceC1170N.f20014i0;
        this.f50729c = ((l) c4327a.f52081a).b(new C4053b(0, c2, this));
        this.f50730d = c3411f != null ? (InterfaceC4668a) CollectionsKt.K(c3411f.b()) : null;
    }

    @Override // bk.InterfaceC1530b
    public Map a() {
        return t.f50853a;
    }

    @Override // bk.InterfaceC1530b
    public final InterfaceC1170N b() {
        return this.f50728b;
    }

    @Override // bk.InterfaceC1530b
    public final C5432c c() {
        return this.f50727a;
    }

    @Override // bk.InterfaceC1530b
    public final AbstractC0744z getType() {
        return (F) io.sentry.config.a.M(this.f50729c, f50726e[0]);
    }
}
