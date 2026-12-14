package R1;

import android.view.animation.Interpolator;

/* renamed from: R1.l0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC0768l0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f13179a;

    /* renamed from: b, reason: collision with root package name */
    public float f13180b;

    /* renamed from: c, reason: collision with root package name */
    public final Interpolator f13181c;

    /* renamed from: d, reason: collision with root package name */
    public final long f13182d;

    public AbstractC0768l0(int i10, Interpolator interpolator, long j10) {
        this.f13179a = i10;
        this.f13181c = interpolator;
        this.f13182d = j10;
    }

    public float a() {
        return 1.0f;
    }

    public long b() {
        return this.f13182d;
    }

    public float c() {
        Interpolator interpolator = this.f13181c;
        return interpolator != null ? interpolator.getInterpolation(this.f13180b) : this.f13180b;
    }

    public int d() {
        return this.f13179a;
    }

    public void e(float f6) {
        this.f13180b = f6;
    }
}
