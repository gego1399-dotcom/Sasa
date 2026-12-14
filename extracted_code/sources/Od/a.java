package Od;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f11284a;

    /* renamed from: b, reason: collision with root package name */
    public final String f11285b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f11286c;

    /* renamed from: d, reason: collision with root package name */
    public final String f11287d;

    /* renamed from: e, reason: collision with root package name */
    public final String f11288e;

    /* renamed from: f, reason: collision with root package name */
    public final String f11289f;

    /* renamed from: g, reason: collision with root package name */
    public final String f11290g;

    /* renamed from: h, reason: collision with root package name */
    public final Ae.d f11291h;

    public a(String str, String str2, ArrayList arrayList, String str3, String str4, String str5, String str6, Ae.d dVar) {
        this.f11284a = str;
        this.f11285b = str2;
        this.f11286c = arrayList;
        this.f11287d = str3;
        this.f11288e = str4;
        this.f11289f = str5;
        this.f11290g = str6;
        this.f11291h = dVar;
    }

    public static a a(Context context, v vVar, String str, String str2, ArrayList arrayList, Ae.d dVar) {
        String packageName = context.getPackageName();
        String d7 = vVar.d();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String l10 = Build.VERSION.SDK_INT >= 28 ? Long.toString(packageInfo.getLongVersionCode()) : Integer.toString(packageInfo.versionCode);
        String str3 = packageInfo.versionName;
        if (str3 == null) {
            str3 = "0.0";
        }
        return new a(str, str2, arrayList, d7, packageName, l10, str3, dVar);
    }
}
