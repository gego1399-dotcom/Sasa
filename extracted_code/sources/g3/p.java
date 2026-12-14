package g3;

import P4.y;
import android.os.Looper;
import android.os.SystemClock;
import androidx.appcompat.widget.C1243n0;
import h3.ExecutorC3544a;
import java.io.IOException;

/* loaded from: classes.dex */
public final class p implements q {

    /* renamed from: d, reason: collision with root package name */
    public static final j f45183d = new j(0, -9223372036854775807L);

    /* renamed from: e, reason: collision with root package name */
    public static final j f45184e = new j(2, -9223372036854775807L);

    /* renamed from: f, reason: collision with root package name */
    public static final j f45185f = new j(3, -9223372036854775807L);

    /* renamed from: a, reason: collision with root package name */
    public final ExecutorC3544a f45186a;

    /* renamed from: b, reason: collision with root package name */
    public k f45187b;

    /* renamed from: c, reason: collision with root package name */
    public IOException f45188c;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public p(java.lang.String r4) {
        /*
            r3 = this;
            java.lang.String r0 = "ExoPlayer:Loader:"
            java.lang.String r4 = Rh.C.p(r0, r4)
            java.lang.String r0 = C2.P.f2293a
            C2.N r0 = new C2.N
            r1 = 0
            r0.<init>(r4, r1)
            java.util.concurrent.ExecutorService r4 = java.util.concurrent.Executors.newSingleThreadExecutor(r0)
            androidx.appcompat.widget.n0 r0 = new androidx.appcompat.widget.n0
            r2 = 16
            r0.<init>(r2)
            h3.a r2 = new h3.a
            r2.<init>(r4, r0, r1)
            r3.<init>(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.p.<init>(java.lang.String):void");
    }

    @Override // g3.q
    public final void a() {
        IOException iOException = this.f45188c;
        if (iOException != null) {
            throw iOException;
        }
        k kVar = this.f45187b;
        if (kVar != null) {
            int i10 = kVar.f45171a;
            IOException iOException2 = kVar.f45175e;
            if (iOException2 != null && kVar.f45176f > i10) {
                throw iOException2;
            }
        }
    }

    public final void b() {
        k kVar = this.f45187b;
        kVar.getClass();
        kVar.a(false);
    }

    public final boolean c() {
        return this.f45188c != null;
    }

    public final boolean d() {
        return this.f45187b != null;
    }

    public final void e(m mVar) {
        k kVar = this.f45187b;
        if (kVar != null) {
            kVar.a(true);
        }
        ExecutorC3544a executorC3544a = this.f45186a;
        if (mVar != null) {
            executorC3544a.execute(new n(0, mVar));
        }
        ((C1243n0) executorC3544a.f46133c).accept(executorC3544a.f46132b);
    }

    public final void f(l lVar, i iVar, int i10) {
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        this.f45188c = null;
        k kVar = new k(this, myLooper, lVar, iVar, i10, SystemClock.elapsedRealtime());
        y.x(this.f45187b == null);
        this.f45187b = kVar;
        kVar.b();
    }

    public p(ExecutorC3544a executorC3544a) {
        this.f45186a = executorC3544a;
    }
}
