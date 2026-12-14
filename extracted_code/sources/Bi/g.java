package Bi;

import Aj.k;
import Fi.x;
import Fi.y;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final y f2061a;

    /* renamed from: b, reason: collision with root package name */
    public final Oi.d f2062b;

    /* renamed from: c, reason: collision with root package name */
    public final si.e f2063c;

    /* renamed from: d, reason: collision with root package name */
    public final x f2064d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f2065e;

    /* renamed from: f, reason: collision with root package name */
    public final k f2066f;

    /* renamed from: g, reason: collision with root package name */
    public final Oi.d f2067g;

    public g(y yVar, Oi.d requestTime, si.e eVar, x version, Object body, k callContext) {
        Intrinsics.d(requestTime, "requestTime");
        Intrinsics.d(version, "version");
        Intrinsics.d(body, "body");
        Intrinsics.d(callContext, "callContext");
        this.f2061a = yVar;
        this.f2062b = requestTime;
        this.f2063c = eVar;
        this.f2064d = version;
        this.f2065e = body;
        this.f2066f = callContext;
        this.f2067g = Oi.a.a(null);
    }

    public final String toString() {
        return "HttpResponseData=(statusCode=" + this.f2061a + ')';
    }
}
