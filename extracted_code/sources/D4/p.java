package D4;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import java.util.HashSet;

/* loaded from: classes3.dex */
public final class p {

    /* renamed from: d, reason: collision with root package name */
    public static final HashSet f3319d = new HashSet();

    /* renamed from: a, reason: collision with root package name */
    public final String f3320a;

    /* renamed from: b, reason: collision with root package name */
    public final String f3321b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f3322c;

    public p(String str, String str2, int i10) {
        this.f3322c = i10;
        this.f3320a = str;
        this.f3321b = str2;
        f3319d.add(this);
    }

    public final boolean a(Context context) {
        if (!b()) {
            PackageInfo d7 = C4.x.d(context);
            Bundle bundle = null;
            if (d7 != null) {
                ComponentName componentName = new ComponentName(d7.packageName, "org.chromium.android_webview.services.StartupFeatureMetadataHolder");
                try {
                    if (Build.VERSION.SDK_INT >= 33) {
                        bundle = AbstractC0258f.f(context.getPackageManager(), componentName, AbstractC0258f.l()).metaData;
                    } else {
                        bundle = context.getPackageManager().getServiceInfo(componentName, 640).metaData;
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                }
            }
            if (!(bundle == null ? false : bundle.containsKey(this.f3321b))) {
                return false;
            }
        }
        return true;
    }

    public final boolean b() {
        switch (this.f3322c) {
            case 0:
                break;
            default:
                if (Build.VERSION.SDK_INT >= 28) {
                }
                break;
        }
        return false;
    }
}
