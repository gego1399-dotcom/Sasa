package I2;

import C2.AbstractC0209b;
import android.os.Looper;

/* loaded from: classes.dex */
public final class p0 {

    /* renamed from: a, reason: collision with root package name */
    public final o0 f7327a;

    /* renamed from: b, reason: collision with root package name */
    public final n0 f7328b;

    /* renamed from: c, reason: collision with root package name */
    public int f7329c;

    /* renamed from: d, reason: collision with root package name */
    public Object f7330d;

    /* renamed from: e, reason: collision with root package name */
    public final Looper f7331e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f7332f;

    public p0(n0 n0Var, o0 o0Var, z2.Q q5, int i10, Looper looper) {
        this.f7328b = n0Var;
        this.f7327a = o0Var;
        this.f7331e = looper;
    }

    public final synchronized void a(boolean z5) {
        notifyAll();
    }

    public final void b() {
        P4.y.x(!this.f7332f);
        this.f7332f = true;
        Q q5 = (Q) this.f7328b;
        if (!q5.f7055K && q5.f7086j.getThread().isAlive()) {
            q5.f7084h.a(14, this).b();
        } else {
            AbstractC0209b.g("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            a(false);
        }
    }
}
