package com.shakebugs.shake.internal;

import android.app.Activity;
import android.app.Application;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class j7 extends t3 {

    /* renamed from: a, reason: collision with root package name */
    private final Application f40735a;

    /* renamed from: b, reason: collision with root package name */
    private final h7 f40736b;

    /* renamed from: c, reason: collision with root package name */
    private final ArrayList f40737c;

    /* renamed from: d, reason: collision with root package name */
    private final Activity.ScreenCaptureCallback f40738d;

    public j7(Application application, h7 screenshotEventHandler) {
        Intrinsics.d(application, "application");
        Intrinsics.d(screenshotEventHandler, "screenshotEventHandler");
        this.f40735a = application;
        this.f40736b = screenshotEventHandler;
        this.f40737c = new ArrayList();
        this.f40738d = new Activity.ScreenCaptureCallback() { // from class: com.shakebugs.shake.internal.R0
            @Override // android.app.Activity.ScreenCaptureCallback
            public final void onScreenCaptured() {
                j7.a(j7.this);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(j7 this$0) {
        Intrinsics.d(this$0, "this$0");
        this$0.f40736b.a();
    }

    public final void c() {
        this.f40735a.registerActivityLifecycleCallbacks(this);
    }

    @Override // com.shakebugs.shake.internal.t3, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Intrinsics.d(activity, "activity");
        super.onActivityPaused(activity);
        if (oa.d(activity) || !a(activity)) {
            return;
        }
        activity.unregisterScreenCaptureCallback(this.f40738d);
        CollectionsKt.k0(this.f40737c, new D(7, activity));
    }

    @Override // com.shakebugs.shake.internal.t3, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Intrinsics.d(activity, "activity");
        super.onActivityResumed(activity);
        if (oa.d(activity) || a(activity)) {
            return;
        }
        activity.registerScreenCaptureCallback(activity.getMainExecutor(), this.f40738d);
        this.f40737c.add(new WeakReference(activity));
    }

    private final boolean a(Activity activity) {
        ArrayList arrayList = this.f40737c;
        if (arrayList != null && arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((WeakReference) it.next()).get(), activity)) {
                return true;
            }
        }
        return false;
    }
}
