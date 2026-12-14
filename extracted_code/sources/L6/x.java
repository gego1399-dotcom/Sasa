package L6;

import j$.io.DesugarInputStream;
import j$.io.InputStreamRetargetInterface;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes3.dex */
public final class x extends FilterInputStream implements InputStreamRetargetInterface {

    /* renamed from: a, reason: collision with root package name */
    public volatile byte[] f9787a;

    /* renamed from: b, reason: collision with root package name */
    public int f9788b;

    /* renamed from: c, reason: collision with root package name */
    public int f9789c;

    /* renamed from: d, reason: collision with root package name */
    public int f9790d;

    /* renamed from: e, reason: collision with root package name */
    public int f9791e;

    /* renamed from: f, reason: collision with root package name */
    public final F6.f f9792f;

    public x(InputStream inputStream, F6.f fVar) {
        super(inputStream);
        this.f9790d = -1;
        this.f9792f = fVar;
        this.f9787a = (byte[]) fVar.o(65536, byte[].class);
    }

    public static void b() {
        throw new IOException("BufferedInputStream is closed");
    }

    public final int a(InputStream inputStream, byte[] bArr) {
        int i10 = this.f9790d;
        if (i10 != -1) {
            int i11 = this.f9791e - i10;
            int i12 = this.f9789c;
            if (i11 < i12) {
                if (i10 == 0 && i12 > bArr.length && this.f9788b == bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i12) {
                        i12 = length;
                    }
                    byte[] bArr2 = (byte[]) this.f9792f.o(i12, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f9787a = bArr2;
                    this.f9792f.s(bArr);
                    bArr = bArr2;
                } else if (i10 > 0) {
                    System.arraycopy(bArr, i10, bArr, 0, bArr.length - i10);
                }
                int i13 = this.f9791e - this.f9790d;
                this.f9791e = i13;
                this.f9790d = 0;
                this.f9788b = 0;
                int read = inputStream.read(bArr, i13, bArr.length - i13);
                int i14 = this.f9791e;
                if (read > 0) {
                    i14 += read;
                }
                this.f9788b = i14;
                return read;
            }
        }
        int read2 = inputStream.read(bArr);
        if (read2 > 0) {
            this.f9790d = -1;
            this.f9791e = 0;
            this.f9788b = read2;
        }
        return read2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int available() {
        InputStream inputStream;
        inputStream = ((FilterInputStream) this).in;
        if (this.f9787a == null || inputStream == null) {
            b();
            throw null;
        }
        return (this.f9788b - this.f9791e) + inputStream.available();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f9787a != null) {
            this.f9792f.s(this.f9787a);
            this.f9787a = null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i10) {
        this.f9789c = Math.max(this.f9789c, i10);
        this.f9790d = this.f9791e;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read() {
        byte[] bArr = this.f9787a;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr == null || inputStream == null) {
            b();
            throw null;
        }
        if (this.f9791e >= this.f9788b && a(inputStream, bArr) == -1) {
            return -1;
        }
        if (bArr != this.f9787a && (bArr = this.f9787a) == null) {
            b();
            throw null;
        }
        int i10 = this.f9788b;
        int i11 = this.f9791e;
        if (i10 - i11 <= 0) {
            return -1;
        }
        this.f9791e = i11 + 1;
        return bArr[i11] & 255;
    }

    public final synchronized void release() {
        if (this.f9787a != null) {
            this.f9792f.s(this.f9787a);
            this.f9787a = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
        if (this.f9787a == null) {
            throw new IOException("Stream is closed");
        }
        int i10 = this.f9790d;
        if (-1 == i10) {
            throw new w("Mark has been invalidated, pos: " + this.f9791e + " markLimit: " + this.f9789c);
        }
        this.f9791e = i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized long skip(long j10) {
        if (j10 < 1) {
            return 0L;
        }
        byte[] bArr = this.f9787a;
        if (bArr == null) {
            b();
            throw null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            b();
            throw null;
        }
        int i10 = this.f9788b;
        int i11 = this.f9791e;
        if (i10 - i11 >= j10) {
            this.f9791e = (int) (i11 + j10);
            return j10;
        }
        long j11 = i10 - i11;
        this.f9791e = i10;
        if (this.f9790d == -1 || j10 > this.f9789c) {
            long skip = inputStream.skip(j10 - j11);
            if (skip > 0) {
                this.f9790d = -1;
            }
            return j11 + skip;
        }
        if (a(inputStream, bArr) == -1) {
            return j11;
        }
        int i12 = this.f9788b;
        int i13 = this.f9791e;
        if (i12 - i13 >= j10 - j11) {
            this.f9791e = (int) ((i13 + j10) - j11);
            return j10;
        }
        long j12 = (j11 + i12) - i13;
        this.f9791e = i12;
        return j12;
    }

    @Override // java.io.InputStream, j$.io.InputStreamRetargetInterface
    public /* synthetic */ long transferTo(OutputStream outputStream) {
        return DesugarInputStream.transferTo(this, outputStream);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read(byte[] bArr, int i10, int i11) {
        int i12;
        int i13;
        byte[] bArr2 = this.f9787a;
        if (bArr2 == null) {
            b();
            throw null;
        }
        if (i11 == 0) {
            return 0;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream != null) {
            int i14 = this.f9791e;
            int i15 = this.f9788b;
            if (i14 < i15) {
                int i16 = i15 - i14;
                if (i16 >= i11) {
                    i16 = i11;
                }
                System.arraycopy(bArr2, i14, bArr, i10, i16);
                this.f9791e += i16;
                if (i16 == i11 || inputStream.available() == 0) {
                    return i16;
                }
                i10 += i16;
                i12 = i11 - i16;
            } else {
                i12 = i11;
            }
            while (true) {
                if (this.f9790d == -1 && i12 >= bArr2.length) {
                    i13 = inputStream.read(bArr, i10, i12);
                    if (i13 == -1) {
                        return i12 != i11 ? i11 - i12 : -1;
                    }
                } else {
                    if (a(inputStream, bArr2) == -1) {
                        return i12 != i11 ? i11 - i12 : -1;
                    }
                    if (bArr2 != this.f9787a && (bArr2 = this.f9787a) == null) {
                        b();
                        throw null;
                    }
                    int i17 = this.f9788b;
                    int i18 = this.f9791e;
                    i13 = i17 - i18;
                    if (i13 >= i12) {
                        i13 = i12;
                    }
                    System.arraycopy(bArr2, i18, bArr, i10, i13);
                    this.f9791e += i13;
                }
                i12 -= i13;
                if (i12 == 0) {
                    return i11;
                }
                if (inputStream.available() == 0) {
                    return i11 - i12;
                }
                i10 += i13;
            }
        } else {
            b();
            throw null;
        }
    }
}
