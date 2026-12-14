package V3;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class O {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f16607a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f16608b;

    /* renamed from: c, reason: collision with root package name */
    public final int f16609c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f16610d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f16611e;

    /* renamed from: f, reason: collision with root package name */
    public final int f16612f;

    /* renamed from: g, reason: collision with root package name */
    public final int f16613g;

    public O(boolean z5, boolean z6, int i10, boolean z10, boolean z11, int i11, int i12) {
        this.f16607a = z5;
        this.f16608b = z6;
        this.f16609c = i10;
        this.f16610d = z10;
        this.f16611e = z11;
        this.f16612f = i11;
        this.f16613g = i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof O)) {
            return false;
        }
        O o3 = (O) obj;
        return this.f16607a == o3.f16607a && this.f16608b == o3.f16608b && this.f16609c == o3.f16609c && Intrinsics.areEqual(null, null) && Intrinsics.areEqual(null, null) && Intrinsics.areEqual(null, null) && this.f16610d == o3.f16610d && this.f16611e == o3.f16611e && this.f16612f == o3.f16612f && this.f16613g == o3.f16613g;
    }

    public final int hashCode() {
        return ((((((((((((((((this.f16607a ? 1 : 0) * 31) + (this.f16608b ? 1 : 0)) * 31) + this.f16609c) * 923521) + (this.f16610d ? 1 : 0)) * 31) + (this.f16611e ? 1 : 0)) * 31) + this.f16612f) * 31) + this.f16613g) * 31) - 1) * 31) - 1;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(O.class.getSimpleName());
        sb2.append("(");
        if (this.f16607a) {
            sb2.append("launchSingleTop ");
        }
        if (this.f16608b) {
            sb2.append("restoreState ");
        }
        int i10 = this.f16613g;
        int i11 = this.f16612f;
        if (i11 != -1 || i10 != -1) {
            sb2.append("anim(enterAnim=0x");
            sb2.append(Integer.toHexString(i11));
            sb2.append(" exitAnim=0x");
            sb2.append(Integer.toHexString(i10));
            sb2.append(" popEnterAnim=0x");
            sb2.append(Integer.toHexString(-1));
            sb2.append(" popExitAnim=0x");
            sb2.append(Integer.toHexString(-1));
            sb2.append(")");
        }
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "sb.toString()");
        return sb3;
    }
}
