package nc;

import com.google.android.gms.common.wrappers.PackageManagerWrapper;
import com.google.android.gms.common.wrappers.Wrappers;

/* renamed from: nc.a0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4366a0 {

    /* renamed from: a, reason: collision with root package name */
    public final C4390i0 f52567a;

    public C4366a0(E1 e12) {
        this.f52567a = e12.m;
    }

    public final boolean a() {
        C4390i0 c4390i0 = this.f52567a;
        try {
            PackageManagerWrapper packageManager = Wrappers.packageManager(c4390i0.f52668b);
            if (packageManager != null) {
                return packageManager.getPackageInfo("com.android.vending", 128).versionCode >= 80837300;
            }
            S s6 = c4390i0.f52673g;
            C4390i0.m(s6);
            s6.f52434o.b("Failed to get PackageManager for Install Referrer Play Store compatibility check");
            return false;
        } catch (Exception e10) {
            S s10 = c4390i0.f52673g;
            C4390i0.m(s10);
            s10.f52434o.c(e10, "Failed to retrieve Play Store version for Install Referrer");
            return false;
        }
    }
}
