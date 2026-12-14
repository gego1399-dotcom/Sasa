package i3;

import android.util.Range;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes3.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public long f46814a;

    /* renamed from: b, reason: collision with root package name */
    public long f46815b;

    /* renamed from: c, reason: collision with root package name */
    public double f46816c;

    /* renamed from: d, reason: collision with root package name */
    public Range f46817d;

    public final void a(long j10, long j11) {
        double doubleValue;
        P4.y.k(j10 != -9223372036854775807L);
        P4.y.k(j11 != -9223372036854775807L);
        long j12 = this.f46814a;
        if (j12 != -9223372036854775807L) {
            if (this.f46815b != -9223372036854775807L && j10 != j12) {
                doubleValue = (j11 - r4) / (j10 - j12);
                this.f46816c = (((Double) this.f46817d.clamp(Double.valueOf(doubleValue))).doubleValue() * 0.20000000298023224d) + (this.f46816c * 0.800000011920929d);
                this.f46814a = j10;
                this.f46815b = j11;
            }
        }
        doubleValue = ((Double) this.f46817d.getUpper()).doubleValue();
        this.f46816c = (((Double) this.f46817d.clamp(Double.valueOf(doubleValue))).doubleValue() * 0.20000000298023224d) + (this.f46816c * 0.800000011920929d);
        this.f46814a = j10;
        this.f46815b = j11;
    }

    public final long b(long j10) {
        if (this.f46814a == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return (long) (((j10 - r0) * this.f46816c) + this.f46815b);
    }

    public final void c() {
        this.f46816c = ((Double) this.f46817d.getUpper()).doubleValue();
        this.f46814a = -9223372036854775807L;
        this.f46815b = -9223372036854775807L;
    }

    public final void d(float f6) {
        P4.y.k(f6 > BitmapDescriptorFactory.HUE_RED);
        this.f46817d = new Range(Double.valueOf(0.0d), Double.valueOf(1.0d / f6));
        c();
    }
}
