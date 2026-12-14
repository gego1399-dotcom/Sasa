package Qd;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.NoSuchElementException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class m implements Closeable {

    /* renamed from: g, reason: collision with root package name */
    public static final Logger f12861g = Logger.getLogger(m.class.getName());

    /* renamed from: a, reason: collision with root package name */
    public final RandomAccessFile f12862a;

    /* renamed from: b, reason: collision with root package name */
    public int f12863b;

    /* renamed from: c, reason: collision with root package name */
    public int f12864c;

    /* renamed from: d, reason: collision with root package name */
    public j f12865d;

    /* renamed from: e, reason: collision with root package name */
    public j f12866e;

    /* renamed from: f, reason: collision with root package name */
    public final byte[] f12867f;

    public m(File file) {
        byte[] bArr = new byte[16];
        this.f12867f = bArr;
        if (!file.exists()) {
            File file2 = new File(file.getPath() + ".tmp");
            RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rwd");
            try {
                randomAccessFile.setLength(4096L);
                randomAccessFile.seek(0L);
                byte[] bArr2 = new byte[16];
                int[] iArr = {4096, 0, 0, 0};
                int i10 = 0;
                for (int i11 = 0; i11 < 4; i11++) {
                    m(i10, iArr[i11], bArr2);
                    i10 += 4;
                }
                randomAccessFile.write(bArr2);
                randomAccessFile.close();
                if (!file2.renameTo(file)) {
                    throw new IOException("Rename failed!");
                }
            } catch (Throwable th2) {
                randomAccessFile.close();
                throw th2;
            }
        }
        RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rwd");
        this.f12862a = randomAccessFile2;
        randomAccessFile2.seek(0L);
        randomAccessFile2.readFully(bArr);
        int f6 = f(0, bArr);
        this.f12863b = f6;
        if (f6 > randomAccessFile2.length()) {
            throw new IOException("File is truncated. Expected length: " + this.f12863b + ", Actual length: " + randomAccessFile2.length());
        }
        this.f12864c = f(4, bArr);
        int f10 = f(8, bArr);
        int f11 = f(12, bArr);
        this.f12865d = e(f10);
        this.f12866e = e(f11);
    }

    public static int f(int i10, byte[] bArr) {
        return ((bArr[i10] & 255) << 24) + ((bArr[i10 + 1] & 255) << 16) + ((bArr[i10 + 2] & 255) << 8) + (bArr[i10 + 3] & 255);
    }

    public static void m(int i10, int i11, byte[] bArr) {
        bArr[i10] = (byte) (i11 >> 24);
        bArr[i10 + 1] = (byte) (i11 >> 16);
        bArr[i10 + 2] = (byte) (i11 >> 8);
        bArr[i10 + 3] = (byte) i11;
    }

    public final void a(byte[] bArr) {
        int k10;
        int length = bArr.length;
        synchronized (this) {
            if (length >= 0) {
                if (length <= bArr.length) {
                    b(length);
                    boolean d7 = d();
                    if (d7) {
                        k10 = 16;
                    } else {
                        j jVar = this.f12866e;
                        k10 = k(jVar.f12856a + 4 + jVar.f12857b);
                    }
                    j jVar2 = new j(k10, length);
                    m(0, length, this.f12867f);
                    i(k10, 4, this.f12867f);
                    i(k10 + 4, length, bArr);
                    l(this.f12863b, this.f12864c + 1, d7 ? k10 : this.f12865d.f12856a, k10);
                    this.f12866e = jVar2;
                    this.f12864c++;
                    if (d7) {
                        this.f12865d = jVar2;
                    }
                }
            }
            throw new IndexOutOfBoundsException();
        }
    }

    public final void b(int i10) {
        int i11 = i10 + 4;
        int j10 = this.f12863b - j();
        if (j10 >= i11) {
            return;
        }
        int i12 = this.f12863b;
        do {
            j10 += i12;
            i12 <<= 1;
        } while (j10 < i11);
        RandomAccessFile randomAccessFile = this.f12862a;
        randomAccessFile.setLength(i12);
        randomAccessFile.getChannel().force(true);
        j jVar = this.f12866e;
        int k10 = k(jVar.f12856a + 4 + jVar.f12857b);
        if (k10 < this.f12865d.f12856a) {
            FileChannel channel = randomAccessFile.getChannel();
            channel.position(this.f12863b);
            long j11 = k10 - 4;
            if (channel.transferTo(16L, j11, channel) != j11) {
                throw new AssertionError("Copied insufficient number of bytes!");
            }
        }
        int i13 = this.f12866e.f12856a;
        int i14 = this.f12865d.f12856a;
        if (i13 < i14) {
            int i15 = (this.f12863b + i13) - 16;
            l(i12, this.f12864c, i14, i15);
            this.f12866e = new j(i15, this.f12866e.f12857b);
        } else {
            l(i12, this.f12864c, i14, i13);
        }
        this.f12863b = i12;
    }

    public final synchronized void c(l lVar) {
        int i10 = this.f12865d.f12856a;
        for (int i11 = 0; i11 < this.f12864c; i11++) {
            j e10 = e(i10);
            lVar.d(new k(this, e10), e10.f12857b);
            i10 = k(e10.f12856a + 4 + e10.f12857b);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.f12862a.close();
    }

    public final synchronized boolean d() {
        return this.f12864c == 0;
    }

    public final j e(int i10) {
        if (i10 == 0) {
            return j.f12855c;
        }
        RandomAccessFile randomAccessFile = this.f12862a;
        randomAccessFile.seek(i10);
        return new j(i10, randomAccessFile.readInt());
    }

    public final synchronized void g() {
        if (d()) {
            throw new NoSuchElementException();
        }
        if (this.f12864c == 1) {
            synchronized (this) {
                l(4096, 0, 0, 0);
                this.f12864c = 0;
                j jVar = j.f12855c;
                this.f12865d = jVar;
                this.f12866e = jVar;
                if (this.f12863b > 4096) {
                    RandomAccessFile randomAccessFile = this.f12862a;
                    randomAccessFile.setLength(4096);
                    randomAccessFile.getChannel().force(true);
                }
                this.f12863b = 4096;
            }
        } else {
            j jVar2 = this.f12865d;
            int k10 = k(jVar2.f12856a + 4 + jVar2.f12857b);
            h(this.f12867f, k10, 0, 4);
            int f6 = f(0, this.f12867f);
            l(this.f12863b, this.f12864c - 1, k10, this.f12866e.f12856a);
            this.f12864c--;
            this.f12865d = new j(k10, f6);
        }
    }

    public final void h(byte[] bArr, int i10, int i11, int i12) {
        int k10 = k(i10);
        int i13 = k10 + i12;
        int i14 = this.f12863b;
        RandomAccessFile randomAccessFile = this.f12862a;
        if (i13 <= i14) {
            randomAccessFile.seek(k10);
            randomAccessFile.readFully(bArr, i11, i12);
            return;
        }
        int i15 = i14 - k10;
        randomAccessFile.seek(k10);
        randomAccessFile.readFully(bArr, i11, i15);
        randomAccessFile.seek(16L);
        randomAccessFile.readFully(bArr, i11 + i15, i12 - i15);
    }

    public final void i(int i10, int i11, byte[] bArr) {
        int k10 = k(i10);
        int i12 = k10 + i11;
        int i13 = this.f12863b;
        RandomAccessFile randomAccessFile = this.f12862a;
        if (i12 <= i13) {
            randomAccessFile.seek(k10);
            randomAccessFile.write(bArr, 0, i11);
            return;
        }
        int i14 = i13 - k10;
        randomAccessFile.seek(k10);
        randomAccessFile.write(bArr, 0, i14);
        randomAccessFile.seek(16L);
        randomAccessFile.write(bArr, i14, i11 - i14);
    }

    public final int j() {
        if (this.f12864c == 0) {
            return 16;
        }
        j jVar = this.f12866e;
        int i10 = jVar.f12856a;
        int i11 = this.f12865d.f12856a;
        return i10 >= i11 ? (i10 - i11) + 4 + jVar.f12857b + 16 : (((i10 + 4) + jVar.f12857b) + this.f12863b) - i11;
    }

    public final int k(int i10) {
        int i11 = this.f12863b;
        return i10 < i11 ? i10 : (i10 + 16) - i11;
    }

    public final void l(int i10, int i11, int i12, int i13) {
        int[] iArr = {i10, i11, i12, i13};
        int i14 = 0;
        int i15 = 0;
        while (true) {
            byte[] bArr = this.f12867f;
            if (i14 >= 4) {
                RandomAccessFile randomAccessFile = this.f12862a;
                randomAccessFile.seek(0L);
                randomAccessFile.write(bArr);
                return;
            } else {
                m(i15, iArr[i14], bArr);
                i15 += 4;
                i14++;
            }
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m.class.getSimpleName());
        sb2.append("[fileLength=");
        sb2.append(this.f12863b);
        sb2.append(", size=");
        sb2.append(this.f12864c);
        sb2.append(", first=");
        sb2.append(this.f12865d);
        sb2.append(", last=");
        sb2.append(this.f12866e);
        sb2.append(", element lengths=[");
        try {
            c(new i(sb2));
        } catch (IOException e10) {
            f12861g.log(Level.WARNING, "read error", (Throwable) e10);
        }
        sb2.append("]]");
        return sb2.toString();
    }
}
