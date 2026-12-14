package Q8;

import android.os.Build;
import com.checkout.components.interfaces.localisation.Locale;
import j0.f;

/* loaded from: classes3.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final Locale.En f12792a = Locale.En.INSTANCE;

    /* renamed from: b, reason: collision with root package name */
    public static final String f12793b;

    static {
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        String str3 = Build.VERSION.RELEASE;
        int i10 = Build.VERSION.SDK_INT;
        StringBuilder p10 = f.p("checkout-sdk-components-android/2.7.0 (", str, " ", str2, "; Android ");
        p10.append(str3);
        p10.append("; API ");
        p10.append(i10);
        p10.append(")");
        f12793b = p10.toString();
    }
}
