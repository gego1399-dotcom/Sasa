package androidx.lifecycle;

import android.app.Activity;
import androidx.lifecycle.N;

/* loaded from: classes.dex */
public abstract class M {
    public static final void a(Activity activity, N.a aVar) {
        activity.registerActivityLifecycleCallbacks(aVar);
    }
}
