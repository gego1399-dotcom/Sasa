package W2;

import C2.P;
import android.os.Handler;
import hd.q0;
import java.io.Closeable;

/* loaded from: classes3.dex */
public final class m implements Runnable, Closeable {

    /* renamed from: a, reason: collision with root package name */
    public final Handler f17378a = P.q(null);

    /* renamed from: b, reason: collision with root package name */
    public final long f17379b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f17380c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f17381d;

    public m(n nVar, long j10) {
        this.f17381d = nVar;
        this.f17379b = j10;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f17380c = false;
        this.f17378a.removeCallbacks(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        n nVar = this.f17381d;
        E6.m mVar = nVar.f17388g;
        mVar.m(mVar.i(4, nVar.f17392k, q0.f46321g, nVar.f17389h));
        this.f17378a.postDelayed(this, this.f17379b);
    }
}
