package k5;

import A.C0043l;
import a.AbstractC1046a;
import a5.C1130f;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import dl.C3056n;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class e implements g {

    /* renamed from: a, reason: collision with root package name */
    public final View f50530a;

    public e(ImageView imageView) {
        this.f50530a = imageView;
    }

    @Override // k5.g
    public final Object a(C1130f c1130f) {
        f H4 = AbstractC1046a.H(this);
        if (H4 != null) {
            return H4;
        }
        C3056n c3056n = new C3056n(1, Bj.g.intercepted(c1130f));
        c3056n.s();
        ViewTreeObserver viewTreeObserver = this.f50530a.getViewTreeObserver();
        h hVar = new h(this, viewTreeObserver, c3056n);
        viewTreeObserver.addOnPreDrawListener(hVar);
        c3056n.u(new C0043l(this, viewTreeObserver, hVar, 8));
        Object r5 = c3056n.r();
        Bj.h.getCOROUTINE_SUSPENDED();
        return r5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            return Intrinsics.areEqual(this.f50530a, ((e) obj).f50530a);
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (this.f50530a.hashCode() * 31);
    }
}
