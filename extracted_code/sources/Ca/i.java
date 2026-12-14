package Ca;

import android.view.MotionEvent;
import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class i implements View.OnTouchListener {

    /* renamed from: a, reason: collision with root package name */
    public final Da.c f2672a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f2673b;

    /* renamed from: c, reason: collision with root package name */
    public final WeakReference f2674c;

    /* renamed from: d, reason: collision with root package name */
    public final View.OnTouchListener f2675d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f2676e = true;

    public i(Da.c cVar, View view, View view2) {
        this.f2672a = cVar;
        this.f2673b = new WeakReference(view2);
        this.f2674c = new WeakReference(view);
        this.f2675d = Da.g.g(view2);
    }

    public final boolean a() {
        return this.f2676e;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        Intrinsics.d(view, "view");
        Intrinsics.d(motionEvent, "motionEvent");
        View view2 = (View) this.f2674c.get();
        View view3 = (View) this.f2673b.get();
        if (view2 != null && view3 != null && motionEvent.getAction() == 1) {
            jc.g.H(this.f2672a, view2, view3);
        }
        View.OnTouchListener onTouchListener = this.f2675d;
        return onTouchListener != null && onTouchListener.onTouch(view, motionEvent);
    }
}
