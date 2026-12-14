package k3;

import java.io.EOFException;
import z2.InterfaceC5383i;

/* loaded from: classes.dex */
public final class m implements F {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f50484a = new byte[4096];

    @Override // k3.F
    public final void b(androidx.media3.common.b bVar) {
    }

    @Override // k3.F
    public final void d(long j10, int i10, int i11, int i12, E e10) {
    }

    @Override // k3.F
    public final void f(C2.y yVar, int i10, int i11) {
        yVar.N(i10);
    }

    @Override // k3.F
    public final int g(InterfaceC5383i interfaceC5383i, int i10, boolean z5) {
        byte[] bArr = this.f50484a;
        int read = interfaceC5383i.read(bArr, 0, Math.min(bArr.length, i10));
        if (read != -1) {
            return read;
        }
        if (z5) {
            return -1;
        }
        throw new EOFException();
    }
}
