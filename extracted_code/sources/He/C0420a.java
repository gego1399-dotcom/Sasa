package He;

import android.os.Build;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: He.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0420a {

    /* renamed from: a, reason: collision with root package name */
    public final String f6384a;

    /* renamed from: b, reason: collision with root package name */
    public final String f6385b;

    /* renamed from: c, reason: collision with root package name */
    public final String f6386c;

    /* renamed from: d, reason: collision with root package name */
    public final F f6387d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f6388e;

    public C0420a(String packageName, String versionName, String appBuildVersion, F f6, ArrayList arrayList) {
        String deviceManufacturer = Build.MANUFACTURER;
        Intrinsics.d(packageName, "packageName");
        Intrinsics.d(versionName, "versionName");
        Intrinsics.d(appBuildVersion, "appBuildVersion");
        Intrinsics.d(deviceManufacturer, "deviceManufacturer");
        this.f6384a = packageName;
        this.f6385b = versionName;
        this.f6386c = appBuildVersion;
        this.f6387d = f6;
        this.f6388e = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0420a)) {
            return false;
        }
        C0420a c0420a = (C0420a) obj;
        if (!Intrinsics.areEqual(this.f6384a, c0420a.f6384a) || !Intrinsics.areEqual(this.f6385b, c0420a.f6385b) || !Intrinsics.areEqual(this.f6386c, c0420a.f6386c)) {
            return false;
        }
        String str = Build.MANUFACTURER;
        return Intrinsics.areEqual(str, str) && Intrinsics.areEqual(this.f6387d, c0420a.f6387d) && Intrinsics.areEqual(this.f6388e, c0420a.f6388e);
    }

    public final int hashCode() {
        return this.f6388e.hashCode() + ((this.f6387d.hashCode() + Rh.C.e(Rh.C.e(Rh.C.e(this.f6384a.hashCode() * 31, 31, this.f6385b), 31, this.f6386c), 31, Build.MANUFACTURER)) * 31);
    }

    public final String toString() {
        return "AndroidApplicationInfo(packageName=" + this.f6384a + ", versionName=" + this.f6385b + ", appBuildVersion=" + this.f6386c + ", deviceManufacturer=" + Build.MANUFACTURER + ", currentProcessDetails=" + this.f6387d + ", appProcessDetails=" + this.f6388e + ')';
    }
}
