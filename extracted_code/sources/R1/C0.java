package R1;

import android.view.View;
import android.view.WindowInsets;

/* loaded from: classes.dex */
public class C0 extends B0 {

    /* renamed from: x, reason: collision with root package name */
    public static final H0 f13085x;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        f13085x = H0.g(null, windowInsets);
    }

    public C0(H0 h02, WindowInsets windowInsets) {
        super(h02, windowInsets);
    }

    @Override // R1.A0, R1.w0, R1.E0
    public I1.b i(int i10) {
        return I1.b.d(this.f13217c.getInsets(G0.a(i10)));
    }

    @Override // R1.A0, R1.w0, R1.E0
    public I1.b j(int i10) {
        return I1.b.d(this.f13217c.getInsetsIgnoringVisibility(G0.a(i10)));
    }

    @Override // R1.w0, R1.E0
    public void p(View view) {
    }

    @Override // R1.A0, R1.w0, R1.E0
    public boolean u(int i10) {
        return this.f13217c.isVisible(G0.a(i10));
    }

    public C0(H0 h02, C0 c0) {
        super(h02, c0);
    }
}
