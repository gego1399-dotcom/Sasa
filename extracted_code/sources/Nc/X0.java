package nc;

import java.util.Objects;

/* loaded from: classes.dex */
public final class X0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ V0 f52518a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f52519b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Y0 f52520c;

    public X0(Y0 y02, V0 v02, long j10) {
        this.f52518a = v02;
        this.f52519b = j10;
        Objects.requireNonNull(y02);
        this.f52520c = y02;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j10 = this.f52519b;
        Y0 y02 = this.f52520c;
        y02.K(this.f52518a, false, j10);
        y02.f52528f = null;
        C4394j1 p10 = ((C4390i0) y02.f50144b).p();
        p10.B();
        p10.C();
        p10.P(new Eb.h(p10, null));
    }
}
