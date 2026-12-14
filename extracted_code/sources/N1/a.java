package N1;

import D0.j;
import android.os.Build;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f10482a = 0;

    static {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30) {
            j.b(30);
        }
        if (i10 >= 30) {
            j.b(31);
        }
        if (i10 >= 30) {
            j.b(33);
        }
        if (i10 >= 30) {
            j.b(1000000);
        }
    }

    public static final boolean a() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 35) {
            return true;
        }
        if (i10 >= 34) {
            String CODENAME = Build.VERSION.CODENAME;
            Intrinsics.c(CODENAME, "CODENAME");
            if (!Intrinsics.areEqual("REL", CODENAME)) {
                Locale locale = Locale.ROOT;
                String upperCase = CODENAME.toUpperCase(locale);
                Intrinsics.c(upperCase, "toUpperCase(...)");
                Integer num = Intrinsics.areEqual(upperCase, "BAKLAVA") ? r1 : null;
                String upperCase2 = "VanillaIceCream".toUpperCase(locale);
                Intrinsics.c(upperCase2, "toUpperCase(...)");
                r1 = Intrinsics.areEqual(upperCase2, "BAKLAVA") ? 0 : null;
                if (num == null || r1 == null) {
                    if (num == null && r1 == null) {
                        String upperCase3 = CODENAME.toUpperCase(locale);
                        Intrinsics.c(upperCase3, "toUpperCase(...)");
                        String upperCase4 = "VanillaIceCream".toUpperCase(locale);
                        Intrinsics.c(upperCase4, "toUpperCase(...)");
                        if (upperCase3.compareTo(upperCase4) >= 0) {
                            return true;
                        }
                    } else if (num != null) {
                        return true;
                    }
                } else if (num.intValue() >= r1.intValue()) {
                    return true;
                }
            }
        }
        return false;
    }
}
