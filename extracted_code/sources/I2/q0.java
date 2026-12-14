package I2;

import z2.C5377c;

/* loaded from: classes3.dex */
public final class q0 extends c3.r {

    /* renamed from: c, reason: collision with root package name */
    public final z2.P f7335c;

    public q0(z2.Q q5) {
        super(q5);
        this.f7335c = new z2.P();
    }

    @Override // c3.r, z2.Q
    public final z2.O f(int i10, z2.O o3, boolean z5) {
        z2.Q q5 = this.f23506b;
        z2.O f6 = q5.f(i10, o3, z5);
        if (q5.m(f6.f58785c, this.f7335c, 0L).a()) {
            f6.h(o3.f58783a, o3.f58784b, o3.f58785c, o3.f58786d, o3.f58787e, C5377c.f58872c, true);
            return f6;
        }
        f6.f58788f = true;
        return f6;
    }
}
