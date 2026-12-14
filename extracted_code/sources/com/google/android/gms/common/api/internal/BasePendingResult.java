package com.google.android.gms.common.api.internal;

import Fb.k;
import Ib.InterfaceC0514c;
import ac.HandlerC1144e;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public abstract class BasePendingResult<R extends Fb.k> extends PendingResult<R> {
    public static final Bd.a n = new Bd.a(7);

    /* renamed from: a, reason: collision with root package name */
    public final Object f28771a;

    /* renamed from: b, reason: collision with root package name */
    public final CallbackHandler f28772b;

    /* renamed from: c, reason: collision with root package name */
    public final CountDownLatch f28773c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f28774d;

    /* renamed from: e, reason: collision with root package name */
    public Fb.l f28775e;

    /* renamed from: f, reason: collision with root package name */
    public final AtomicReference f28776f;

    /* renamed from: g, reason: collision with root package name */
    public Fb.k f28777g;

    /* renamed from: h, reason: collision with root package name */
    public Status f28778h;

    /* renamed from: i, reason: collision with root package name */
    public volatile boolean f28779i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f28780j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f28781k;

    /* renamed from: l, reason: collision with root package name */
    public InterfaceC0514c f28782l;
    public boolean m;
    private N resultGuardian;

    public static class CallbackHandler<R extends Fb.k> extends HandlerC1144e {
        public CallbackHandler(Looper looper) {
            super(looper, 0);
        }

        public final void a(Fb.l lVar, Fb.k kVar) {
            Bd.a aVar = BasePendingResult.n;
            sendMessage(obtainMessage(1, new Pair((Fb.l) Preconditions.checkNotNull(lVar), kVar)));
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 != 1) {
                if (i10 != 2) {
                    Log.wtf("BasePendingResult", A.B.j(i10, "Don't know how to handle message: ", new StringBuilder(String.valueOf(i10).length() + 34)), new Exception());
                    return;
                } else {
                    ((BasePendingResult) message.obj).forceFailureUnlessReady(Status.RESULT_TIMEOUT);
                    return;
                }
            }
            Pair pair = (Pair) message.obj;
            Fb.l lVar = (Fb.l) pair.first;
            Fb.k kVar = (Fb.k) pair.second;
            try {
                lVar.onResult(kVar);
            } catch (RuntimeException e10) {
                BasePendingResult.e(kVar);
                throw e10;
            }
        }
    }

    @Deprecated
    public BasePendingResult() {
        this.f28771a = new Object();
        this.f28773c = new CountDownLatch(1);
        this.f28774d = new ArrayList();
        this.f28776f = new AtomicReference();
        this.m = false;
        this.f28772b = new CallbackHandler(Looper.getMainLooper());
        new WeakReference(null);
    }

    public static void e(Fb.k kVar) {
        if (kVar instanceof Fb.h) {
            try {
                ((Fb.h) kVar).release();
            } catch (RuntimeException e10) {
                Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(kVar)), e10);
            }
        }
    }

    @Override // com.google.android.gms.common.api.PendingResult
    public final Fb.k a() {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        Preconditions.checkState(!this.f28779i, "Result has already been consumed.");
        Preconditions.checkState(true, "Cannot await if then() has been called.");
        try {
            if (!this.f28773c.await(0L, timeUnit)) {
                forceFailureUnlessReady(Status.RESULT_TIMEOUT);
            }
        } catch (InterruptedException unused) {
            forceFailureUnlessReady(Status.RESULT_INTERRUPTED);
        }
        Preconditions.checkState(isReady(), "Result is not ready.");
        return b();
    }

    @Override // com.google.android.gms.common.api.PendingResult
    public final void addStatusListener(PendingResult.StatusListener statusListener) {
        Preconditions.checkArgument(statusListener != null, "Callback cannot be null.");
        synchronized (this.f28771a) {
            try {
                if (isReady()) {
                    statusListener.onComplete(this.f28778h);
                } else {
                    this.f28774d.add(statusListener);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final Fb.k b() {
        Fb.k kVar;
        synchronized (this.f28771a) {
            Preconditions.checkState(!this.f28779i, "Result has already been consumed.");
            Preconditions.checkState(isReady(), "Result is not ready.");
            kVar = this.f28777g;
            this.f28777g = null;
            this.f28775e = null;
            this.f28779i = true;
        }
        if (this.f28776f.getAndSet(null) == null) {
            return (Fb.k) Preconditions.checkNotNull(kVar);
        }
        throw new ClassCastException();
    }

    public final void c(Fb.k kVar) {
        this.f28777g = kVar;
        this.f28778h = kVar.getStatus();
        this.f28782l = null;
        this.f28773c.countDown();
        if (this.f28780j) {
            this.f28775e = null;
        } else {
            Fb.l lVar = this.f28775e;
            if (lVar != null) {
                CallbackHandler callbackHandler = this.f28772b;
                callbackHandler.removeMessages(2);
                callbackHandler.a(lVar, b());
            } else if (this.f28777g instanceof Fb.h) {
                this.resultGuardian = new N(this);
            }
        }
        ArrayList arrayList = this.f28774d;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((PendingResult.StatusListener) arrayList.get(i10)).onComplete(this.f28778h);
        }
        arrayList.clear();
    }

    public void cancel() {
        synchronized (this.f28771a) {
            try {
                if (!this.f28780j && !this.f28779i) {
                    InterfaceC0514c interfaceC0514c = this.f28782l;
                    if (interfaceC0514c != null) {
                        try {
                            ((Ib.z) interfaceC0514c).N0();
                        } catch (RemoteException unused) {
                        }
                    }
                    e(this.f28777g);
                    this.f28780j = true;
                    c(createFailedResult(Status.RESULT_CANCELED));
                }
            } finally {
            }
        }
    }

    public abstract R createFailedResult(Status status);

    public final void d() {
        boolean z5 = true;
        if (!this.m && !((Boolean) n.get()).booleanValue()) {
            z5 = false;
        }
        this.m = z5;
    }

    @Deprecated
    public final void forceFailureUnlessReady(Status status) {
        synchronized (this.f28771a) {
            try {
                if (!isReady()) {
                    setResult(createFailedResult(status));
                    this.f28781k = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean isReady() {
        return this.f28773c.getCount() == 0;
    }

    public final void setCancelToken(InterfaceC0514c interfaceC0514c) {
        synchronized (this.f28771a) {
            this.f28782l = interfaceC0514c;
        }
    }

    public final void setResult(R r5) {
        synchronized (this.f28771a) {
            try {
                if (this.f28781k || this.f28780j) {
                    e(r5);
                    return;
                }
                isReady();
                Preconditions.checkState(!isReady(), "Results have already been set");
                Preconditions.checkState(!this.f28779i, "Result has already been consumed");
                c(r5);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void setResultCallback(Fb.l lVar) {
        boolean z5;
        synchronized (this.f28771a) {
            try {
                if (lVar == null) {
                    this.f28775e = null;
                    return;
                }
                Preconditions.checkState(!this.f28779i, "Result has already been consumed.");
                Preconditions.checkState(true, "Cannot set callbacks if then() has been called.");
                synchronized (this.f28771a) {
                    z5 = this.f28780j;
                }
                if (z5) {
                    return;
                }
                if (isReady()) {
                    this.f28772b.a(lVar, b());
                } else {
                    this.f28775e = lVar;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Deprecated
    public BasePendingResult(Looper looper) {
        this.f28771a = new Object();
        this.f28773c = new CountDownLatch(1);
        this.f28774d = new ArrayList();
        this.f28776f = new AtomicReference();
        this.m = false;
        this.f28772b = new CallbackHandler(looper);
        new WeakReference(null);
    }

    public final void setResultCallback(Fb.l lVar, long j10, TimeUnit timeUnit) {
        boolean z5;
        synchronized (this.f28771a) {
            try {
                if (lVar == null) {
                    this.f28775e = null;
                    return;
                }
                Preconditions.checkState(!this.f28779i, "Result has already been consumed.");
                Preconditions.checkState(true, "Cannot set callbacks if then() has been called.");
                synchronized (this.f28771a) {
                    z5 = this.f28780j;
                }
                if (z5) {
                    return;
                }
                if (isReady()) {
                    this.f28772b.a(lVar, b());
                } else {
                    this.f28775e = lVar;
                    CallbackHandler callbackHandler = this.f28772b;
                    callbackHandler.sendMessageDelayed(callbackHandler.obtainMessage(2, this), timeUnit.toMillis(j10));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public BasePendingResult(GoogleApiClient googleApiClient) {
        this.f28771a = new Object();
        this.f28773c = new CountDownLatch(1);
        this.f28774d = new ArrayList();
        this.f28776f = new AtomicReference();
        this.m = false;
        this.f28772b = new CallbackHandler(googleApiClient != null ? googleApiClient.getLooper() : Looper.getMainLooper());
        new WeakReference(googleApiClient);
    }

    public BasePendingResult(CallbackHandler<R> callbackHandler) {
        this.f28771a = new Object();
        this.f28773c = new CountDownLatch(1);
        this.f28774d = new ArrayList();
        this.f28776f = new AtomicReference();
        this.m = false;
        this.f28772b = (CallbackHandler) Preconditions.checkNotNull(callbackHandler, "CallbackHandler must not be null");
        new WeakReference(null);
    }
}
