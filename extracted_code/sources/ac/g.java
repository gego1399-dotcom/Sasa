package Ac;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* loaded from: classes3.dex */
public abstract class g extends C1.b {

    /* renamed from: a, reason: collision with root package name */
    public h f743a;

    /* renamed from: b, reason: collision with root package name */
    public int f744b = 0;

    public g() {
    }

    @Override // C1.b
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i10) {
        x(coordinatorLayout, view, i10);
        if (this.f743a == null) {
            this.f743a = new h(0, view);
        }
        h hVar = this.f743a;
        View view2 = (View) hVar.f749e;
        hVar.f746b = view2.getTop();
        hVar.f747c = view2.getLeft();
        this.f743a.e();
        int i11 = this.f744b;
        if (i11 == 0) {
            return true;
        }
        h hVar2 = this.f743a;
        if (hVar2.f748d != i11) {
            hVar2.f748d = i11;
            hVar2.e();
        }
        this.f744b = 0;
        return true;
    }

    public final int w() {
        h hVar = this.f743a;
        if (hVar != null) {
            return hVar.f748d;
        }
        return 0;
    }

    public void x(CoordinatorLayout coordinatorLayout, View view, int i10) {
        coordinatorLayout.k(view, i10);
    }

    public g(int i10) {
    }
}
