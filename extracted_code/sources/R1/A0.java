package R1;

import android.view.View;
import android.view.WindowInsets;

/* loaded from: classes.dex */
public class A0 extends z0 {

    /* renamed from: w, reason: collision with root package name */
    public static final H0 f13083w;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        f13083w = H0.g(null, windowInsets);
    }

    public A0(H0 h02, WindowInsets windowInsets) {
        super(h02, windowInsets);
    }

    @Override // R1.w0, R1.E0
    public final void d(View view) {
    }

    @Override // R1.w0, R1.E0
    public I1.b i(int i10) {
        return I1.b.d(this.f13217c.getInsets(F0.a(i10)));
    }

    @Override // R1.w0, R1.E0
    public I1.b j(int i10) {
        return I1.b.d(this.f13217c.getInsetsIgnoringVisibility(F0.a(i10)));
    }

    @Override // R1.w0, R1.E0
    public boolean u(int i10) {
        return this.f13217c.isVisible(F0.a(i10));
    }

    public A0(H0 h02, A0 a02) {
        super(h02, a02);
    }
}
