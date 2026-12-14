package F;

import androidx.compose.foundation.gestures.DraggableElement;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public abstract class L {

    /* renamed from: a, reason: collision with root package name */
    public static final K f4557a = new K(3, null, 0);

    /* renamed from: b, reason: collision with root package name */
    public static final K f4558b = new K(3, null, 1);

    public static InterfaceC4837r a(InterfaceC4837r interfaceC4837r, O o3, EnumC0338i0 enumC0338i0, boolean z5, boolean z6, Kj.n nVar, boolean z10, int i10) {
        if ((i10 & 4) != 0) {
            z5 = true;
        }
        return interfaceC4837r.d(new DraggableElement(o3, enumC0338i0, z5, null, (i10 & 16) != 0 ? false : z6, f4557a, nVar, (i10 & 128) != 0 ? false : z10));
    }
}
