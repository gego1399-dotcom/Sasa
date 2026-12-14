package tc;

import Em.ExecutorC0296a;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* renamed from: tc.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4881q extends Task {

    /* renamed from: a, reason: collision with root package name */
    public final Object f55167a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final Eh.c f55168b = new Eh.c(4);

    /* renamed from: c, reason: collision with root package name */
    public boolean f55169c;

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f55170d;

    /* renamed from: e, reason: collision with root package name */
    public Object f55171e;

    /* renamed from: f, reason: collision with root package name */
    public Exception f55172f;

    @Override // com.google.android.gms.tasks.Task
    public final C4881q a(Executor executor, InterfaceC4869e interfaceC4869e) {
        this.f55168b.f(new C4879o(executor, interfaceC4869e));
        t();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final C4881q b(Executor executor, InterfaceC4870f interfaceC4870f) {
        this.f55168b.f(new C4879o(executor, interfaceC4870f));
        t();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final C4881q c(InterfaceC4870f interfaceC4870f) {
        this.f55168b.f(new C4879o(AbstractC4875k.f55148a, interfaceC4870f));
        t();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final C4881q d(OnFailureListener onFailureListener) {
        e(AbstractC4875k.f55148a, onFailureListener);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final C4881q e(Executor executor, OnFailureListener onFailureListener) {
        this.f55168b.f(new C4879o(executor, onFailureListener));
        t();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final C4881q f(Executor executor, OnSuccessListener onSuccessListener) {
        this.f55168b.f(new C4879o(executor, onSuccessListener));
        t();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public final C4881q g(Executor executor, InterfaceC4867c interfaceC4867c) {
        C4881q c4881q = new C4881q();
        this.f55168b.f(new C4878n(executor, interfaceC4867c, c4881q, 0));
        t();
        return c4881q;
    }

    @Override // com.google.android.gms.tasks.Task
    public final C4881q h(Executor executor, InterfaceC4867c interfaceC4867c) {
        C4881q c4881q = new C4881q();
        this.f55168b.f(new C4878n(executor, interfaceC4867c, c4881q, 1));
        t();
        return c4881q;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Exception i() {
        Exception exc;
        synchronized (this.f55167a) {
            exc = this.f55172f;
        }
        return exc;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Object j() {
        Object obj;
        synchronized (this.f55167a) {
            try {
                Preconditions.checkState(this.f55169c, "Task is not yet complete");
                if (this.f55170d) {
                    throw new CancellationException("Task is already canceled.");
                }
                Exception exc = this.f55172f;
                if (exc != null) {
                    throw new C4872h(exc);
                }
                obj = this.f55171e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return obj;
    }

    @Override // com.google.android.gms.tasks.Task
    public final Object k(Class cls) {
        Object obj;
        synchronized (this.f55167a) {
            try {
                Preconditions.checkState(this.f55169c, "Task is not yet complete");
                if (this.f55170d) {
                    throw new CancellationException("Task is already canceled.");
                }
                if (cls.isInstance(this.f55172f)) {
                    throw ((Throwable) cls.cast(this.f55172f));
                }
                Exception exc = this.f55172f;
                if (exc != null) {
                    throw new C4872h(exc);
                }
                obj = this.f55171e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return obj;
    }

    @Override // com.google.android.gms.tasks.Task
    public final boolean l() {
        boolean z5;
        synchronized (this.f55167a) {
            z5 = this.f55169c;
        }
        return z5;
    }

    @Override // com.google.android.gms.tasks.Task
    public final boolean m() {
        boolean z5;
        synchronized (this.f55167a) {
            try {
                z5 = false;
                if (this.f55169c && !this.f55170d && this.f55172f == null) {
                    z5 = true;
                }
            } finally {
            }
        }
        return z5;
    }

    @Override // com.google.android.gms.tasks.Task
    public final C4881q n(Executor executor, InterfaceC4873i interfaceC4873i) {
        C4881q c4881q = new C4881q();
        this.f55168b.f(new C4879o(executor, interfaceC4873i, c4881q));
        t();
        return c4881q;
    }

    @Override // com.google.android.gms.tasks.Task
    public final C4881q o(InterfaceC4873i interfaceC4873i) {
        ExecutorC0296a executorC0296a = AbstractC4875k.f55148a;
        C4881q c4881q = new C4881q();
        this.f55168b.f(new C4879o(executorC0296a, interfaceC4873i, c4881q));
        t();
        return c4881q;
    }

    public final void p(Object obj) {
        synchronized (this.f55167a) {
            if (this.f55169c) {
                throw C4868d.a(this);
            }
            this.f55169c = true;
            this.f55171e = obj;
        }
        this.f55168b.g(this);
    }

    public final boolean q(Object obj) {
        synchronized (this.f55167a) {
            try {
                if (this.f55169c) {
                    return false;
                }
                this.f55169c = true;
                this.f55171e = obj;
                this.f55168b.g(this);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void r(Exception exc) {
        Preconditions.checkNotNull(exc, "Exception must not be null");
        synchronized (this.f55167a) {
            if (this.f55169c) {
                throw C4868d.a(this);
            }
            this.f55169c = true;
            this.f55172f = exc;
        }
        this.f55168b.g(this);
    }

    public final void s() {
        synchronized (this.f55167a) {
            try {
                if (this.f55169c) {
                    return;
                }
                this.f55169c = true;
                this.f55170d = true;
                this.f55168b.g(this);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void t() {
        synchronized (this.f55167a) {
            try {
                if (this.f55169c) {
                    this.f55168b.g(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
