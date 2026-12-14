package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Y6 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f30093a;

    /* renamed from: b, reason: collision with root package name */
    public final List f30094b;

    /* renamed from: c, reason: collision with root package name */
    public final V f30095c;

    /* renamed from: d, reason: collision with root package name */
    public final String f30096d;

    /* renamed from: e, reason: collision with root package name */
    public final String f30097e;

    /* renamed from: f, reason: collision with root package name */
    public final List f30098f;

    /* renamed from: g, reason: collision with root package name */
    public final List f30099g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f30100h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f30101i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f30102j;

    /* renamed from: k, reason: collision with root package name */
    public final C2151d6 f30103k;

    public Y6(boolean z5, hd.J enabledBackings, V secret, String dirPath, String gmsCoreDirPath, hd.J includeStaticConfigPackages, hd.J excludeStaticConfigPackages, boolean z6, boolean z10, boolean z11, C2151d6 clientFlags) {
        Intrinsics.d(enabledBackings, "enabledBackings");
        Intrinsics.d(secret, "secret");
        Intrinsics.d(dirPath, "dirPath");
        Intrinsics.d(gmsCoreDirPath, "gmsCoreDirPath");
        Intrinsics.d(includeStaticConfigPackages, "includeStaticConfigPackages");
        Intrinsics.d(excludeStaticConfigPackages, "excludeStaticConfigPackages");
        Intrinsics.d(clientFlags, "clientFlags");
        this.f30093a = z5;
        this.f30094b = enabledBackings;
        this.f30095c = secret;
        this.f30096d = dirPath;
        this.f30097e = gmsCoreDirPath;
        this.f30098f = includeStaticConfigPackages;
        this.f30099g = excludeStaticConfigPackages;
        this.f30100h = z6;
        this.f30101i = z10;
        this.f30102j = z11;
        this.f30103k = clientFlags;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Y6)) {
            return false;
        }
        Y6 y6 = (Y6) obj;
        return this.f30093a == y6.f30093a && Intrinsics.areEqual(this.f30094b, y6.f30094b) && Intrinsics.areEqual(this.f30095c, y6.f30095c) && Intrinsics.areEqual(this.f30096d, y6.f30096d) && Intrinsics.areEqual(this.f30097e, y6.f30097e) && Intrinsics.areEqual(this.f30098f, y6.f30098f) && Intrinsics.areEqual(this.f30099g, y6.f30099g) && this.f30100h == y6.f30100h && this.f30101i == y6.f30101i && this.f30102j == y6.f30102j && Intrinsics.areEqual(this.f30103k, y6.f30103k);
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f30093a), this.f30094b, this.f30095c, this.f30096d, this.f30097e, this.f30098f, this.f30099g, Boolean.valueOf(this.f30100h), Boolean.valueOf(this.f30101i), Boolean.valueOf(this.f30102j));
    }

    public final String toString() {
        boolean z5 = this.f30093a;
        int length = String.valueOf(z5).length();
        List list = this.f30094b;
        int length2 = String.valueOf(list).length();
        V v10 = this.f30095c;
        int length3 = String.valueOf(v10).length();
        String str = this.f30096d;
        int length4 = String.valueOf(str).length();
        String str2 = this.f30097e;
        int length5 = String.valueOf(str2).length();
        List list2 = this.f30098f;
        int length6 = String.valueOf(list2).length();
        List list3 = this.f30099g;
        int length7 = String.valueOf(list3).length();
        boolean z6 = this.f30100h;
        int length8 = String.valueOf(z6).length();
        boolean z10 = this.f30101i;
        int length9 = String.valueOf(z10).length();
        boolean z11 = this.f30102j;
        int length10 = String.valueOf(z11).length();
        C2151d6 c2151d6 = this.f30103k;
        StringBuilder sb2 = new StringBuilder(length + 59 + length2 + 9 + length3 + 10 + length4 + 17 + length5 + 30 + length6 + 30 + length7 + 24 + length8 + 26 + length9 + 20 + length10 + 14 + String.valueOf(c2151d6).length() + 1);
        sb2.append("SharedStorageInfo(shouldUseSharedStorage=");
        sb2.append(z5);
        sb2.append(", enabledBackings=");
        sb2.append(list);
        sb2.append(", secret=");
        sb2.append(v10);
        sb2.append(", dirPath=");
        sb2.append(str);
        sb2.append(", gmsCoreDirPath=");
        sb2.append(str2);
        sb2.append(", includeStaticConfigPackages=");
        sb2.append(list2);
        sb2.append(", excludeStaticConfigPackages=");
        sb2.append(list3);
        sb2.append(", hasStorageInfoFromGms=");
        sb2.append(z6);
        sb2.append(", allowEmptySnapshotToken=");
        sb2.append(z10);
        sb2.append(", enableCommitV2Api=");
        sb2.append(z11);
        sb2.append(", clientFlags=");
        sb2.append(c2151d6);
        sb2.append(")");
        return sb2.toString();
    }
}
