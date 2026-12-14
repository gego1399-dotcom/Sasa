package androidx.lifecycle;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class N extends AbstractC1335i {
    final /* synthetic */ ProcessLifecycleOwner this$0;

    public static final class a extends AbstractC1335i {
        final /* synthetic */ ProcessLifecycleOwner this$0;

        public a(ProcessLifecycleOwner processLifecycleOwner) {
            this.this$0 = processLifecycleOwner;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            Intrinsics.d(activity, "activity");
            this.this$0.a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            Intrinsics.d(activity, "activity");
            ProcessLifecycleOwner processLifecycleOwner = this.this$0;
            int i10 = processLifecycleOwner.f21679a + 1;
            processLifecycleOwner.f21679a = i10;
            if (i10 == 1 && processLifecycleOwner.f21682d) {
                processLifecycleOwner.f21684f.f(EnumC1342p.ON_START);
                processLifecycleOwner.f21682d = false;
            }
        }
    }

    public N(ProcessLifecycleOwner processLifecycleOwner) {
        this.this$0 = processLifecycleOwner;
    }

    @Override // androidx.lifecycle.AbstractC1335i, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.d(activity, "activity");
        if (Build.VERSION.SDK_INT < 29) {
            int i10 = T.f21687b;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            Intrinsics.b(findFragmentByTag, "null cannot be cast to non-null type androidx.lifecycle.ReportFragment");
            ((T) findFragmentByTag).f21688a = this.this$0.f21686h;
        }
    }

    @Override // androidx.lifecycle.AbstractC1335i, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Intrinsics.d(activity, "activity");
        ProcessLifecycleOwner processLifecycleOwner = this.this$0;
        int i10 = processLifecycleOwner.f21680b - 1;
        processLifecycleOwner.f21680b = i10;
        if (i10 == 0) {
            Handler handler = processLifecycleOwner.f21683e;
            Intrinsics.checkNotNull(handler);
            handler.postDelayed(processLifecycleOwner.f21685g, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        Intrinsics.d(activity, "activity");
        M.a(activity, new a(this.this$0));
    }

    @Override // androidx.lifecycle.AbstractC1335i, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        Intrinsics.d(activity, "activity");
        ProcessLifecycleOwner processLifecycleOwner = this.this$0;
        int i10 = processLifecycleOwner.f21679a - 1;
        processLifecycleOwner.f21679a = i10;
        if (i10 == 0 && processLifecycleOwner.f21681c) {
            processLifecycleOwner.f21684f.f(EnumC1342p.ON_STOP);
            processLifecycleOwner.f21682d = true;
        }
    }
}
