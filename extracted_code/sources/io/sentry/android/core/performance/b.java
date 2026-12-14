package io.sentry.android.core.performance;

import android.os.Looper;
import android.os.SystemClock;
import io.sentry.B1;
import io.sentry.ISpan;
import io.sentry.Instrumenter;
import io.sentry.N0;
import io.sentry.android.core.AbstractC3820j;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f48588a;

    /* renamed from: b, reason: collision with root package name */
    public N0 f48589b = null;

    /* renamed from: c, reason: collision with root package name */
    public N0 f48590c = null;

    /* renamed from: d, reason: collision with root package name */
    public ISpan f48591d = null;

    /* renamed from: e, reason: collision with root package name */
    public ISpan f48592e = null;

    public b(String str) {
        this.f48588a = str;
    }

    public static ISpan d(ISpan iSpan, String str, N0 n02) {
        ISpan b7 = iSpan.b(str, n02, Instrumenter.SENTRY);
        b7.k("thread.id", Long.valueOf(io.sentry.android.core.internal.util.f.d(Looper.getMainLooper().getThread())));
        b7.k("thread.name", "main");
        Boolean bool = Boolean.TRUE;
        b7.k("ui.contributes_to_ttid", bool);
        b7.k("ui.contributes_to_ttfd", bool);
        return b7;
    }

    public final void a() {
        ISpan iSpan = this.f48591d;
        if (iSpan != null && !iSpan.c()) {
            this.f48591d.l(B1.CANCELLED);
        }
        this.f48591d = null;
        ISpan iSpan2 = this.f48592e;
        if (iSpan2 != null && !iSpan2.c()) {
            this.f48592e.l(B1.CANCELLED);
        }
        this.f48592e = null;
    }

    public final void b(ISpan iSpan) {
        if (this.f48589b == null || iSpan == null) {
            return;
        }
        ISpan d7 = d(iSpan, this.f48588a.concat(".onCreate"), this.f48589b);
        this.f48591d = d7;
        d7.finish();
    }

    public final void c(ISpan iSpan) {
        if (this.f48590c == null || iSpan == null) {
            return;
        }
        ISpan d7 = d(iSpan, this.f48588a.concat(".onStart"), this.f48590c);
        this.f48592e = d7;
        d7.finish();
    }

    public final void e() {
        ISpan iSpan = this.f48591d;
        if (iSpan == null || this.f48592e == null) {
            return;
        }
        N0 s6 = iSpan.s();
        N0 s10 = this.f48592e.s();
        if (s6 == null || s10 == null) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        N0 a2 = AbstractC3820j.a();
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        long millis = timeUnit.toMillis(a2.b(this.f48591d.u()));
        long millis2 = timeUnit.toMillis(a2.b(s6));
        long millis3 = timeUnit.toMillis(a2.b(this.f48592e.u()));
        long millis4 = timeUnit.toMillis(a2.b(s10));
        c cVar = new c();
        String description = this.f48591d.getDescription();
        long millis5 = timeUnit.toMillis(this.f48591d.u().d());
        TimeSpan timeSpan = cVar.f48593a;
        timeSpan.f48584a = description;
        timeSpan.f48585b = millis5;
        timeSpan.f48586c = uptimeMillis - millis;
        timeSpan.f48587d = uptimeMillis - millis2;
        String description2 = this.f48592e.getDescription();
        long millis6 = timeUnit.toMillis(this.f48592e.u().d());
        TimeSpan timeSpan2 = cVar.f48594b;
        timeSpan2.f48584a = description2;
        timeSpan2.f48585b = millis6;
        timeSpan2.f48586c = uptimeMillis - millis3;
        timeSpan2.f48587d = uptimeMillis - millis4;
        h.c().f48609h.add(cVar);
    }

    public final void f(N0 n02) {
        this.f48589b = n02;
    }

    public final void g(N0 n02) {
        this.f48590c = n02;
    }
}
