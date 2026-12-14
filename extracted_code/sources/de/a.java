package De;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.firebase.DataCollectionDefaultChange;
import we.C5106a;
import we.InterfaceC5108c;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final Context f3546a;

    /* renamed from: b, reason: collision with root package name */
    public final SharedPreferences f3547b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC5108c f3548c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f3549d;

    public a(Context context, String str, InterfaceC5108c interfaceC5108c) {
        Context createDeviceProtectedStorageContext = context.createDeviceProtectedStorageContext();
        this.f3546a = createDeviceProtectedStorageContext;
        SharedPreferences sharedPreferences = createDeviceProtectedStorageContext.getSharedPreferences("com.google.firebase.common.prefs:" + str, 0);
        this.f3547b = sharedPreferences;
        this.f3548c = interfaceC5108c;
        this.f3549d = sharedPreferences.contains("firebase_data_collection_default_enabled") ? sharedPreferences.getBoolean("firebase_data_collection_default_enabled", true) : a();
    }

    public final boolean a() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        Context context = this.f3546a;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_data_collection_default_enabled")) {
                return true;
            }
            return applicationInfo.metaData.getBoolean("firebase_data_collection_default_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
            return true;
        }
    }

    public final synchronized void b(boolean z5) {
        if (this.f3549d != z5) {
            this.f3549d = z5;
            this.f3548c.a(new C5106a(new DataCollectionDefaultChange(z5)));
        }
    }
}
