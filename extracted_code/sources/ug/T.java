package ug;

import android.util.Log;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class T {

    /* renamed from: a, reason: collision with root package name */
    public static EnumC4941m f55596a = EnumC4941m.f55708c;

    /* renamed from: b, reason: collision with root package name */
    public static final SimpleDateFormat f55597b = new SimpleDateFormat("HH:mm:ss.SSS", Locale.US);

    public static boolean a(EnumC4941m enumC4941m) {
        return f55596a != EnumC4941m.f55708c && enumC4941m.ordinal() <= f55596a.ordinal();
    }

    public static void b(String message) {
        Intrinsics.d(message, "message");
        if (a(EnumC4941m.f55710e)) {
            f(message);
        }
    }

    public static void c(String message) {
        Intrinsics.d(message, "message");
        if (a(EnumC4941m.f55709d)) {
            Log.e("UniversalBle", f(message));
        }
    }

    public static void d(String message) {
        Intrinsics.d(message, "message");
        if (a(EnumC4941m.f55711f)) {
            f(message);
        }
    }

    public static void e(EnumC4941m enumC4941m) {
        f55596a = enumC4941m;
    }

    public static String f(String str) {
        return "[" + f55597b.format(new Date()) + "] " + str;
    }
}
