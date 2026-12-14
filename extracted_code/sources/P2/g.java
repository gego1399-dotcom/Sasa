package P2;

import android.os.SystemClock;
import f3.AbstractC3262c;
import java.util.List;

/* loaded from: classes3.dex */
public final class g extends AbstractC3262c {

    /* renamed from: g, reason: collision with root package name */
    public int f12045g;

    @Override // f3.t
    public final void b(long j10, long j11, long j12, List list, d3.n[] nVarArr) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (a(this.f12045g, elapsedRealtime)) {
            for (int i10 = this.f44431b - 1; i10 >= 0; i10--) {
                if (!a(i10, elapsedRealtime)) {
                    this.f12045g = i10;
                    return;
                }
            }
            throw new IllegalStateException();
        }
    }

    @Override // f3.t
    public final int d() {
        return this.f12045g;
    }

    @Override // f3.t
    public final Object j() {
        return null;
    }

    @Override // f3.t
    public final int t() {
        return 0;
    }
}
