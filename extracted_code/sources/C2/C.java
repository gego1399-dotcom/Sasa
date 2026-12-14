package C2;

import I2.C0493k;
import android.os.SystemClock;
import java.util.Objects;

/* loaded from: classes.dex */
public final class C {

    /* renamed from: a, reason: collision with root package name */
    public final int f2237a;

    /* renamed from: b, reason: collision with root package name */
    public Object f2238b;

    /* renamed from: c, reason: collision with root package name */
    public int f2239c;

    /* renamed from: d, reason: collision with root package name */
    public int f2240d;

    /* renamed from: e, reason: collision with root package name */
    public long f2241e;

    /* renamed from: f, reason: collision with root package name */
    public long f2242f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f2243g;

    /* renamed from: h, reason: collision with root package name */
    public long f2244h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ G f2245i;

    public C(G g8, int i10) {
        this.f2245i = g8;
        this.f2237a = i10;
    }

    public final void a() {
        int i10;
        G g8 = this.f2245i;
        K k10 = (K) g8.f2271f;
        I2.I i11 = (I2.I) g8.f2266a;
        if (i11.getPlaybackState() != 2 || !i11.getPlayWhenReady() || i11.getPlaybackSuppressionReason() != 0) {
            if (this.f2243g) {
                k10.d(1);
            }
            this.f2243g = false;
            return;
        }
        z2.Q currentTimeline = i11.getCurrentTimeline();
        Object l10 = currentTimeline.p() ? null : currentTimeline.l(i11.getCurrentPeriodIndex());
        int currentAdGroupIndex = i11.getCurrentAdGroupIndex();
        int currentAdIndexInAdGroup = i11.getCurrentAdIndexInAdGroup();
        long F5 = i11.F();
        long max = Math.max(0L, i11.getTotalBufferedDuration() - Math.max(0L, F5 - i11.getCurrentPosition()));
        if (l10 != null && currentAdGroupIndex == -1) {
            F5 -= P.e0(currentTimeline.g(l10, (z2.O) g8.f2270e).f58787e);
        }
        ((I) g8.f2269d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z5 = this.f2243g;
        int i12 = this.f2237a;
        if (z5 && Objects.equals(l10, this.f2238b) && currentAdGroupIndex == this.f2239c && currentAdIndexInAdGroup == this.f2240d) {
            i10 = currentAdGroupIndex;
            if (F5 == this.f2241e && max == this.f2242f) {
                if (elapsedRealtime - this.f2244h >= i12) {
                    ((I2.C) g8.f2268c).f6940a.h0(C0493k.d(new H(1, i12), 1003));
                    return;
                }
                return;
            }
        } else {
            i10 = currentAdGroupIndex;
        }
        this.f2243g = true;
        this.f2244h = elapsedRealtime;
        this.f2238b = l10;
        this.f2239c = i10;
        this.f2240d = currentAdIndexInAdGroup;
        this.f2241e = F5;
        this.f2242f = max;
        k10.d(1);
        k10.f2281a.sendEmptyMessageDelayed(1, i12);
    }
}
