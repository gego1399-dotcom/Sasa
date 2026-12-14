package I2;

import c3.C1550C;
import java.util.Objects;

/* loaded from: classes.dex */
public final class Z {

    /* renamed from: a, reason: collision with root package name */
    public final C1550C f7125a;

    /* renamed from: b, reason: collision with root package name */
    public final long f7126b;

    /* renamed from: c, reason: collision with root package name */
    public final long f7127c;

    /* renamed from: d, reason: collision with root package name */
    public final long f7128d;

    /* renamed from: e, reason: collision with root package name */
    public final long f7129e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f7130f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f7131g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f7132h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f7133i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f7134j;

    public Z(C1550C c1550c, long j10, long j11, long j12, long j13, boolean z5, boolean z6, boolean z10, boolean z11, boolean z12) {
        boolean z13 = true;
        P4.y.k(!z12 || z10);
        P4.y.k(!z11 || z10);
        if (z6 && (z10 || z11 || z12)) {
            z13 = false;
        }
        P4.y.k(z13);
        this.f7125a = c1550c;
        this.f7126b = j10;
        this.f7127c = j11;
        this.f7128d = j12;
        this.f7129e = j13;
        this.f7130f = z5;
        this.f7131g = z6;
        this.f7132h = z10;
        this.f7133i = z11;
        this.f7134j = z12;
    }

    public final Z a(long j10) {
        if (j10 == this.f7127c) {
            return this;
        }
        return new Z(this.f7125a, this.f7126b, j10, this.f7128d, this.f7129e, this.f7130f, this.f7131g, this.f7132h, this.f7133i, this.f7134j);
    }

    public final Z b(long j10) {
        if (j10 == this.f7126b) {
            return this;
        }
        return new Z(this.f7125a, j10, this.f7127c, this.f7128d, this.f7129e, this.f7130f, this.f7131g, this.f7132h, this.f7133i, this.f7134j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Z.class == obj.getClass()) {
            Z z5 = (Z) obj;
            if (this.f7126b == z5.f7126b && this.f7127c == z5.f7127c && this.f7128d == z5.f7128d && this.f7129e == z5.f7129e && this.f7130f == z5.f7130f && this.f7131g == z5.f7131g && this.f7132h == z5.f7132h && this.f7133i == z5.f7133i && this.f7134j == z5.f7134j && Objects.equals(this.f7125a, z5.f7125a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((((((((((this.f7125a.hashCode() + 527) * 31) + ((int) this.f7126b)) * 31) + ((int) this.f7127c)) * 31) + ((int) this.f7128d)) * 31) + ((int) this.f7129e)) * 31) + (this.f7130f ? 1 : 0)) * 31) + (this.f7131g ? 1 : 0)) * 31) + (this.f7132h ? 1 : 0)) * 31) + (this.f7133i ? 1 : 0)) * 31) + (this.f7134j ? 1 : 0);
    }
}
