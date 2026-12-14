package Y6;

import j$.io.DesugarInputStream;
import j$.io.InputStreamRetargetInterface;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes3.dex */
public final class e extends FilterInputStream implements InputStreamRetargetInterface {

    /* renamed from: a, reason: collision with root package name */
    public final long f18669a;

    /* renamed from: b, reason: collision with root package name */
    public int f18670b;

    public e(InputStream inputStream, long j10) {
        super(inputStream);
        this.f18669a = j10;
    }

    public final void a(int i10) {
        if (i10 >= 0) {
            this.f18670b += i10;
            return;
        }
        long j10 = this.f18670b;
        long j11 = this.f18669a;
        if (j11 - j10 <= 0) {
            return;
        }
        StringBuilder n = j0.f.n("Failed to read all expected data, expected: ", j11, ", but read: ");
        n.append(this.f18670b);
        throw new IOException(n.toString());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int available() {
        return (int) Math.max(this.f18669a - this.f18670b, ((FilterInputStream) this).in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read() {
        int read;
        read = super.read();
        a(read >= 0 ? 1 : -1);
        return read;
    }

    @Override // java.io.InputStream, j$.io.InputStreamRetargetInterface
    public /* synthetic */ long transferTo(OutputStream outputStream) {
        return DesugarInputStream.transferTo(this, outputStream);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read(byte[] bArr, int i10, int i11) {
        int read;
        read = super.read(bArr, i10, i11);
        a(read);
        return read;
    }
}
