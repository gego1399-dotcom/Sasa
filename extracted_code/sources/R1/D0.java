package R1;

import android.graphics.Rect;
import android.view.WindowInsets;
import java.util.List;

/* loaded from: classes.dex */
public final class D0 extends C0 {
    public D0(H0 h02, WindowInsets windowInsets) {
        super(h02, windowInsets);
    }

    @Override // R1.w0, R1.E0
    public List<Rect> f(int i10) {
        return this.f13217c.getBoundingRects(G0.a(i10));
    }

    @Override // R1.w0, R1.E0
    public List<Rect> g(int i10) {
        return this.f13217c.getBoundingRectsIgnoringVisibility(G0.a(i10));
    }

    @Override // R1.w0, R1.E0
    public void q() {
    }

    public D0(H0 h02, D0 d02) {
        super(h02, d02);
    }
}
