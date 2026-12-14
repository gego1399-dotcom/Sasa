package Rd;

import android.os.Build;

/* renamed from: Rd.t0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0827t0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f14290a;

    /* renamed from: b, reason: collision with root package name */
    public final int f14291b;

    /* renamed from: c, reason: collision with root package name */
    public final long f14292c;

    /* renamed from: d, reason: collision with root package name */
    public final long f14293d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f14294e;

    /* renamed from: f, reason: collision with root package name */
    public final int f14295f;

    public C0827t0(int i10, int i11, long j10, long j11, boolean z5, int i12) {
        String str = Build.MODEL;
        String str2 = Build.MANUFACTURER;
        String str3 = Build.PRODUCT;
        this.f14290a = i10;
        if (str == null) {
            throw new NullPointerException("Null model");
        }
        this.f14291b = i11;
        this.f14292c = j10;
        this.f14293d = j11;
        this.f14294e = z5;
        this.f14295f = i12;
        if (str2 == null) {
            throw new NullPointerException("Null manufacturer");
        }
        if (str3 == null) {
            throw new NullPointerException("Null modelClass");
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0827t0)) {
            return false;
        }
        C0827t0 c0827t0 = (C0827t0) obj;
        if (this.f14290a != c0827t0.f14290a) {
            return false;
        }
        String str = Build.MODEL;
        if (!str.equals(str) || this.f14291b != c0827t0.f14291b || this.f14292c != c0827t0.f14292c || this.f14293d != c0827t0.f14293d || this.f14294e != c0827t0.f14294e || this.f14295f != c0827t0.f14295f) {
            return false;
        }
        String str2 = Build.MANUFACTURER;
        if (!str2.equals(str2)) {
            return false;
        }
        String str3 = Build.PRODUCT;
        return str3.equals(str3);
    }

    public final int hashCode() {
        int hashCode = (((((this.f14290a ^ 1000003) * 1000003) ^ Build.MODEL.hashCode()) * 1000003) ^ this.f14291b) * 1000003;
        long j10 = this.f14292c;
        int i10 = (hashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f14293d;
        return ((((((((i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ (this.f14294e ? 1231 : 1237)) * 1000003) ^ this.f14295f) * 1000003) ^ Build.MANUFACTURER.hashCode()) * 1000003) ^ Build.PRODUCT.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DeviceData{arch=");
        sb2.append(this.f14290a);
        sb2.append(", model=");
        sb2.append(Build.MODEL);
        sb2.append(", availableProcessors=");
        sb2.append(this.f14291b);
        sb2.append(", totalRam=");
        sb2.append(this.f14292c);
        sb2.append(", diskSpace=");
        sb2.append(this.f14293d);
        sb2.append(", isEmulator=");
        sb2.append(this.f14294e);
        sb2.append(", state=");
        sb2.append(this.f14295f);
        sb2.append(", manufacturer=");
        sb2.append(Build.MANUFACTURER);
        sb2.append(", modelClass=");
        return A.B.q(sb2, Build.PRODUCT, "}");
    }
}
