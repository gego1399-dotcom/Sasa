package A6;

import java.io.Closeable;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import org.chromium.net.impl.JavaUploadDataSinkBase;

/* loaded from: classes3.dex */
public final class g implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    public final FileInputStream f678a;

    /* renamed from: b, reason: collision with root package name */
    public final Charset f679b;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f680c;

    /* renamed from: d, reason: collision with root package name */
    public int f681d;

    /* renamed from: e, reason: collision with root package name */
    public int f682e;

    public g(FileInputStream fileInputStream, Charset charset) {
        if (charset == null) {
            throw null;
        }
        if (!charset.equals(h.f683a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f678a = fileInputStream;
        this.f679b = charset;
        this.f680c = new byte[JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE];
    }

    public final String a() {
        int i10;
        synchronized (this.f678a) {
            try {
                byte[] bArr = this.f680c;
                if (bArr == null) {
                    throw new IOException("LineReader is closed");
                }
                if (this.f681d >= this.f682e) {
                    int read = this.f678a.read(bArr, 0, bArr.length);
                    if (read == -1) {
                        throw new EOFException();
                    }
                    this.f681d = 0;
                    this.f682e = read;
                }
                for (int i11 = this.f681d; i11 != this.f682e; i11++) {
                    byte[] bArr2 = this.f680c;
                    if (bArr2[i11] == 10) {
                        int i12 = this.f681d;
                        if (i11 != i12) {
                            i10 = i11 - 1;
                            if (bArr2[i10] == 13) {
                                String str = new String(bArr2, i12, i10 - i12, this.f679b.name());
                                this.f681d = i11 + 1;
                                return str;
                            }
                        }
                        i10 = i11;
                        String str2 = new String(bArr2, i12, i10 - i12, this.f679b.name());
                        this.f681d = i11 + 1;
                        return str2;
                    }
                }
                f fVar = new f(this, (this.f682e - this.f681d) + 80);
                while (true) {
                    byte[] bArr3 = this.f680c;
                    int i13 = this.f681d;
                    fVar.write(bArr3, i13, this.f682e - i13);
                    this.f682e = -1;
                    FileInputStream fileInputStream = this.f678a;
                    byte[] bArr4 = this.f680c;
                    int read2 = fileInputStream.read(bArr4, 0, bArr4.length);
                    if (read2 == -1) {
                        throw new EOFException();
                    }
                    this.f681d = 0;
                    this.f682e = read2;
                    for (int i14 = 0; i14 != this.f682e; i14++) {
                        byte[] bArr5 = this.f680c;
                        if (bArr5[i14] == 10) {
                            int i15 = this.f681d;
                            if (i14 != i15) {
                                fVar.write(bArr5, i15, i14 - i15);
                            }
                            this.f681d = i14 + 1;
                            return fVar.toString();
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.f678a) {
            try {
                if (this.f680c != null) {
                    this.f680c = null;
                    this.f678a.close();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
