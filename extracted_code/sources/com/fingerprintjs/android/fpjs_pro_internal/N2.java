package com.fingerprintjs.android.fpjs_pro_internal;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\b\u0080\b\u0018\u00002\u00020\u0001"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/N2;", ""}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class N2 {

    /* renamed from: k, reason: collision with root package name */
    public static int f27291k;

    /* renamed from: l, reason: collision with root package name */
    public static int f27292l;

    /* renamed from: a, reason: collision with root package name */
    public volatile String f27293a;

    /* renamed from: b, reason: collision with root package name */
    public volatile String f27294b;

    /* renamed from: c, reason: collision with root package name */
    public volatile Integer f27295c;

    /* renamed from: d, reason: collision with root package name */
    public volatile int f27296d;

    /* renamed from: e, reason: collision with root package name */
    public volatile Long f27297e;

    /* renamed from: f, reason: collision with root package name */
    public volatile Long f27298f;

    /* renamed from: g, reason: collision with root package name */
    public volatile Long f27299g;

    /* renamed from: h, reason: collision with root package name */
    public volatile Long f27300h;

    /* renamed from: i, reason: collision with root package name */
    public volatile Long f27301i;

    /* renamed from: j, reason: collision with root package name */
    public volatile Long f27302j;

    public N2(String str, String str2, Integer num, int i10, Long l10, Long l11, Long l12, Long l13, Long l14, Long l15, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        str = (i11 & 1) != 0 ? null : str;
        str2 = (i11 & 2) != 0 ? null : str2;
        num = (i11 & 4) != 0 ? null : num;
        i10 = (i11 & 8) != 0 ? 0 : i10;
        l10 = (i11 & 16) != 0 ? null : l10;
        l11 = (i11 & 32) != 0 ? null : l11;
        l12 = (i11 & 64) != 0 ? null : l12;
        l13 = (i11 & 128) != 0 ? null : l13;
        l14 = (i11 & 256) != 0 ? null : l14;
        l15 = (i11 & 512) != 0 ? null : l15;
        this.f27293a = str;
        this.f27294b = str2;
        this.f27295c = num;
        this.f27296d = i10;
        this.f27297e = l10;
        this.f27298f = l11;
        this.f27299g = l12;
        this.f27300h = l13;
        this.f27301i = l14;
        this.f27302j = l15;
    }

    public static int a() {
        int i10 = f27291k;
        int i11 = i10 % 8977803;
        f27291k = i10 + 1;
        if (i11 != 0) {
            return f27292l;
        }
        int a2 = Rh.C.a(1651540146);
        f27292l = a2;
        return a2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N2)) {
            return false;
        }
        N2 n22 = (N2) obj;
        return Intrinsics.areEqual(this.f27293a, n22.f27293a) && Intrinsics.areEqual(this.f27294b, n22.f27294b) && Intrinsics.areEqual(this.f27295c, n22.f27295c) && this.f27296d == n22.f27296d && Intrinsics.areEqual(this.f27297e, n22.f27297e) && Intrinsics.areEqual(this.f27298f, n22.f27298f) && Intrinsics.areEqual(this.f27299g, n22.f27299g) && Intrinsics.areEqual(this.f27300h, n22.f27300h) && Intrinsics.areEqual(this.f27301i, n22.f27301i) && Intrinsics.areEqual(this.f27302j, n22.f27302j);
    }

    public final int hashCode() {
        return ((((((((((A.B.e(this.f27296d, (((((this.f27293a == null ? 0 : this.f27293a.hashCode()) * 31) + (this.f27294b == null ? 0 : this.f27294b.hashCode())) * 31) + (this.f27295c == null ? 0 : this.f27295c.hashCode())) * 31, 31) + (this.f27297e == null ? 0 : this.f27297e.hashCode())) * 31) + (this.f27298f == null ? 0 : this.f27298f.hashCode())) * 31) + (this.f27299g == null ? 0 : this.f27299g.hashCode())) * 31) + (this.f27300h == null ? 0 : this.f27300h.hashCode())) * 31) + (this.f27301i == null ? 0 : this.f27301i.hashCode())) * 31) + (this.f27302j != null ? this.f27302j.hashCode() : 0);
    }

    public final String toString() {
        return "";
    }

    public N2() {
        this(null, null, null, 0, null, null, null, null, null, null, 1023, null);
    }
}
