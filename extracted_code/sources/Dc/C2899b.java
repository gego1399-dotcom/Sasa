package dc;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.recaptcha.internal.I7;

/* renamed from: dc.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2899b extends AbstractC2903d {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f42052c = 1;

    /* renamed from: d, reason: collision with root package name */
    public final Object f42053d;

    public C2899b(C2907f c2907f) {
        super(c2907f);
        this.f42053d = new x1();
    }

    @Override // dc.AbstractC2903d
    public final void c3() {
        String packageName;
        switch (this.f42052c) {
            case 0:
                ((C2921m) this.f42053d).b3();
                return;
            default:
                wb.i T22 = T2();
                if (((x1) T22.f56996b) == null) {
                    synchronized (T22) {
                        try {
                        } catch (PackageManager.NameNotFoundException unused) {
                            String valueOf = String.valueOf(packageName);
                            Log.e("GAv4", valueOf.length() != 0 ? "Error retrieving package info: appName set to ".concat(valueOf) : new String("Error retrieving package info: appName set to "));
                        } finally {
                        }
                        if (((x1) T22.f56996b) == null) {
                            x1 x1Var = new x1();
                            PackageManager packageManager = ((Context) T22.f56995a).getPackageManager();
                            packageName = ((Context) T22.f56995a).getPackageName();
                            x1Var.f42297c = packageName;
                            x1Var.f42298d = packageManager.getInstallerPackageName(packageName);
                            String str = null;
                            PackageInfo packageInfo = packageManager.getPackageInfo(((Context) T22.f56995a).getPackageName(), 0);
                            if (packageInfo != null) {
                                CharSequence applicationLabel = packageManager.getApplicationLabel(packageInfo.applicationInfo);
                                if (!TextUtils.isEmpty(applicationLabel)) {
                                    packageName = applicationLabel.toString();
                                }
                                str = packageInfo.versionName;
                            }
                            x1Var.f42295a = packageName;
                            x1Var.f42296b = str;
                            T22.f56996b = x1Var;
                        }
                    }
                }
                ((x1) T22.f56996b).b((x1) this.f42053d);
                C2884C c2884c = (C2884C) ((C2907f) this.f1059a).f42084i;
                C2907f.a(c2884c);
                c2884c.d3();
                String str2 = c2884c.f41896d;
                if (str2 != null) {
                    ((x1) this.f42053d).f42295a = str2;
                }
                c2884c.d3();
                String str3 = c2884c.f41895c;
                if (str3 != null) {
                    ((x1) this.f42053d).f42296b = str3;
                    return;
                }
                return;
        }
    }

    public void e3() {
        wb.i.b();
        C2921m c2921m = (C2921m) this.f42053d;
        c2921m.getClass();
        wb.i.b();
        c2921m.f42170l = ((Clock) ((C2907f) c2921m.f1059a).f42078c).currentTimeMillis();
    }

    public C2899b(C2907f c2907f, I7 i72) {
        super(c2907f);
        Preconditions.checkNotNull(i72);
        this.f42053d = new C2921m(c2907f, i72);
    }
}
