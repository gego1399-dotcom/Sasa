package He;

import android.os.Build;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: He.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0421b {

    /* renamed from: a, reason: collision with root package name */
    public final String f6392a;

    /* renamed from: b, reason: collision with root package name */
    public final C0420a f6393b;

    public C0421b(String appId, C0420a c0420a) {
        String deviceModel = Build.MODEL;
        String osVersion = Build.VERSION.RELEASE;
        EnumC0444z enumC0444z = EnumC0444z.f6504b;
        Intrinsics.d(appId, "appId");
        Intrinsics.d(deviceModel, "deviceModel");
        Intrinsics.d(osVersion, "osVersion");
        this.f6392a = appId;
        this.f6393b = c0420a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0421b)) {
            return false;
        }
        C0421b c0421b = (C0421b) obj;
        if (!Intrinsics.areEqual(this.f6392a, c0421b.f6392a)) {
            return false;
        }
        String str = Build.MODEL;
        if (!Intrinsics.areEqual(str, str) || !Intrinsics.areEqual("3.0.5", "3.0.5")) {
            return false;
        }
        String str2 = Build.VERSION.RELEASE;
        if (!Intrinsics.areEqual(str2, str2)) {
            return false;
        }
        EnumC0444z enumC0444z = EnumC0444z.f6504b;
        return Intrinsics.areEqual(this.f6393b, c0421b.f6393b);
    }

    public final int hashCode() {
        return this.f6393b.hashCode() + ((EnumC0444z.f6504b.hashCode() + Rh.C.e((((Build.MODEL.hashCode() + (this.f6392a.hashCode() * 31)) * 31) + 48517564) * 31, 31, Build.VERSION.RELEASE)) * 31);
    }

    public final String toString() {
        return "ApplicationInfo(appId=" + this.f6392a + ", deviceModel=" + Build.MODEL + ", sessionSdkVersion=3.0.5, osVersion=" + Build.VERSION.RELEASE + ", logEnvironment=" + EnumC0444z.f6504b + ", androidAppInfo=" + this.f6393b + ')';
    }
}
