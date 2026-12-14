package io.sentry.cache.tape;

import Rh.C;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class h implements Closeable, Iterable {

    /* renamed from: l, reason: collision with root package name */
    public static final byte[] f49039l = new byte[4096];

    /* renamed from: a, reason: collision with root package name */
    public RandomAccessFile f49040a;

    /* renamed from: b, reason: collision with root package name */
    public final File f49041b;

    /* renamed from: c, reason: collision with root package name */
    public long f49042c;

    /* renamed from: d, reason: collision with root package name */
    public int f49043d;

    /* renamed from: e, reason: collision with root package name */
    public f f49044e;

    /* renamed from: f, reason: collision with root package name */
    public f f49045f;

    /* renamed from: g, reason: collision with root package name */
    public final byte[] f49046g = new byte[32];

    /* renamed from: h, reason: collision with root package name */
    public int f49047h = 0;

    /* renamed from: i, reason: collision with root package name */
    public final int f49048i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f49049j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f49050k;

    public h(File file, RandomAccessFile randomAccessFile, int i10, boolean z5) {
        this.f49041b = file;
        this.f49040a = randomAccessFile;
        this.f49048i = i10;
        this.f49049j = z5;
        c0();
    }

    public static long K0(int i10, byte[] bArr) {
        return ((bArr[i10] & 255) << 56) + ((bArr[i10 + 1] & 255) << 48) + ((bArr[i10 + 2] & 255) << 40) + ((bArr[i10 + 3] & 255) << 32) + ((bArr[i10 + 4] & 255) << 24) + ((bArr[i10 + 5] & 255) << 16) + ((bArr[i10 + 6] & 255) << 8) + (bArr[i10 + 7] & 255);
    }

    public static void V0(int i10, int i11, byte[] bArr) {
        bArr[i10] = (byte) (i11 >> 24);
        bArr[i10 + 1] = (byte) (i11 >> 16);
        bArr[i10 + 2] = (byte) (i11 >> 8);
        bArr[i10 + 3] = (byte) i11;
    }

    public static void a1(int i10, long j10, byte[] bArr) {
        bArr[i10] = (byte) (j10 >> 56);
        bArr[i10 + 1] = (byte) (j10 >> 48);
        bArr[i10 + 2] = (byte) (j10 >> 40);
        bArr[i10 + 3] = (byte) (j10 >> 32);
        bArr[i10 + 4] = (byte) (j10 >> 24);
        bArr[i10 + 5] = (byte) (j10 >> 16);
        bArr[i10 + 6] = (byte) (j10 >> 8);
        bArr[i10 + 7] = (byte) j10;
    }

    public static RandomAccessFile f(File file, boolean z5) {
        if (!file.exists()) {
            File file2 = new File(file.getPath() + ".tmp");
            RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rwd");
            try {
                randomAccessFile.setLength(4096L);
                randomAccessFile.seek(0L);
                randomAccessFile.writeInt(-2147483647);
                randomAccessFile.writeLong(4096L);
                randomAccessFile.close();
                if (!file2.renameTo(file)) {
                    throw new IOException("Rename failed!");
                }
            } catch (Throwable th2) {
                randomAccessFile.close();
                throw th2;
            }
        }
        return new RandomAccessFile(file, z5 ? "rwd" : "rw");
    }

    public static int x0(int i10, byte[] bArr) {
        return ((bArr[i10] & 255) << 24) + ((bArr[i10 + 1] & 255) << 16) + ((bArr[i10 + 2] & 255) << 8) + (bArr[i10 + 3] & 255);
    }

    public final void L0(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException(C.j(i10, "Cannot remove negative (", ") number of elements."));
        }
        if (i10 == 0) {
            return;
        }
        int i11 = this.f49043d;
        if (i10 == i11) {
            clear();
            return;
        }
        if (i11 == 0) {
            throw new NoSuchElementException();
        }
        if (i10 > i11) {
            throw new IllegalArgumentException(C.k(this.f49043d, ").", j0.f.l(i10, "Cannot remove more elements (", ") than present in queue (")));
        }
        f fVar = this.f49044e;
        long j10 = fVar.f49033a;
        int i12 = fVar.f49034b;
        long j11 = j10;
        long j12 = 0;
        for (int i13 = 0; i13 < i10; i13++) {
            j12 += i12 + 4;
            j11 = R0(j11 + 4 + i12);
            byte[] bArr = this.f49046g;
            if (!O0(4, j11, bArr)) {
                return;
            }
            i12 = x0(0, bArr);
        }
        S0(this.f49043d - i10, this.f49042c, j11, this.f49045f.f49033a);
        this.f49043d -= i10;
        this.f49047h++;
        this.f49044e = new f(j11, i12);
        while (j12 > 0) {
            int min = (int) Math.min(j12, 4096);
            P0(min, j10, f49039l);
            long j13 = min;
            j12 -= j13;
            j10 += j13;
        }
    }

    public final void M0() {
        this.f49040a.close();
        File file = this.f49041b;
        file.delete();
        this.f49040a = f(file, this.f49049j);
        c0();
    }

    public final boolean O0(int i10, long j10, byte[] bArr) {
        try {
            long R02 = R0(j10);
            long j11 = i10 + R02;
            long j12 = this.f49042c;
            if (j11 <= j12) {
                this.f49040a.seek(R02);
                this.f49040a.readFully(bArr, 0, i10);
                return true;
            }
            int i11 = (int) (j12 - R02);
            this.f49040a.seek(R02);
            this.f49040a.readFully(bArr, 0, i11);
            this.f49040a.seek(32L);
            this.f49040a.readFully(bArr, i11, i10 - i11);
            return true;
        } catch (EOFException unused) {
            M0();
            return false;
        } catch (IOException e10) {
            throw e10;
        } catch (Throwable unused2) {
            M0();
            return false;
        }
    }

    public final void P0(int i10, long j10, byte[] bArr) {
        long R02 = R0(j10);
        long j11 = i10 + R02;
        long j12 = this.f49042c;
        if (j11 <= j12) {
            this.f49040a.seek(R02);
            this.f49040a.write(bArr, 0, i10);
            return;
        }
        int i11 = (int) (j12 - R02);
        this.f49040a.seek(R02);
        this.f49040a.write(bArr, 0, i11);
        this.f49040a.seek(32L);
        this.f49040a.write(bArr, i11, i10 - i11);
    }

    public final f R(long j10) {
        if (j10 != 0) {
            byte[] bArr = this.f49046g;
            if (O0(4, j10, bArr)) {
                return new f(j10, x0(0, bArr));
            }
        }
        return f.f49032c;
    }

    public final long R0(long j10) {
        long j11 = this.f49042c;
        return j10 < j11 ? j10 : (j10 + 32) - j11;
    }

    public final void S0(int i10, long j10, long j11, long j12) {
        this.f49040a.seek(0L);
        byte[] bArr = this.f49046g;
        V0(0, -2147483647, bArr);
        a1(4, j10, bArr);
        V0(12, i10, bArr);
        a1(16, j11, bArr);
        a1(24, j12, bArr);
        this.f49040a.write(bArr, 0, 32);
    }

    public final void c0() {
        this.f49040a.seek(0L);
        RandomAccessFile randomAccessFile = this.f49040a;
        byte[] bArr = this.f49046g;
        randomAccessFile.readFully(bArr);
        this.f49042c = K0(4, bArr);
        this.f49043d = x0(12, bArr);
        long K02 = K0(16, bArr);
        long K03 = K0(24, bArr);
        if (this.f49042c > this.f49040a.length()) {
            throw new IOException("File is truncated. Expected length: " + this.f49042c + ", Actual length: " + this.f49040a.length());
        }
        if (this.f49042c <= 32) {
            throw new IOException(C.l(this.f49042c, ") is invalid.", new StringBuilder("File is corrupt; length stored in header (")));
        }
        this.f49044e = R(K02);
        this.f49045f = R(K03);
    }

    public final void clear() {
        if (this.f49050k) {
            throw new IllegalStateException("closed");
        }
        S0(0, 4096L, 0L, 0L);
        this.f49040a.seek(32L);
        this.f49040a.write(f49039l, 0, 4064);
        this.f49043d = 0;
        f fVar = f.f49032c;
        this.f49044e = fVar;
        this.f49045f = fVar;
        if (this.f49042c > 4096) {
            this.f49040a.setLength(4096L);
            this.f49040a.getChannel().force(true);
        }
        this.f49042c = 4096L;
        this.f49047h++;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f49050k = true;
        this.f49040a.close();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new g(this);
    }

    public final String toString() {
        return "QueueFile{file=" + this.f49041b + ", zero=true, length=" + this.f49042c + ", size=" + this.f49043d + ", first=" + this.f49044e + ", last=" + this.f49045f + '}';
    }
}
