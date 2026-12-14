package L;

import android.os.Build;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public abstract class N {

    /* renamed from: a, reason: collision with root package name */
    public static final M f9439a;

    static {
        String lowerCase = Build.FINGERPRINT.toLowerCase(Locale.ROOT);
        Intrinsics.c(lowerCase, "toLowerCase(...)");
        f9439a = Intrinsics.areEqual(lowerCase, "robolectric") ? new M() : null;
    }
}
