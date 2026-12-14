package C2;

import I2.C0493k;
import android.os.SystemClock;

/* loaded from: classes.dex */
public final class F {

    /* renamed from: a, reason: collision with root package name */
    public final int f2261a;

    /* renamed from: b, reason: collision with root package name */
    public int f2262b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f2263c;

    /* renamed from: d, reason: collision with root package name */
    public long f2264d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ G f2265e;

    public F(G g8, int i10) {
        this.f2265e = g8;
        this.f2261a = i10;
    }

    public final void a() {
        G g8 = this.f2265e;
        K k10 = (K) g8.f2271f;
        I2.I i10 = (I2.I) g8.f2266a;
        int playbackSuppressionReason = i10.getPlaybackSuppressionReason();
        if (!i10.getPlayWhenReady() || i10.getPlaybackState() == 1 || i10.getPlaybackState() == 4 || playbackSuppressionReason == 0 || playbackSuppressionReason == 1) {
            if (this.f2263c) {
                k10.d(4);
            }
            this.f2263c = false;
            return;
        }
        ((I) g8.f2269d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z5 = this.f2263c;
        int i11 = this.f2261a;
        if (z5 && this.f2262b == playbackSuppressionReason) {
            if (elapsedRealtime - this.f2264d >= i11) {
                ((I2.C) g8.f2268c).f6940a.h0(C0493k.d(new H(4, i11), 1003));
                return;
            }
            return;
        }
        this.f2263c = true;
        this.f2264d = elapsedRealtime;
        this.f2262b = playbackSuppressionReason;
        k10.d(4);
        k10.f2281a.sendEmptyMessageDelayed(4, i11);
    }
}
