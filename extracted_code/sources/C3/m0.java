package c3;

import z2.C5395v;
import z2.C5398y;

/* loaded from: classes3.dex */
public final class m0 extends r {

    /* renamed from: c, reason: collision with root package name */
    public final C5398y f23485c;

    public m0(z2.Q q5, C5398y c5398y) {
        super(q5);
        this.f23485c = c5398y;
    }

    public static m0 q(z2.Q q5, C5398y c5398y) {
        return q5 instanceof m0 ? new m0(((m0) q5).f23506b, c5398y) : new m0(q5, c5398y);
    }

    @Override // c3.r, z2.Q
    public final z2.P m(int i10, z2.P p10, long j10) {
        super.m(i10, p10, j10);
        C5398y c5398y = this.f23485c;
        p10.f58794c = c5398y;
        C5395v c5395v = c5398y.f58972b;
        p10.f58793b = null;
        return p10;
    }
}
