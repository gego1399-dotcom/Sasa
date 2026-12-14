package Vd;

import Od.y;
import T2.p;
import f3.C3264e;
import f3.C3265f;
import f3.C3269j;
import f3.n;
import f3.q;
import gb.h;
import hd.E;
import hd.J;
import hd.l0;
import io.sentry.IScope;
import io.sentry.ScopeCallback;
import io.sentry.SentryOptions;
import io.sentry.Session;
import io.sentry.android.core.InternalSentrySdk;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import tc.C4874j;
import z2.S;

/* loaded from: classes3.dex */
public final /* synthetic */ class b implements h, n, ScopeCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f17015a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f17016b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f17017c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f17018d;

    public /* synthetic */ b(Session.State state, boolean z5, AtomicReference atomicReference, SentryOptions sentryOptions) {
        this.f17016b = state;
        this.f17015a = z5;
        this.f17017c = atomicReference;
        this.f17018d = sentryOptions;
    }

    @Override // gb.h
    public void a(Exception exc) {
        c cVar = (c) this.f17016b;
        C4874j c4874j = (C4874j) this.f17017c;
        Od.b bVar = (Od.b) this.f17018d;
        if (exc != null) {
            c4874j.c(exc);
            return;
        }
        if (this.f17015a) {
            boolean z5 = true;
            CountDownLatch countDownLatch = new CountDownLatch(1);
            new Thread(new p(5, cVar, countDownLatch)).start();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            ExecutorService executorService = y.f11396a;
            boolean z6 = false;
            try {
                long nanos = timeUnit.toNanos(2L);
                long nanoTime = System.nanoTime() + nanos;
                while (true) {
                    try {
                        try {
                            countDownLatch.await(nanos, TimeUnit.NANOSECONDS);
                            break;
                        } catch (Throwable th2) {
                            th = th2;
                            if (z5) {
                                Thread.currentThread().interrupt();
                            }
                            throw th;
                        }
                    } catch (InterruptedException unused) {
                        nanos = nanoTime - System.nanoTime();
                        z6 = true;
                    }
                }
                if (z6) {
                    Thread.currentThread().interrupt();
                }
            } catch (Throwable th3) {
                th = th3;
                z5 = z6;
            }
        }
        c4874j.d(bVar);
    }

    @Override // f3.n
    public l0 c(int i10, S s6, int[] iArr) {
        q qVar = (q) this.f17016b;
        C3269j c3269j = (C3269j) this.f17017c;
        int[] iArr2 = (int[]) this.f17018d;
        qVar.getClass();
        C3264e c3264e = new C3264e(qVar, c3269j);
        int i11 = iArr2[i10];
        E z5 = J.z();
        for (int i12 = 0; i12 < s6.f58807a; i12++) {
            z5.b(new C3265f(i10, s6, i12, c3269j, iArr[i12], this.f17015a, c3264e, i11));
        }
        return z5.g();
    }

    @Override // io.sentry.ScopeCallback
    public void run(IScope iScope) {
        InternalSentrySdk.lambda$updateSession$2((Session.State) this.f17016b, this.f17015a, (AtomicReference) this.f17017c, (SentryOptions) this.f17018d, iScope);
    }

    public /* synthetic */ b(boolean z5, Object obj, Object obj2, Object obj3) {
        this.f17016b = obj;
        this.f17017c = obj2;
        this.f17015a = z5;
        this.f17018d = obj3;
    }
}
