package Ib;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.common.wrappers.Wrappers;

/* loaded from: classes.dex */
public abstract class q {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f7776a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static boolean f7777b;

    /* renamed from: c, reason: collision with root package name */
    public static String f7778c;

    /* renamed from: d, reason: collision with root package name */
    public static int f7779d;

    public static void a(Context context) {
        Bundle bundle;
        synchronized (f7776a) {
            try {
                if (f7777b) {
                    return;
                }
                f7777b = true;
                try {
                    bundle = Wrappers.packageManager(context).getApplicationInfo(context.getPackageName(), 128).metaData;
                } catch (PackageManager.NameNotFoundException e10) {
                    Log.wtf("MetadataValueReader", "This should never happen.", e10);
                }
                if (bundle == null) {
                    return;
                }
                f7778c = bundle.getString("com.google.app.id");
                f7779d = bundle.getInt("com.google.android.gms.version");
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
