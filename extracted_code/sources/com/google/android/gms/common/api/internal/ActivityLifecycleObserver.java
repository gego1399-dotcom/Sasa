package com.google.android.gms.common.api.internal;

import android.app.Activity;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public abstract class ActivityLifecycleObserver {
    public static final ActivityLifecycleObserver of(Activity activity) {
        C2031c c2031c;
        synchronized (activity) {
            try {
                LifecycleFragment fragment = LifecycleCallback.getFragment(activity);
                c2031c = (C2031c) fragment.getCallbackOrNull("LifecycleObserverOnStop", C2031c.class);
                if (c2031c == null) {
                    c2031c = new C2031c(fragment);
                    c2031c.f28877a = new ArrayList();
                    c2031c.mLifecycleFragment.addCallback("LifecycleObserverOnStop", c2031c);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return new C2036h(c2031c);
    }

    public abstract ActivityLifecycleObserver onStopCallOnce(Runnable runnable);
}
