package C2;

import I2.C0493k;
import android.os.SystemClock;
import java.util.Objects;

/* loaded from: classes.dex */
public final class E {

    /* renamed from: a, reason: collision with root package name */
    public final int f2254a;

    /* renamed from: b, reason: collision with root package name */
    public Object f2255b;

    /* renamed from: c, reason: collision with root package name */
    public int f2256c;

    /* renamed from: d, reason: collision with root package name */
    public int f2257d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f2258e;

    /* renamed from: f, reason: collision with root package name */
    public long f2259f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ G f2260g;

    public E(G g8, int i10) {
        this.f2260g = g8;
        this.f2254a = i10;
    }

    public final void a() {
        long K5;
        G g8 = this.f2260g;
        z2.O o3 = (z2.O) g8.f2270e;
        K k10 = (K) g8.f2271f;
        I2.I i10 = (I2.I) g8.f2266a;
        z2.Q currentTimeline = i10.getCurrentTimeline();
        Object l10 = currentTimeline.p() ? null : currentTimeline.l(i10.getCurrentPeriodIndex());
        int currentAdGroupIndex = i10.getCurrentAdGroupIndex();
        int currentAdIndexInAdGroup = i10.getCurrentAdIndexInAdGroup();
        long currentPosition = i10.getCurrentPosition();
        if (l10 == null || currentAdGroupIndex != -1) {
            K5 = currentAdGroupIndex != -1 ? i10.K() : -9223372036854775807L;
        } else {
            currentTimeline.g(l10, o3);
            currentPosition -= P.e0(o3.f58787e);
            K5 = P.e0(o3.f58786d);
        }
        boolean s6 = i10.s();
        if (!s6 || K5 == -9223372036854775807L || currentPosition < K5) {
            k10.d(3);
            if (s6 && K5 != -9223372036854775807L) {
                k10.f2281a.sendEmptyMessageDelayed(3, (int) Math.ceil((K5 - currentPosition) / i10.L().f58769a));
            }
            this.f2258e = false;
            return;
        }
        ((I) g8.f2269d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z5 = this.f2258e;
        int i11 = this.f2254a;
        if (z5 && Objects.equals(l10, this.f2255b) && currentAdGroupIndex == this.f2256c && currentAdIndexInAdGroup == this.f2257d) {
            if (elapsedRealtime - this.f2259f >= i11) {
                ((I2.C) g8.f2268c).f6940a.h0(C0493k.d(new H(3, i11), 1003));
                return;
            }
            return;
        }
        this.f2258e = true;
        this.f2259f = elapsedRealtime;
        this.f2255b = l10;
        this.f2256c = currentAdGroupIndex;
        this.f2257d = currentAdIndexInAdGroup;
        k10.d(3);
        k10.f2281a.sendEmptyMessageDelayed(3, i11);
    }
}
