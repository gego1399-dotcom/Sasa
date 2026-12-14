package io.sentry;

import io.sentry.protocol.Contexts;
import io.sentry.protocol.SentryId;
import io.sentry.util.AutoClosableReentrantLock;
import io.sentry.util.thread.IThreadChecker;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public final class v1 implements ITransaction {

    /* renamed from: b, reason: collision with root package name */
    public final x1 f49639b;

    /* renamed from: d, reason: collision with root package name */
    public final D0 f49641d;

    /* renamed from: e, reason: collision with root package name */
    public String f49642e;

    /* renamed from: g, reason: collision with root package name */
    public volatile Future f49644g;

    /* renamed from: h, reason: collision with root package name */
    public volatile Future f49645h;

    /* renamed from: i, reason: collision with root package name */
    public volatile boolean f49646i;

    /* renamed from: j, reason: collision with root package name */
    public final AutoClosableReentrantLock f49647j;

    /* renamed from: k, reason: collision with root package name */
    public final AutoClosableReentrantLock f49648k;

    /* renamed from: l, reason: collision with root package name */
    public final AtomicBoolean f49649l;
    public final AtomicBoolean m;
    public io.sentry.protocol.y n;

    /* renamed from: o, reason: collision with root package name */
    public final Instrumenter f49650o;

    /* renamed from: p, reason: collision with root package name */
    public final Contexts f49651p;

    /* renamed from: q, reason: collision with root package name */
    public final CompositePerformanceCollector f49652q;

    /* renamed from: r, reason: collision with root package name */
    public final TransactionOptions f49653r;

    /* renamed from: a, reason: collision with root package name */
    public final SentryId f49638a = new SentryId();

    /* renamed from: c, reason: collision with root package name */
    public final CopyOnWriteArrayList f49640c = new CopyOnWriteArrayList();

    /* renamed from: f, reason: collision with root package name */
    public u1 f49643f = u1.f49584c;

    public v1(TransactionContext transactionContext, D0 d02, TransactionOptions transactionOptions, CompositePerformanceCollector compositePerformanceCollector) {
        this.f49646i = false;
        AutoClosableReentrantLock autoClosableReentrantLock = new AutoClosableReentrantLock();
        this.f49647j = autoClosableReentrantLock;
        this.f49648k = new AutoClosableReentrantLock();
        this.f49649l = new AtomicBoolean(false);
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.m = atomicBoolean;
        Contexts contexts = new Contexts();
        this.f49651p = contexts;
        io.sentry.util.a.p(transactionContext, "context is required");
        x1 x1Var = new x1(transactionContext, this, d02, transactionOptions);
        this.f49639b = x1Var;
        this.f49642e = transactionContext.f48018p;
        this.f49650o = transactionContext.f49715l;
        this.f49641d = d02;
        Boolean bool = Boolean.TRUE;
        compositePerformanceCollector = bool.equals(D()) ? compositePerformanceCollector : null;
        this.f49652q = compositePerformanceCollector;
        this.n = transactionContext.f48019q;
        this.f49653r = transactionOptions;
        E(x1Var);
        SentryId B10 = B();
        if (!B10.equals(SentryId.EMPTY_ID) && bool.equals(D())) {
            contexts.l(new C3896y0(B10), "profile");
        }
        if (compositePerformanceCollector != null) {
            compositePerformanceCollector.d(this);
        }
        if (transactionOptions.f48023g == null && transactionOptions.f48024h == null) {
            return;
        }
        boolean z5 = true;
        this.f49646i = true;
        Long l10 = transactionOptions.f48024h;
        if (l10 != null) {
            autoClosableReentrantLock.a();
            try {
                if (this.f49646i) {
                    v();
                    atomicBoolean.set(true);
                    try {
                        this.f49645h = d02.getOptions().getTimerExecutorService().schedule(new t1(this, 1), l10.longValue());
                    } catch (Throwable th2) {
                        this.f49641d.getOptions().getLogger().j(SentryLevel.WARNING, "Failed to schedule finish timer", th2);
                        B1 status = getStatus();
                        if (status == null) {
                            status = B1.DEADLINE_EXCEEDED;
                        }
                        if (this.f49653r.f48023g == null) {
                            z5 = false;
                        }
                        d(status, z5, null);
                        this.m.set(false);
                    }
                }
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                try {
                    autoClosableReentrantLock.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        }
        p();
    }

    public final Map A() {
        return this.f49639b.f49688j;
    }

    public final SentryId B() {
        x1 x1Var = this.f49639b;
        return !x1Var.f49681c.f49716o.equals(SentryId.EMPTY_ID) ? x1Var.f49681c.f49716o : this.f49641d.getOptions().getContinuousProfiler().d();
    }

    public final io.sentry.protocol.y C() {
        return this.n;
    }

    public final Boolean D() {
        TracesSamplingDecision tracesSamplingDecision = this.f49639b.f49681c.f49707d;
        if (tracesSamplingDecision == null) {
            return null;
        }
        return tracesSamplingDecision.f48012a;
    }

    public final void E(x1 x1Var) {
        IThreadChecker threadChecker = this.f49641d.getOptions().getThreadChecker();
        SentryId B10 = B();
        if (!B10.equals(SentryId.EMPTY_ID) && Boolean.TRUE.equals(x1Var.C())) {
            x1Var.k("profiler_id", B10.toString());
        }
        x1Var.k("thread.id", String.valueOf(threadChecker.c()));
        x1Var.k("thread.name", threadChecker.b());
    }

    public final void F(C3842b c3842b) {
        x1 x1Var = this.f49639b;
        D0 d02 = this.f49641d;
        AutoClosableReentrantLock autoClosableReentrantLock = this.f49648k;
        autoClosableReentrantLock.a();
        try {
            if (c3842b.f48994f) {
                AtomicReference atomicReference = new AtomicReference();
                if (d02.isEnabled()) {
                    try {
                        atomicReference.set(d02.f47761f.b(null).getReplayId());
                    } catch (Throwable th2) {
                        d02.getOptions().getLogger().j(SentryLevel.ERROR, "Error in the 'configureScope' callback.", th2);
                    }
                } else {
                    d02.getOptions().getLogger().n(SentryLevel.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
                }
                c3842b.e(x1Var.f49681c.f49704a, (SentryId) atomicReference.get(), d02.getOptions(), x1Var.f49681c.f49707d, this.f49642e, this.n);
                c3842b.f48994f = false;
            }
            autoClosableReentrantLock.close();
        } finally {
        }
    }

    @Override // io.sentry.ISpan
    public final SentryTraceHeader a() {
        return this.f49639b.a();
    }

    @Override // io.sentry.ISpan
    public final void addFeatureFlag(String str, Boolean bool) {
        this.f49639b.addFeatureFlag(str, bool);
    }

    @Override // io.sentry.ISpan
    public final ISpan b(String str, N0 n02, Instrumenter instrumenter) {
        return h("activity.load", str, n02, instrumenter, new A6.c(6));
    }

    @Override // io.sentry.ISpan
    public final boolean c() {
        return this.f49639b.f49684f;
    }

    @Override // io.sentry.ITransaction
    public final void d(B1 b12, boolean z5, Hint hint) {
        if (this.f49639b.f49684f) {
            return;
        }
        N0 a2 = this.f49641d.getOptions().getDateProvider().a();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(this.f49640c);
        ListIterator listIterator = copyOnWriteArrayList.listIterator(copyOnWriteArrayList.size());
        while (listIterator.hasPrevious()) {
            x1 x1Var = (x1) listIterator.previous();
            x1Var.f49687i = null;
            x1Var.t(b12, a2);
        }
        x(b12, a2, z5, hint);
    }

    @Override // io.sentry.ITransaction
    public final void e(String str, io.sentry.protocol.y yVar) {
        if (this.f49639b.f49684f) {
            this.f49641d.getOptions().getLogger().n(SentryLevel.DEBUG, "The transaction is already finished. Name %s cannot be set", str);
        } else {
            this.f49642e = str;
            this.n = yVar;
        }
    }

    @Override // io.sentry.ISpan
    public final void f(String str) {
        x1 x1Var = this.f49639b;
        if (x1Var.f49684f) {
            this.f49641d.getOptions().getLogger().n(SentryLevel.DEBUG, "The transaction is already finished. Description %s cannot be set", str);
        } else {
            x1Var.f49681c.f49709f = str;
        }
    }

    @Override // io.sentry.ISpan
    public final void finish() {
        t(getStatus(), null);
    }

    @Override // io.sentry.ITransaction
    public final SentryId g() {
        return this.f49638a;
    }

    @Override // io.sentry.ISpan
    public final String getDescription() {
        return this.f49639b.f49681c.f49709f;
    }

    @Override // io.sentry.ITransaction
    public final String getName() {
        return this.f49642e;
    }

    @Override // io.sentry.ISpan
    public final B1 getStatus() {
        return this.f49639b.f49681c.f49710g;
    }

    @Override // io.sentry.ISpan
    public final ISpan h(String str, String str2, N0 n02, Instrumenter instrumenter, A6.c cVar) {
        boolean z5 = this.f49639b.f49684f;
        C3874n0 c3874n0 = C3874n0.f49199a;
        if (z5 || !this.f49650o.equals(instrumenter)) {
            return c3874n0;
        }
        int size = this.f49640c.size();
        D0 d02 = this.f49641d;
        if (size < d02.getOptions().getMaxSpans()) {
            return this.f49639b.h(str, str2, n02, instrumenter, cVar);
        }
        d02.getOptions().getLogger().n(SentryLevel.WARNING, "Span operation: %s, description: %s dropped due to limit reached. Returning NoOpSpan.", str, str2);
        return c3874n0;
    }

    @Override // io.sentry.ISpan
    public final void i(String str, Number number) {
        this.f49639b.i(str, number);
    }

    @Override // io.sentry.ISpan
    public final boolean isNoOp() {
        return false;
    }

    @Override // io.sentry.ISpan
    public final TraceContext j() {
        C3842b c3842b;
        if (!this.f49641d.getOptions().isTraceSampling() || (c3842b = this.f49639b.f49681c.m) == null) {
            return null;
        }
        F(c3842b);
        return c3842b.f();
    }

    @Override // io.sentry.ISpan
    public final void k(String str, Object obj) {
        x1 x1Var = this.f49639b;
        if (x1Var.f49684f) {
            this.f49641d.getOptions().getLogger().n(SentryLevel.DEBUG, "The transaction is already finished. Data %s cannot be set", str);
        } else {
            x1Var.k(str, obj);
        }
    }

    @Override // io.sentry.ISpan
    public final void l(B1 b12) {
        t(b12, null);
    }

    @Override // io.sentry.ISpan
    public final BaggageHeader m() {
        C3842b c3842b;
        if (!this.f49641d.getOptions().isTraceSampling() || (c3842b = this.f49639b.f49681c.m) == null) {
            return null;
        }
        F(c3842b);
        return BaggageHeader.a(c3842b);
    }

    @Override // io.sentry.ISpan
    public final void n() {
        D0 d02 = this.f49641d;
        if (!d02.isEnabled()) {
            d02.getOptions().getLogger().n(SentryLevel.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
            return;
        }
        try {
            d02.f47761f.b(null).setTransaction(this);
        } catch (Throwable th2) {
            d02.getOptions().getLogger().j(SentryLevel.ERROR, "Error in the 'configureScope' callback.", th2);
        }
    }

    @Override // io.sentry.ITransaction
    public final ISpan o() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(this.f49640c);
        ListIterator listIterator = copyOnWriteArrayList.listIterator(copyOnWriteArrayList.size());
        while (listIterator.hasPrevious()) {
            x1 x1Var = (x1) listIterator.previous();
            if (!x1Var.f49684f) {
                return x1Var;
            }
        }
        return null;
    }

    @Override // io.sentry.ITransaction
    public final void p() {
        Long l10;
        AutoClosableReentrantLock autoClosableReentrantLock = this.f49647j;
        autoClosableReentrantLock.a();
        try {
            if (this.f49646i && (l10 = this.f49653r.f48023g) != null) {
                w();
                this.f49649l.set(true);
                try {
                    this.f49644g = this.f49641d.getOptions().getTimerExecutorService().schedule(new t1(this, 0), l10.longValue());
                } catch (Throwable th2) {
                    this.f49641d.getOptions().getLogger().j(SentryLevel.WARNING, "Failed to schedule finish timer", th2);
                    B1 status = getStatus();
                    if (status == null) {
                        status = B1.OK;
                    }
                    t(status, null);
                    this.f49649l.set(false);
                }
            }
            autoClosableReentrantLock.close();
        } catch (Throwable th3) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    @Override // io.sentry.ISpan
    public final void q(String str, Long l10, U u) {
        this.f49639b.q(str, l10, u);
    }

    @Override // io.sentry.ISpan
    public final z1 r() {
        return this.f49639b.f49681c;
    }

    @Override // io.sentry.ISpan
    public final N0 s() {
        return this.f49639b.f49680b;
    }

    @Override // io.sentry.ISpan
    public final void t(B1 b12, N0 n02) {
        x(b12, n02, true, null);
    }

    @Override // io.sentry.ISpan
    public final N0 u() {
        return this.f49639b.f49679a;
    }

    public final void v() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f49647j;
        autoClosableReentrantLock.a();
        try {
            if (this.f49645h != null) {
                this.f49645h.cancel(false);
                this.m.set(false);
                this.f49645h = null;
            }
            autoClosableReentrantLock.close();
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final void w() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f49647j;
        autoClosableReentrantLock.a();
        try {
            if (this.f49644g != null) {
                this.f49644g.cancel(false);
                this.f49649l.set(false);
                this.f49644g = null;
            }
            autoClosableReentrantLock.close();
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0110 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x(io.sentry.B1 r5, io.sentry.N0 r6, boolean r7, io.sentry.Hint r8) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.v1.x(io.sentry.B1, io.sentry.N0, boolean, io.sentry.Hint):void");
    }

    public final List y() {
        return this.f49640c;
    }

    public final Contexts z() {
        return this.f49651p;
    }
}
