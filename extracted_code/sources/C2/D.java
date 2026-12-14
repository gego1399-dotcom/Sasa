package C2;

import I2.C0493k;
import android.os.SystemClock;
import java.util.Objects;

/* loaded from: classes.dex */
public final class D {

    /* renamed from: a, reason: collision with root package name */
    public final int f2246a;

    /* renamed from: b, reason: collision with root package name */
    public Object f2247b;

    /* renamed from: c, reason: collision with root package name */
    public int f2248c;

    /* renamed from: d, reason: collision with root package name */
    public int f2249d;

    /* renamed from: e, reason: collision with root package name */
    public long f2250e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f2251f;

    /* renamed from: g, reason: collision with root package name */
    public long f2252g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ G f2253h;

    public D(G g8, int i10) {
        this.f2253h = g8;
        this.f2246a = i10;
    }

    public final void a() {
        G g8 = this.f2253h;
        K k10 = (K) g8.f2271f;
        I2.I i10 = (I2.I) g8.f2266a;
        if (!i10.s()) {
            if (this.f2251f) {
                k10.d(2);
            }
            this.f2251f = false;
            return;
        }
        z2.Q currentTimeline = i10.getCurrentTimeline();
        Object l10 = currentTimeline.p() ? null : currentTimeline.l(i10.getCurrentPeriodIndex());
        int currentAdGroupIndex = i10.getCurrentAdGroupIndex();
        int currentAdIndexInAdGroup = i10.getCurrentAdIndexInAdGroup();
        long currentPosition = i10.getCurrentPosition();
        if (l10 != null && currentAdGroupIndex == -1) {
            currentPosition -= P.e0(currentTimeline.g(l10, (z2.O) g8.f2270e).f58787e);
        }
        ((I) g8.f2269d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z5 = this.f2251f;
        int i11 = this.f2246a;
        if (z5 && Objects.equals(l10, this.f2247b) && currentAdGroupIndex == this.f2248c && currentAdIndexInAdGroup == this.f2249d && currentPosition == this.f2250e) {
            if (elapsedRealtime - this.f2252g >= i11) {
                ((I2.C) g8.f2268c).f6940a.h0(C0493k.d(new H(2, i11), 1003));
                return;
            }
            return;
        }
        this.f2251f = true;
        this.f2252g = elapsedRealtime;
        this.f2247b = l10;
        this.f2248c = currentAdGroupIndex;
        this.f2249d = currentAdIndexInAdGroup;
        this.f2250e = currentPosition;
        k10.d(2);
        k10.f2281a.sendEmptyMessageDelayed(2, i11);
    }
}
