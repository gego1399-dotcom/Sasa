package dh;

import A.B;
import Rh.C;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f42618a;

    /* renamed from: b, reason: collision with root package name */
    public final String f42619b;

    /* renamed from: c, reason: collision with root package name */
    public final String f42620c;

    /* renamed from: d, reason: collision with root package name */
    public final String f42621d;

    /* renamed from: e, reason: collision with root package name */
    public final int f42622e;

    /* renamed from: f, reason: collision with root package name */
    public final int f42623f;

    /* renamed from: g, reason: collision with root package name */
    public final int f42624g;

    /* renamed from: h, reason: collision with root package name */
    public final int f42625h;

    /* renamed from: i, reason: collision with root package name */
    public final long f42626i;

    /* renamed from: j, reason: collision with root package name */
    public final String f42627j;

    public c(String name, String manufacturer, String socModel, String socManufacturer, int i10, int i11, int i12, int i13, long j10, String str) {
        Intrinsics.d(name, "name");
        Intrinsics.d(manufacturer, "manufacturer");
        Intrinsics.d(socModel, "socModel");
        Intrinsics.d(socManufacturer, "socManufacturer");
        this.f42618a = name;
        this.f42619b = manufacturer;
        this.f42620c = socModel;
        this.f42621d = socManufacturer;
        this.f42622e = i10;
        this.f42623f = i11;
        this.f42624g = i12;
        this.f42625h = i13;
        this.f42626i = j10;
        this.f42627j = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.areEqual(this.f42618a, cVar.f42618a) && Intrinsics.areEqual(this.f42619b, cVar.f42619b) && Intrinsics.areEqual(this.f42620c, cVar.f42620c) && Intrinsics.areEqual(this.f42621d, cVar.f42621d) && this.f42622e == cVar.f42622e && this.f42623f == cVar.f42623f && this.f42624g == cVar.f42624g && this.f42625h == cVar.f42625h && this.f42626i == cVar.f42626i && Intrinsics.areEqual(this.f42627j, cVar.f42627j);
    }

    public final int hashCode() {
        int f6 = B.f(B.e(this.f42625h, B.e(this.f42624g, B.e(this.f42623f, B.e(this.f42622e, C.e(C.e(C.e(this.f42618a.hashCode() * 31, 31, this.f42619b), 31, this.f42620c), 31, this.f42621d), 31), 31), 31), 31), 31, this.f42626i);
        String str = this.f42627j;
        return f6 + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder p10 = j0.f.p("DeviceMetaData(name=", this.f42618a, ", manufacturer=", this.f42619b, ", socModel=");
        B.z(p10, this.f42620c, ", socManufacturer=", this.f42621d, ", osVersion=");
        B.w(p10, this.f42622e, ", cpuCore=", this.f42623f, ", maxCpuFreq=");
        B.w(p10, this.f42624g, ", memoryClass=", this.f42625h, ", ramSize=");
        p10.append(this.f42626i);
        p10.append(", deviceIdentifier=");
        p10.append(this.f42627j);
        p10.append(")");
        return p10.toString();
    }
}
