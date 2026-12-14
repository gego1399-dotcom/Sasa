package io.flutter.plugin.common;

import Sh.f;
import Sh.o;
import Sh.u;
import io.sentry.hints.j;

/* loaded from: classes.dex */
public final class MethodChannel {

    /* renamed from: a, reason: collision with root package name */
    public final f f47339a;

    /* renamed from: b, reason: collision with root package name */
    public final String f47340b;

    /* renamed from: c, reason: collision with root package name */
    public final o f47341c;

    /* renamed from: d, reason: collision with root package name */
    public final j f47342d;

    public interface Result {
        void error(String str, String str2, Object obj);

        void notImplemented();

        void success(Object obj);
    }

    public MethodChannel(f fVar, String str) {
        this(fVar, str, u.f15103b, null);
    }

    public final void a(String str, Object obj, Result result) {
        this.f47339a.f(this.f47340b, this.f47341c.d(new MethodCall(obj, str)), result == null ? null : new c(this, result));
    }

    public final void b(d dVar) {
        String str = this.f47340b;
        f fVar = this.f47339a;
        j jVar = this.f47342d;
        if (jVar != null) {
            fVar.c(str, dVar != null ? new b(this, dVar) : null, jVar);
        } else {
            fVar.a(str, dVar != null ? new b(this, dVar) : null);
        }
    }

    public MethodChannel(f fVar, String str, o oVar, j jVar) {
        this.f47339a = fVar;
        this.f47340b = str;
        this.f47341c = oVar;
        this.f47342d = jVar;
    }
}
