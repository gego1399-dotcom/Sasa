package md;

import com.google.android.gms.internal.measurement.M2;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* renamed from: md.B, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4224B extends S {

    /* renamed from: c, reason: collision with root package name */
    public final Executor f51777c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C f51778d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f51779e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C f51780f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f51781g;

    public C4224B(C c2, Executor executor) {
        this.f51778d = c2;
        executor.getClass();
        this.f51777c = executor;
    }

    @Override // md.S
    public final void a(Throwable th2) {
        C c2 = this.f51778d;
        c2.n = null;
        if (th2 instanceof ExecutionException) {
            c2.m(((ExecutionException) th2).getCause());
        } else if (th2 instanceof CancellationException) {
            c2.cancel(false);
        } else {
            c2.m(th2);
        }
    }

    @Override // md.S
    public final void b(Object obj) {
        this.f51778d.n = null;
        switch (this.f51779e) {
            case 0:
                this.f51780f.n((ListenableFuture) obj);
                break;
            default:
                this.f51780f.l(obj);
                break;
        }
    }

    @Override // md.S
    public final boolean d() {
        return this.f51778d.isDone();
    }

    @Override // md.S
    public final Object e() {
        switch (this.f51779e) {
            case 0:
                return ((M2) this.f51781g).call();
            default:
                return ((Callable) this.f51781g).call();
        }
    }

    @Override // md.S
    public final String f() {
        switch (this.f51779e) {
            case 0:
                return ((M2) this.f51781g).toString();
            default:
                return ((Callable) this.f51781g).toString();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C4224B(C c2, M2 m22, Executor executor) {
        this(c2, executor);
        this.f51779e = 0;
        this.f51780f = c2;
        this.f51781g = m22;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C4224B(C c2, Callable callable) {
        this(c2, D.f51784a);
        this.f51779e = 1;
        this.f51780f = c2;
        this.f51781g = callable;
    }
}
