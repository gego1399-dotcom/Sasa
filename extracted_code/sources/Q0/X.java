package Q0;

import kotlin.jvm.functions.Function1;
import t0.AbstractC4836q;

/* loaded from: classes3.dex */
public final class X extends AbstractC4836q implements S0.B {

    /* renamed from: o, reason: collision with root package name */
    public Function1 f12591o;

    /* renamed from: p, reason: collision with root package name */
    public long f12592p;

    @Override // S0.B
    public final void i(long j10) {
        if (q1.r.a(this.f12592p, j10)) {
            return;
        }
        this.f12591o.invoke(new q1.r(j10));
        this.f12592p = j10;
    }

    @Override // t0.AbstractC4836q
    public final boolean z0() {
        return true;
    }
}
