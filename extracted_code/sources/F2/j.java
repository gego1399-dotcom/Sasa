package F2;

import j$.io.DesugarInputStream;
import j$.io.InputStreamRetargetInterface;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes3.dex */
public final class j extends InputStream implements InputStreamRetargetInterface {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0375h f4827a;

    /* renamed from: b, reason: collision with root package name */
    public final l f4828b;

    /* renamed from: d, reason: collision with root package name */
    public boolean f4830d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f4831e = false;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f4829c = new byte[1];

    public j(InterfaceC0375h interfaceC0375h, l lVar) {
        this.f4827a = interfaceC0375h;
        this.f4828b = lVar;
    }

    public final void a() {
        if (this.f4830d) {
            return;
        }
        this.f4827a.d(this.f4828b);
        this.f4830d = true;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f4831e) {
            return;
        }
        this.f4827a.close();
        this.f4831e = true;
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = this.f4829c;
        if (read(bArr, 0, bArr.length) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }

    @Override // java.io.InputStream, j$.io.InputStreamRetargetInterface
    public /* synthetic */ long transferTo(OutputStream outputStream) {
        return DesugarInputStream.transferTo(this, outputStream);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) {
        P4.y.x(!this.f4831e);
        a();
        int read = this.f4827a.read(bArr, i10, i11);
        if (read == -1) {
            return -1;
        }
        return read;
    }
}
