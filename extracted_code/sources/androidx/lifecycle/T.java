package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"Landroidx/lifecycle/T;", "Landroid/app/Fragment;", "<init>", "()V", "androidx/lifecycle/b", "a", "androidx/lifecycle/Q", "lifecycle-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public class T extends Fragment {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f21687b = 0;

    /* renamed from: a, reason: collision with root package name */
    public C1328b f21688a;

    public static final class a implements Application.ActivityLifecycleCallbacks {
        public static final S Companion = new S();

        public static final void registerIn(Activity activity) {
            Companion.getClass();
            S.a(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            Intrinsics.d(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            Intrinsics.d(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            Intrinsics.d(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostCreated(Activity activity, Bundle bundle) {
            Intrinsics.d(activity, "activity");
            int i10 = T.f21687b;
            Q.a(activity, EnumC1342p.ON_CREATE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            Intrinsics.d(activity, "activity");
            int i10 = T.f21687b;
            Q.a(activity, EnumC1342p.ON_RESUME);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            Intrinsics.d(activity, "activity");
            int i10 = T.f21687b;
            Q.a(activity, EnumC1342p.ON_START);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreDestroyed(Activity activity) {
            Intrinsics.d(activity, "activity");
            int i10 = T.f21687b;
            Q.a(activity, EnumC1342p.ON_DESTROY);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPrePaused(Activity activity) {
            Intrinsics.d(activity, "activity");
            int i10 = T.f21687b;
            Q.a(activity, EnumC1342p.ON_PAUSE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreStopped(Activity activity) {
            Intrinsics.d(activity, "activity");
            int i10 = T.f21687b;
            Q.a(activity, EnumC1342p.ON_STOP);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            Intrinsics.d(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            Intrinsics.d(activity, "activity");
            Intrinsics.d(bundle, "bundle");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            Intrinsics.d(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            Intrinsics.d(activity, "activity");
        }
    }

    public final void a(EnumC1342p enumC1342p) {
        if (Build.VERSION.SDK_INT < 29) {
            Activity activity = getActivity();
            Intrinsics.c(activity, "getActivity(...)");
            Q.a(activity, enumC1342p);
        }
    }

    @Override // android.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        a(EnumC1342p.ON_CREATE);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        a(EnumC1342p.ON_DESTROY);
        this.f21688a = null;
    }

    @Override // android.app.Fragment
    public final void onPause() {
        super.onPause();
        a(EnumC1342p.ON_PAUSE);
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        C1328b c1328b = this.f21688a;
        if (c1328b != null) {
            ((ProcessLifecycleOwner) c1328b.f21704a).a();
        }
        a(EnumC1342p.ON_RESUME);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        C1328b c1328b = this.f21688a;
        if (c1328b != null) {
            ProcessLifecycleOwner processLifecycleOwner = (ProcessLifecycleOwner) c1328b.f21704a;
            int i10 = processLifecycleOwner.f21679a + 1;
            processLifecycleOwner.f21679a = i10;
            if (i10 == 1 && processLifecycleOwner.f21682d) {
                processLifecycleOwner.f21684f.f(EnumC1342p.ON_START);
                processLifecycleOwner.f21682d = false;
            }
        }
        a(EnumC1342p.ON_START);
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        a(EnumC1342p.ON_STOP);
    }
}
