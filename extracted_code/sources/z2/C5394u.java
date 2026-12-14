package z2;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* renamed from: z2.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5394u {

    /* renamed from: a, reason: collision with root package name */
    public final long f58959a;

    /* renamed from: b, reason: collision with root package name */
    public final long f58960b;

    /* renamed from: c, reason: collision with root package name */
    public final long f58961c;

    /* renamed from: d, reason: collision with root package name */
    public final float f58962d;

    /* renamed from: e, reason: collision with root package name */
    public final float f58963e;

    static {
        new C5393t().a();
        C2.P.L(0);
        C2.P.L(1);
        C2.P.L(2);
        C2.P.L(3);
        C2.P.L(4);
    }

    public C5394u(C5393t c5393t) {
        long j10 = c5393t.f58954a;
        long j11 = c5393t.f58955b;
        long j12 = c5393t.f58956c;
        float f6 = c5393t.f58957d;
        float f10 = c5393t.f58958e;
        this.f58959a = j10;
        this.f58960b = j11;
        this.f58961c = j12;
        this.f58962d = f6;
        this.f58963e = f10;
    }

    public final C5393t a() {
        C5393t c5393t = new C5393t();
        c5393t.f58954a = this.f58959a;
        c5393t.f58955b = this.f58960b;
        c5393t.f58956c = this.f58961c;
        c5393t.f58957d = this.f58962d;
        c5393t.f58958e = this.f58963e;
        return c5393t;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5394u)) {
            return false;
        }
        C5394u c5394u = (C5394u) obj;
        return this.f58959a == c5394u.f58959a && this.f58960b == c5394u.f58960b && this.f58961c == c5394u.f58961c && this.f58962d == c5394u.f58962d && this.f58963e == c5394u.f58963e;
    }

    public final int hashCode() {
        long j10 = this.f58959a;
        long j11 = this.f58960b;
        int i10 = ((((int) (j10 ^ (j10 >>> 32))) * 31) + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        long j12 = this.f58961c;
        int i11 = (i10 + ((int) ((j12 >>> 32) ^ j12))) * 31;
        float f6 = this.f58962d;
        int floatToIntBits = (i11 + (f6 != BitmapDescriptorFactory.HUE_RED ? Float.floatToIntBits(f6) : 0)) * 31;
        float f10 = this.f58963e;
        return floatToIntBits + (f10 != BitmapDescriptorFactory.HUE_RED ? Float.floatToIntBits(f10) : 0);
    }
}
