package L4;

import android.app.Activity;
import android.os.IBinder;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import g3.n;
import h0.C3505q0;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class j implements View.OnAttachStateChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9705a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f9706b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f9707c;

    public /* synthetic */ j(int i10, View view, Object obj) {
        this.f9705a = i10;
        this.f9706b = view;
        this.f9707c = obj;
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Window window;
        WindowManager.LayoutParams attributes;
        switch (this.f9705a) {
            case 0:
                Intrinsics.d(view, "view");
                view.removeOnAttachStateChangeListener(this);
                Activity activity = (Activity) ((WeakReference) this.f9707c).get();
                IBinder iBinder = (activity == null || (window = activity.getWindow()) == null || (attributes = window.getAttributes()) == null) ? null : attributes.token;
                if (activity != null && iBinder != null) {
                    ((k) this.f9706b).c(iBinder, activity);
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                ((ViewGroup) this.f9706b).addView((U1.e) this.f9707c, 0);
                view.removeOnAttachStateChangeListener(this);
                break;
            default:
                View view2 = (View) this.f9706b;
                view2.getViewTreeObserver().addOnDrawListener(new R6.d(view2, new n(1, this)));
                view2.removeOnAttachStateChangeListener(this);
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.f9705a) {
            case 0:
                Intrinsics.d(view, "view");
                break;
            case 1:
                ((View) this.f9706b).removeOnAttachStateChangeListener(this);
                ((C3505q0) this.f9707c).v();
                break;
            case 2:
                ((ViewGroup) this.f9706b).addView((U1.e) this.f9707c, 0);
                view.removeOnAttachStateChangeListener(this);
                break;
        }
    }

    public j(k sidecarCompat, Activity activity) {
        this.f9705a = 0;
        Intrinsics.d(sidecarCompat, "sidecarCompat");
        this.f9706b = sidecarCompat;
        this.f9707c = new WeakReference(activity);
    }
}
