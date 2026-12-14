package I;

import androidx.compose.foundation.layout.LayoutWeightElement;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public interface j0 {
    static InterfaceC4837r a(InterfaceC4837r interfaceC4837r, float f6) {
        if (f6 <= 0.0d) {
            J.a.a("invalid weight; must be greater than zero");
        }
        if (f6 > Float.MAX_VALUE) {
            f6 = Float.MAX_VALUE;
        }
        return interfaceC4837r.d(new LayoutWeightElement(f6, true));
    }
}
