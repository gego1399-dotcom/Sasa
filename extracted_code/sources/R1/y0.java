package R1;

import android.view.WindowInsets;
import java.util.Objects;

/* loaded from: classes.dex */
public class y0 extends x0 {
    public y0(H0 h02, WindowInsets windowInsets) {
        super(h02, windowInsets);
    }

    @Override // R1.E0
    public H0 a() {
        return H0.g(null, this.f13217c.consumeDisplayCutout());
    }

    @Override // R1.w0, R1.E0
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y0)) {
            return false;
        }
        y0 y0Var = (y0) obj;
        return Objects.equals(this.f13217c, y0Var.f13217c) && Objects.equals(this.f13221g, y0Var.f13221g) && w0.M(this.f13222h, y0Var.f13222h);
    }

    @Override // R1.E0
    public C0761i h() {
        return C0761i.f(this.f13217c.getDisplayCutout());
    }

    @Override // R1.E0
    public int hashCode() {
        return this.f13217c.hashCode();
    }

    public y0(H0 h02, y0 y0Var) {
        super(h02, y0Var);
    }
}
