package F2;

import android.net.Uri;
import java.io.IOException;

/* loaded from: classes3.dex */
public final class A implements InterfaceC0375h {

    /* renamed from: a, reason: collision with root package name */
    public static final A f4784a = new A();

    @Override // F2.InterfaceC0375h
    public final void close() {
    }

    @Override // F2.InterfaceC0375h
    public final long d(l lVar) {
        throw new IOException("PlaceholderDataSource cannot be opened");
    }

    @Override // F2.InterfaceC0375h
    public final Uri getUri() {
        return null;
    }

    @Override // F2.InterfaceC0375h
    public final void o(F f6) {
    }

    @Override // z2.InterfaceC5383i
    public final int read(byte[] bArr, int i10, int i11) {
        throw new UnsupportedOperationException();
    }
}
