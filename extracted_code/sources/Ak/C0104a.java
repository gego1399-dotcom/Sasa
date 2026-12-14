package Ak;

import androidx.recyclerview.widget.LinearLayoutManager;
import j$.io.DesugarInputStream;
import j$.io.InputStreamRetargetInterface;
import java.io.ByteArrayInputStream;
import java.io.FilterInputStream;
import java.io.OutputStream;

/* renamed from: Ak.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0104a extends FilterInputStream implements InputStreamRetargetInterface {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f901a = 1;

    /* renamed from: b, reason: collision with root package name */
    public int f902b;

    public C0104a(Y6.f fVar) {
        super(fVar);
        this.f902b = LinearLayoutManager.INVALID_OFFSET;
    }

    private /* synthetic */ long b(OutputStream outputStream) {
        return DesugarInputStream.transferTo(this, outputStream);
    }

    private /* synthetic */ long c(OutputStream outputStream) {
        return DesugarInputStream.transferTo(this, outputStream);
    }

    public long a(long j10) {
        int i10 = this.f902b;
        if (i10 == 0) {
            return -1L;
        }
        return (i10 == Integer.MIN_VALUE || j10 <= ((long) i10)) ? j10 : i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() {
        switch (this.f901a) {
            case 0:
                return Math.min(super.available(), this.f902b);
            default:
                int i10 = this.f902b;
                return i10 == Integer.MIN_VALUE ? super.available() : Math.min(i10, super.available());
        }
    }

    public void d(long j10) {
        int i10 = this.f902b;
        if (i10 == Integer.MIN_VALUE || j10 == -1) {
            return;
        }
        this.f902b = (int) (i10 - j10);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i10) {
        switch (this.f901a) {
            case 1:
                synchronized (this) {
                    super.mark(i10);
                    this.f902b = i10;
                }
                return;
            default:
                super.mark(i10);
                return;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() {
        switch (this.f901a) {
            case 0:
                if (this.f902b <= 0) {
                    return -1;
                }
                int read = super.read();
                if (read < 0) {
                    return read;
                }
                this.f902b--;
                return read;
            default:
                if (a(1L) == -1) {
                    return -1;
                }
                int read2 = super.read();
                d(1L);
                return read2;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        switch (this.f901a) {
            case 1:
                synchronized (this) {
                    super.reset();
                    this.f902b = LinearLayoutManager.INVALID_OFFSET;
                }
                return;
            default:
                super.reset();
                return;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j10) {
        switch (this.f901a) {
            case 0:
                long skip = super.skip(Math.min(j10, this.f902b));
                if (skip >= 0) {
                    this.f902b = (int) (this.f902b - skip);
                }
                return skip;
            default:
                long a2 = a(j10);
                if (a2 == -1) {
                    return 0L;
                }
                long skip2 = super.skip(a2);
                d(skip2);
                return skip2;
        }
    }

    @Override // java.io.InputStream, j$.io.InputStreamRetargetInterface
    public /* synthetic */ long transferTo(OutputStream outputStream) {
        switch (this.f901a) {
            case 0:
                return b(outputStream);
            default:
                return c(outputStream);
        }
    }

    public C0104a(ByteArrayInputStream byteArrayInputStream, int i10) {
        super(byteArrayInputStream);
        this.f902b = i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) {
        switch (this.f901a) {
            case 0:
                int i12 = this.f902b;
                if (i12 <= 0) {
                    return -1;
                }
                int read = super.read(bArr, i10, Math.min(i11, i12));
                if (read < 0) {
                    return read;
                }
                this.f902b -= read;
                return read;
            default:
                int a2 = (int) a(i11);
                if (a2 == -1) {
                    return -1;
                }
                int read2 = super.read(bArr, i10, a2);
                d(read2);
                return read2;
        }
    }
}
