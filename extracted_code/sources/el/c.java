package el;

import Aj.k;
import T2.p;
import android.os.Handler;
import android.os.Looper;
import dl.AbstractC3026C;
import dl.B0;
import dl.C3056n;
import dl.J;
import dl.O;
import dl.W;
import dl.Y;
import il.h;
import il.o;
import j0.f;
import java.util.concurrent.CancellationException;
import kl.C4061e;
import kl.ExecutorC4060d;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class c extends AbstractC3026C implements O {

    /* renamed from: b, reason: collision with root package name */
    public final Handler f44242b;

    /* renamed from: c, reason: collision with root package name */
    public final String f44243c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f44244d;

    /* renamed from: e, reason: collision with root package name */
    public final c f44245e;

    public c(Handler handler, String str, boolean z5) {
        this.f44242b = handler;
        this.f44243c = str;
        this.f44244d = z5;
        this.f44245e = z5 ? this : new c(handler, str, true);
    }

    @Override // dl.AbstractC3026C
    public final boolean C(k kVar) {
        return (this.f44244d && Intrinsics.areEqual(Looper.myLooper(), this.f44242b.getLooper())) ? false : true;
    }

    @Override // dl.AbstractC3026C
    public AbstractC3026C R(int i10) {
        h.a(i10);
        return this;
    }

    public final void T(k kVar, Runnable runnable) {
        J.g(kVar, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        C4061e c4061e = W.f42970a;
        ExecutorC4060d.f50774b.o(kVar, runnable);
    }

    @Override // dl.O
    public final Y a(long j10, Runnable runnable, k kVar) {
        if (j10 > 4611686018427387903L) {
            j10 = 4611686018427387903L;
        }
        if (this.f44242b.postDelayed(runnable, j10)) {
            return new com.deliveryhero.adtechsdk.infrastructure.util.a(1, this, runnable);
        }
        T(kVar, runnable);
        return B0.f42927a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return cVar.f44242b == this.f44242b && cVar.f44244d == this.f44244d;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f44242b) ^ (this.f44244d ? 1231 : 1237);
    }

    @Override // dl.O
    public final void j(long j10, C3056n c3056n) {
        p pVar = new p(28, c3056n, this);
        if (j10 > 4611686018427387903L) {
            j10 = 4611686018427387903L;
        }
        if (this.f44242b.postDelayed(pVar, j10)) {
            c3056n.u(new W7.h(7, this, pVar));
        } else {
            T(c3056n.f43017e, pVar);
        }
    }

    @Override // dl.AbstractC3026C
    public final void o(k kVar, Runnable runnable) {
        if (this.f44242b.post(runnable)) {
            return;
        }
        T(kVar, runnable);
    }

    @Override // dl.AbstractC3026C
    public final String toString() {
        c cVar;
        String str;
        C4061e c4061e = W.f42970a;
        c cVar2 = o.f47249a;
        if (this == cVar2) {
            str = "Dispatchers.Main";
        } else {
            try {
                cVar = cVar2.f44245e;
            } catch (UnsupportedOperationException unused) {
                cVar = null;
            }
            str = this == cVar ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String str2 = this.f44243c;
        if (str2 == null) {
            str2 = this.f44242b.toString();
        }
        return this.f44244d ? f.h(str2, ".immediate") : str2;
    }

    public c(Handler handler) {
        this(handler, null, false);
    }
}
