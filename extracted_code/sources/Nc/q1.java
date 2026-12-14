package nc;

import ac.HandlerC1144e;
import android.os.Looper;

/* loaded from: classes.dex */
public final class q1 extends AbstractC4354B {

    /* renamed from: d, reason: collision with root package name */
    public HandlerC1144e f52791d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f52792e;

    /* renamed from: f, reason: collision with root package name */
    public final J0 f52793f;

    /* renamed from: g, reason: collision with root package name */
    public final E3.d f52794g;

    /* renamed from: h, reason: collision with root package name */
    public final Rh.J f52795h;

    public q1(C4390i0 c4390i0) {
        super(c4390i0);
        this.f52792e = true;
        this.f52793f = new J0(1, this);
        E3.d dVar = new E3.d();
        dVar.f3795d = this;
        C4390i0 c4390i02 = (C4390i0) this.f50144b;
        dVar.f3794c = new E0(dVar, c4390i02);
        long elapsedRealtime = c4390i02.f52678l.elapsedRealtime();
        dVar.f3792a = elapsedRealtime;
        dVar.f3793b = elapsedRealtime;
        this.f52794g = dVar;
        this.f52795h = new Rh.J(26, this);
    }

    @Override // nc.AbstractC4354B
    public final boolean E() {
        return false;
    }

    public final void F() {
        B();
        if (this.f52791d == null) {
            this.f52791d = new HandlerC1144e(Looper.getMainLooper(), 3);
        }
    }
}
