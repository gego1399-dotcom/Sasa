package androidx.lifecycle;

import android.app.Activity;
import androidx.lifecycle.T;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class S {
    public static void a(Activity activity) {
        Intrinsics.d(activity, "activity");
        activity.registerActivityLifecycleCallbacks(new T.a());
    }
}
