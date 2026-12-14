package Y6;

import L6.x;
import j$.io.DesugarInputStream;
import j$.io.InputStreamRetargetInterface;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayDeque;

/* loaded from: classes3.dex */
public final class f extends InputStream implements InputStreamRetargetInterface {

    /* renamed from: c, reason: collision with root package name */
    public static final ArrayDeque f18671c;

    /* renamed from: a, reason: collision with root package name */
    public x f18672a;

    /* renamed from: b, reason: collision with root package name */
    public IOException f18673b;

    static {
        char[] cArr = m.f18683a;
        f18671c = new ArrayDeque(0);
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f18672a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f18672a.close();
    }

    @Override // java.io.InputStream
    public final void mark(int i10) {
        this.f18672a.mark(i10);
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        this.f18672a.getClass();
        return true;
    }

    @Override // java.io.InputStream
    public final int read() {
        try {
            return this.f18672a.read();
        } catch (IOException e10) {
            this.f18673b = e10;
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public final synchronized void reset() {
        this.f18672a.reset();
    }

    @Override // java.io.InputStream
    public final long skip(long j10) {
        try {
            return this.f18672a.skip(j10);
        } catch (IOException e10) {
            this.f18673b = e10;
            throw e10;
        }
    }

    @Override // java.io.InputStream, j$.io.InputStreamRetargetInterface
    public /* synthetic */ long transferTo(OutputStream outputStream) {
        return DesugarInputStream.transferTo(this, outputStream);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        try {
            return this.f18672a.read(bArr);
        } catch (IOException e10) {
            this.f18673b = e10;
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) {
        try {
            return this.f18672a.read(bArr, i10, i11);
        } catch (IOException e10) {
            this.f18673b = e10;
            throw e10;
        }
    }
}
