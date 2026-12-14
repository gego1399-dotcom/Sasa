package He;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import com.google.firebase.FirebaseApp;
import kotlin.jvm.internal.Intrinsics;
import nc.J0;

/* loaded from: classes.dex */
public final class Q {

    /* renamed from: a, reason: collision with root package name */
    public static final Q f6351a = new Q();

    /* renamed from: b, reason: collision with root package name */
    public static final J0 f6352b;

    static {
        ue.d dVar = new ue.d();
        dVar.a(P.class, C0426g.f6440a);
        dVar.a(Y.class, C0427h.f6445a);
        dVar.a(C0430k.class, C0424e.f6417a);
        dVar.a(C0421b.class, C0423d.f6407a);
        dVar.a(C0420a.class, C0422c.f6397a);
        dVar.a(F.class, C0425f.f6424a);
        dVar.f55487d = true;
        f6352b = new J0(13, dVar);
    }

    public static C0421b a(FirebaseApp firebaseApp) {
        firebaseApp.a();
        Context context = firebaseApp.f32990a;
        Intrinsics.c(context, "getApplicationContext(...)");
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String valueOf = Build.VERSION.SDK_INT >= 28 ? String.valueOf(packageInfo.getLongVersionCode()) : String.valueOf(packageInfo.versionCode);
        firebaseApp.a();
        String str = firebaseApp.f32992c.f33001b;
        Intrinsics.c(str, "getApplicationId(...)");
        String MODEL = Build.MODEL;
        Intrinsics.c(MODEL, "MODEL");
        String RELEASE = Build.VERSION.RELEASE;
        Intrinsics.c(RELEASE, "RELEASE");
        EnumC0444z enumC0444z = EnumC0444z.f6504b;
        Intrinsics.checkNotNull(packageName);
        String str2 = packageInfo.versionName;
        String str3 = str2 == null ? valueOf : str2;
        String MANUFACTURER = Build.MANUFACTURER;
        Intrinsics.c(MANUFACTURER, "MANUFACTURER");
        firebaseApp.a();
        F b7 = G.b(context);
        firebaseApp.a();
        return new C0421b(str, new C0420a(packageName, str3, valueOf, b7, G.a(context)));
    }
}
