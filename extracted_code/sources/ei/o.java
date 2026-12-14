package ei;

import android.app.Activity;
import android.app.Application;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.InterfaceC1349x;
import com.google.firebase.messaging.C2637g;
import g0.AbstractC3328c;

/* loaded from: classes.dex */
public final class o implements Application.ActivityLifecycleCallbacks, DefaultLifecycleObserver {

    /* renamed from: a, reason: collision with root package name */
    public final Activity f44165a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f44166b;

    public o(p pVar, Activity activity) {
        this.f44166b = pVar;
        this.f44165a = activity;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (this.f44165a != activity || activity.getApplicationContext() == null) {
            return;
        }
        ((Application) activity.getApplicationContext()).unregisterActivityLifecycleCallbacks(this);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        if (this.f44165a == activity) {
            n nVar = (n) this.f44166b.f44168b.f16225d;
            synchronized (nVar.f44164l) {
                try {
                    C2637g c2637g = nVar.f44163k;
                    if (c2637g == null) {
                        return;
                    }
                    q qVar = (q) c2637g.f33118b;
                    Eg.b bVar = nVar.f44156d;
                    int i10 = qVar != null ? 1 : 2;
                    bVar.getClass();
                    int d7 = AbstractC3328c.d(i10);
                    if (d7 == 0) {
                        bVar.f4282a.getSharedPreferences("flutter_image_picker_shared_preference", 0).edit().putString("flutter_image_picker_type", "image").apply();
                    } else if (d7 == 1) {
                        bVar.f4282a.getSharedPreferences("flutter_image_picker_shared_preference", 0).edit().putString("flutter_image_picker_type", "video").apply();
                    }
                    if (qVar != null) {
                        SharedPreferences.Editor edit = nVar.f44156d.f4282a.getSharedPreferences("flutter_image_picker_shared_preference", 0).edit();
                        if (qVar.b() != null) {
                            edit.putLong("flutter_image_picker_max_width", Double.doubleToRawLongBits(qVar.b().doubleValue()));
                        }
                        if (qVar.a() != null) {
                            edit.putLong("flutter_image_picker_max_height", Double.doubleToRawLongBits(qVar.a().doubleValue()));
                        }
                        edit.putInt("flutter_image_picker_image_quality", (int) qVar.c());
                        edit.apply();
                    }
                    Uri uri = nVar.f44162j;
                    if (uri != null) {
                        nVar.f44156d.f4282a.getSharedPreferences("flutter_image_picker_shared_preference", 0).edit().putString("flutter_image_picker_pending_image_uri", uri.getPath()).apply();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onCreate(InterfaceC1349x interfaceC1349x) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(InterfaceC1349x interfaceC1349x) {
        onActivityDestroyed(this.f44165a);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onPause(InterfaceC1349x interfaceC1349x) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(InterfaceC1349x interfaceC1349x) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStart(InterfaceC1349x interfaceC1349x) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStop(InterfaceC1349x interfaceC1349x) {
        onActivityStopped(this.f44165a);
    }
}
