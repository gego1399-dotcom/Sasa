package R1;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class H0 {

    /* renamed from: b, reason: collision with root package name */
    public static final H0 f13097b;

    /* renamed from: a, reason: collision with root package name */
    public final E0 f13098a;

    static {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34) {
            f13097b = C0.f13085x;
        } else if (i10 >= 30) {
            f13097b = A0.f13083w;
        } else {
            f13097b = E0.f13088b;
        }
    }

    public H0(WindowInsets windowInsets) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 35) {
            this.f13098a = new D0(this, windowInsets);
            return;
        }
        if (i10 >= 34) {
            this.f13098a = new C0(this, windowInsets);
            return;
        }
        if (i10 >= 31) {
            this.f13098a = new B0(this, windowInsets);
            return;
        }
        if (i10 >= 30) {
            this.f13098a = new A0(this, windowInsets);
            return;
        }
        if (i10 >= 29) {
            this.f13098a = new z0(this, windowInsets);
        } else if (i10 >= 28) {
            this.f13098a = new y0(this, windowInsets);
        } else {
            this.f13098a = new x0(this, windowInsets);
        }
    }

    public static I1.b e(I1.b bVar, int i10, int i11, int i12, int i13) {
        int max = Math.max(0, bVar.f6917a - i10);
        int max2 = Math.max(0, bVar.f6918b - i11);
        int max3 = Math.max(0, bVar.f6919c - i12);
        int max4 = Math.max(0, bVar.f6920d - i13);
        return (max == i10 && max2 == i11 && max3 == i12 && max4 == i13) ? bVar : I1.b.c(max, max2, max3, max4);
    }

    public static H0 g(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        H0 h02 = new H0(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = W.f13115a;
            H0 a2 = O.a(view);
            E0 e02 = h02.f13098a;
            e02.y(a2);
            View rootView = view.getRootView();
            e02.d(rootView);
            e02.p(rootView);
            e02.q();
            e02.A(view.getWindowSystemUiVisibility());
        }
        return h02;
    }

    public final int a() {
        return this.f13098a.n().f6920d;
    }

    public final int b() {
        return this.f13098a.n().f6917a;
    }

    public final int c() {
        return this.f13098a.n().f6919c;
    }

    public final int d() {
        return this.f13098a.n().f6918b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof H0) {
            return Objects.equals(this.f13098a, ((H0) obj).f13098a);
        }
        return false;
    }

    public final WindowInsets f() {
        E0 e02 = this.f13098a;
        if (e02 instanceof w0) {
            return ((w0) e02).f13217c;
        }
        return null;
    }

    public final int hashCode() {
        E0 e02 = this.f13098a;
        if (e02 == null) {
            return 0;
        }
        return e02.hashCode();
    }

    public H0(H0 h02) {
        if (h02 != null) {
            E0 e02 = h02.f13098a;
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 35 && (e02 instanceof D0)) {
                this.f13098a = new D0(this, (D0) e02);
            } else if (i10 >= 34 && (e02 instanceof C0)) {
                this.f13098a = new C0(this, (C0) e02);
            } else if (i10 >= 31 && (e02 instanceof B0)) {
                this.f13098a = new B0(this, (B0) e02);
            } else if (i10 >= 30 && (e02 instanceof A0)) {
                this.f13098a = new A0(this, (A0) e02);
            } else if (i10 >= 29 && (e02 instanceof z0)) {
                this.f13098a = new z0(this, (z0) e02);
            } else if (i10 >= 28 && (e02 instanceof y0)) {
                this.f13098a = new y0(this, (y0) e02);
            } else if (e02 instanceof x0) {
                this.f13098a = new x0(this, (x0) e02);
            } else if (e02 instanceof w0) {
                this.f13098a = new w0(this, (w0) e02);
            } else {
                this.f13098a = new E0(this);
            }
            e02.e(this);
            return;
        }
        this.f13098a = new E0(this);
    }
}
