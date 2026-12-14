package Y6;

import j$.io.DesugarInputStream;
import j$.io.InputStreamRetargetInterface;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* loaded from: classes3.dex */
public final class a extends InputStream implements InputStreamRetargetInterface {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18661a = 1;

    /* renamed from: b, reason: collision with root package name */
    public int f18662b = 1073741824;

    /* renamed from: c, reason: collision with root package name */
    public final Object f18663c;

    public a(InputStream inputStream) {
        this.f18663c = inputStream;
    }

    private /* synthetic */ long a(OutputStream outputStream) {
        return DesugarInputStream.transferTo(this, outputStream);
    }

    private /* synthetic */ long b(OutputStream outputStream) {
        return DesugarInputStream.transferTo(this, outputStream);
    }

    @Override // java.io.InputStream
    public final int available() {
        switch (this.f18661a) {
            case 0:
                return ((ByteBuffer) this.f18663c).remaining();
            default:
                return this.f18662b;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        switch (this.f18661a) {
            case 1:
                ((InputStream) this.f18663c).close();
                break;
            default:
                super.close();
                break;
        }
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i10) {
        switch (this.f18661a) {
            case 0:
                synchronized (this) {
                    this.f18662b = ((ByteBuffer) this.f18663c).position();
                }
                return;
            default:
                super.mark(i10);
                return;
        }
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        switch (this.f18661a) {
            case 0:
                return true;
            default:
                return super.markSupported();
        }
    }

    @Override // java.io.InputStream
    public final int read() {
        switch (this.f18661a) {
            case 0:
                ByteBuffer byteBuffer = (ByteBuffer) this.f18663c;
                if (byteBuffer.hasRemaining()) {
                    return byteBuffer.get() & 255;
                }
                return -1;
            default:
                int read = ((InputStream) this.f18663c).read();
                if (read == -1) {
                    this.f18662b = 0;
                }
                return read;
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        switch (this.f18661a) {
            case 0:
                synchronized (this) {
                    int i10 = this.f18662b;
                    if (i10 == -1) {
                        throw new IOException("Cannot reset to unset mark position");
                    }
                    ((ByteBuffer) this.f18663c).position(i10);
                }
                return;
            default:
                super.reset();
                return;
        }
    }

    @Override // java.io.InputStream
    public final long skip(long j10) {
        switch (this.f18661a) {
            case 0:
                ByteBuffer byteBuffer = (ByteBuffer) this.f18663c;
                if (!byteBuffer.hasRemaining()) {
                    return -1L;
                }
                long min = Math.min(j10, byteBuffer.remaining());
                byteBuffer.position((int) (byteBuffer.position() + min));
                return min;
            default:
                return ((InputStream) this.f18663c).skip(j10);
        }
    }

    @Override // java.io.InputStream, j$.io.InputStreamRetargetInterface
    public /* synthetic */ long transferTo(OutputStream outputStream) {
        switch (this.f18661a) {
            case 0:
                return a(outputStream);
            default:
                return b(outputStream);
        }
    }

    public a(ByteBuffer byteBuffer) {
        this.f18663c = byteBuffer;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        switch (this.f18661a) {
            case 1:
                int read = ((InputStream) this.f18663c).read(bArr);
                if (read == -1) {
                    this.f18662b = 0;
                }
                return read;
            default:
                return super.read(bArr);
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) {
        switch (this.f18661a) {
            case 0:
                ByteBuffer byteBuffer = (ByteBuffer) this.f18663c;
                if (!byteBuffer.hasRemaining()) {
                    return -1;
                }
                int min = Math.min(i11, byteBuffer.remaining());
                byteBuffer.get(bArr, i10, min);
                return min;
            default:
                int read = ((InputStream) this.f18663c).read(bArr, i10, i11);
                if (read == -1) {
                    this.f18662b = 0;
                }
                return read;
        }
    }
}
