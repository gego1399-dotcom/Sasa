package Qd;

import j$.io.DesugarInputStream;
import j$.io.InputStreamRetargetInterface;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes3.dex */
public final class k extends InputStream implements InputStreamRetargetInterface {

    /* renamed from: a, reason: collision with root package name */
    public int f12858a;

    /* renamed from: b, reason: collision with root package name */
    public int f12859b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f12860c;

    public k(m mVar, j jVar) {
        this.f12860c = mVar;
        this.f12858a = mVar.k(jVar.f12856a + 4);
        this.f12859b = jVar.f12857b;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) {
        if (bArr == null) {
            throw new NullPointerException("buffer");
        }
        if ((i10 | i11) < 0 || i11 > bArr.length - i10) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i12 = this.f12859b;
        if (i12 <= 0) {
            return -1;
        }
        if (i11 > i12) {
            i11 = i12;
        }
        int i13 = this.f12858a;
        m mVar = this.f12860c;
        mVar.h(bArr, i13, i10, i11);
        this.f12858a = mVar.k(this.f12858a + i11);
        this.f12859b -= i11;
        return i11;
    }

    @Override // java.io.InputStream, j$.io.InputStreamRetargetInterface
    public /* synthetic */ long transferTo(OutputStream outputStream) {
        return DesugarInputStream.transferTo(this, outputStream);
    }

    @Override // java.io.InputStream
    public final int read() {
        if (this.f12859b == 0) {
            return -1;
        }
        m mVar = this.f12860c;
        mVar.f12862a.seek(this.f12858a);
        int read = mVar.f12862a.read();
        this.f12858a = mVar.k(this.f12858a + 1);
        this.f12859b--;
        return read;
    }
}
