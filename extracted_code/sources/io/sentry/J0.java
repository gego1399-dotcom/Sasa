package io.sentry;

import io.sentry.Scope;
import io.sentry.Session;
import java.util.Date;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public final /* synthetic */ class J0 implements Scope.IWithSession, A1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f47841a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f47842b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f47843c;

    public /* synthetic */ J0(Object obj, Object obj2, Object obj3) {
        this.f47841a = obj;
        this.f47842b = obj2;
        this.f47843c = obj3;
    }

    @Override // io.sentry.Scope.IWithSession
    public void accept(Session session) {
        L0 l02 = (L0) this.f47841a;
        SentryEvent sentryEvent = (SentryEvent) this.f47842b;
        Hint hint = (Hint) this.f47843c;
        if (session == null) {
            l02.f47850b.getLogger().n(SentryLevel.INFO, "Session is null on scope.withSession", new Object[0]);
            return;
        }
        String str = null;
        Session.State state = sentryEvent.isCrashed() ? Session.State.Crashed : null;
        boolean z5 = Session.State.Crashed == state || sentryEvent.isErrored();
        String str2 = (sentryEvent.getRequest() == null || sentryEvent.getRequest().f49264f == null || !sentryEvent.getRequest().f49264f.containsKey("user-agent")) ? null : (String) sentryEvent.getRequest().f49264f.get("user-agent");
        Object obj = hint.get("sentry:typeCheckHint");
        if (obj instanceof io.sentry.hints.a) {
            str = ((io.sentry.hints.a) obj).c();
            state = Session.State.Abnormal;
        }
        if (!session.c(state, str2, z5, str) || session.f47985g == Session.State.Ok) {
            return;
        }
        session.b(new Date());
    }

    @Override // io.sentry.A1
    public void e(x1 x1Var) {
        v1 v1Var = (v1) this.f47841a;
        A1 a12 = (A1) this.f47842b;
        AtomicReference atomicReference = (AtomicReference) this.f47843c;
        if (a12 != null) {
            a12.e(x1Var);
        }
        F1 f12 = v1Var.f49653r.f48025i;
        if (f12 != null) {
            f12.a(v1Var);
        }
        CompositePerformanceCollector compositePerformanceCollector = v1Var.f49652q;
        if (compositePerformanceCollector != null) {
            atomicReference.set(compositePerformanceCollector.e(v1Var));
        }
    }
}
