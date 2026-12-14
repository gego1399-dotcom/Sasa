package I2;

/* renamed from: I2.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0488f {

    /* renamed from: a, reason: collision with root package name */
    public final long f7195a;

    /* renamed from: b, reason: collision with root package name */
    public final long f7196b;

    /* renamed from: c, reason: collision with root package name */
    public long f7197c = -9223372036854775807L;

    /* renamed from: d, reason: collision with root package name */
    public long f7198d = -9223372036854775807L;

    /* renamed from: f, reason: collision with root package name */
    public long f7200f = -9223372036854775807L;

    /* renamed from: g, reason: collision with root package name */
    public long f7201g = -9223372036854775807L;

    /* renamed from: j, reason: collision with root package name */
    public float f7204j = 0.97f;

    /* renamed from: i, reason: collision with root package name */
    public float f7203i = 1.03f;

    /* renamed from: k, reason: collision with root package name */
    public float f7205k = 1.0f;

    /* renamed from: l, reason: collision with root package name */
    public long f7206l = -9223372036854775807L;

    /* renamed from: e, reason: collision with root package name */
    public long f7199e = -9223372036854775807L;

    /* renamed from: h, reason: collision with root package name */
    public long f7202h = -9223372036854775807L;
    public long m = -9223372036854775807L;
    public long n = -9223372036854775807L;

    public C0488f(long j10, long j11) {
        this.f7195a = j10;
        this.f7196b = j11;
    }

    public final void a() {
        long j10;
        long j11 = this.f7197c;
        if (j11 != -9223372036854775807L) {
            j10 = this.f7198d;
            if (j10 == -9223372036854775807L) {
                long j12 = this.f7200f;
                if (j12 != -9223372036854775807L && j11 < j12) {
                    j11 = j12;
                }
                j10 = this.f7201g;
                if (j10 == -9223372036854775807L || j11 <= j10) {
                    j10 = j11;
                }
            }
        } else {
            j10 = -9223372036854775807L;
        }
        if (this.f7199e == j10) {
            return;
        }
        this.f7199e = j10;
        this.f7202h = j10;
        this.m = -9223372036854775807L;
        this.n = -9223372036854775807L;
        this.f7206l = -9223372036854775807L;
    }
}
