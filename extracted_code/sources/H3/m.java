package H3;

import C2.InterfaceC0214g;
import hd.E;
import hd.J;

/* loaded from: classes3.dex */
public interface m {
    default e D(int i10, int i11, byte[] bArr) {
        E z5 = J.z();
        h(bArr, 0, i11, l.f6150c, new Ch.d(5, z5));
        return new c(z5.g());
    }

    int H();

    void h(byte[] bArr, int i10, int i11, l lVar, InterfaceC0214g interfaceC0214g);

    default void reset() {
    }
}
