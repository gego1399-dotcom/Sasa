package Bi;

import Fi.M;
import Fi.r;
import Fi.v;
import dl.InterfaceC3061p0;
import java.util.Map;
import java.util.Set;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;
import ui.K;

/* loaded from: classes4.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final M f2043a;

    /* renamed from: b, reason: collision with root package name */
    public final v f2044b;

    /* renamed from: c, reason: collision with root package name */
    public final r f2045c;

    /* renamed from: d, reason: collision with root package name */
    public final Ii.e f2046d;

    /* renamed from: e, reason: collision with root package name */
    public final InterfaceC3061p0 f2047e;

    /* renamed from: f, reason: collision with root package name */
    public final Mi.f f2048f;

    /* renamed from: g, reason: collision with root package name */
    public final Set f2049g;

    public d(M m, v method, r rVar, Ii.e eVar, InterfaceC3061p0 executionContext, Mi.f attributes) {
        Set keySet;
        Intrinsics.d(method, "method");
        Intrinsics.d(executionContext, "executionContext");
        Intrinsics.d(attributes, "attributes");
        this.f2043a = m;
        this.f2044b = method;
        this.f2045c = rVar;
        this.f2046d = eVar;
        this.f2047e = executionContext;
        this.f2048f = attributes;
        Map map = (Map) attributes.e(ri.h.f54634a);
        this.f2049g = (map == null || (keySet = map.keySet()) == null) ? u.f50854a : keySet;
    }

    public final Object a() {
        Map map = (Map) this.f2048f.e(ri.h.f54634a);
        if (map != null) {
            return map.get(K.f55870a);
        }
        return null;
    }

    public final String toString() {
        return "HttpRequestData(url=" + this.f2043a + ", method=" + this.f2044b + ')';
    }
}
