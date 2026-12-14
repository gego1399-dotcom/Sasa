package R1;

import android.view.View;
import java.lang.ref.WeakReference;

/* renamed from: R1.b0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0748b0 {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f13133a;

    public C0748b0(View view) {
        this.f13133a = new WeakReference(view);
    }

    public final void a(float f6) {
        View view = (View) this.f13133a.get();
        if (view != null) {
            view.animate().alpha(f6);
        }
    }

    public final void b() {
        View view = (View) this.f13133a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public final void c(long j10) {
        View view = (View) this.f13133a.get();
        if (view != null) {
            view.animate().setDuration(j10);
        }
    }

    public final void d(InterfaceC0750c0 interfaceC0750c0) {
        View view = (View) this.f13133a.get();
        if (view != null) {
            if (interfaceC0750c0 != null) {
                view.animate().setListener(new C0746a0(0, view, interfaceC0750c0));
            } else {
                view.animate().setListener(null);
            }
        }
    }

    public final void e(float f6) {
        View view = (View) this.f13133a.get();
        if (view != null) {
            view.animate().translationY(f6);
        }
    }
}
