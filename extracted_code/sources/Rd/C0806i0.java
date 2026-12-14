package Rd;

/* renamed from: Rd.i0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0806i0 extends L0 {

    /* renamed from: a, reason: collision with root package name */
    public final Double f14182a;

    /* renamed from: b, reason: collision with root package name */
    public final int f14183b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f14184c;

    /* renamed from: d, reason: collision with root package name */
    public final int f14185d;

    /* renamed from: e, reason: collision with root package name */
    public final long f14186e;

    /* renamed from: f, reason: collision with root package name */
    public final long f14187f;

    public C0806i0(Double d7, int i10, boolean z5, int i11, long j10, long j11) {
        this.f14182a = d7;
        this.f14183b = i10;
        this.f14184c = z5;
        this.f14185d = i11;
        this.f14186e = j10;
        this.f14187f = j11;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof L0) {
            L0 l02 = (L0) obj;
            Double d7 = this.f14182a;
            if (d7 != null ? d7.equals(((C0806i0) l02).f14182a) : ((C0806i0) l02).f14182a == null) {
                C0806i0 c0806i0 = (C0806i0) l02;
                if (this.f14183b == c0806i0.f14183b && this.f14184c == c0806i0.f14184c && this.f14185d == c0806i0.f14185d && this.f14186e == c0806i0.f14186e && this.f14187f == c0806i0.f14187f) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        Double d7 = this.f14182a;
        int hashCode = ((((((((d7 == null ? 0 : d7.hashCode()) ^ 1000003) * 1000003) ^ this.f14183b) * 1000003) ^ (this.f14184c ? 1231 : 1237)) * 1000003) ^ this.f14185d) * 1000003;
        long j10 = this.f14186e;
        long j11 = this.f14187f;
        return ((hashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Device{batteryLevel=");
        sb2.append(this.f14182a);
        sb2.append(", batteryVelocity=");
        sb2.append(this.f14183b);
        sb2.append(", proximityOn=");
        sb2.append(this.f14184c);
        sb2.append(", orientation=");
        sb2.append(this.f14185d);
        sb2.append(", ramUsed=");
        sb2.append(this.f14186e);
        sb2.append(", diskUsed=");
        return Rh.C.l(this.f14187f, "}", sb2);
    }
}
