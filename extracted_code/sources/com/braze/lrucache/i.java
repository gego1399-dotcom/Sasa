package com.braze.lrucache;

import java.io.Closeable;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import org.chromium.net.impl.JavaUploadDataSinkBase;

/* loaded from: classes.dex */
public final class i implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    public final FileInputStream f24614a;

    /* renamed from: b, reason: collision with root package name */
    public final Charset f24615b;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f24616c;

    /* renamed from: d, reason: collision with root package name */
    public int f24617d;

    /* renamed from: e, reason: collision with root package name */
    public int f24618e;

    public i(FileInputStream fileInputStream, Charset charset) {
        charset.getClass();
        if (!charset.equals(j.f24619a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f24614a = fileInputStream;
        this.f24615b = charset;
        this.f24616c = new byte[JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE];
    }

    public final String a() {
        int i10;
        synchronized (this.f24614a) {
            try {
                byte[] bArr = this.f24616c;
                if (bArr == null) {
                    throw new IOException("LineReader is closed");
                }
                if (this.f24617d >= this.f24618e) {
                    int read = this.f24614a.read(bArr, 0, bArr.length);
                    if (read == -1) {
                        throw new EOFException();
                    }
                    this.f24617d = 0;
                    this.f24618e = read;
                }
                for (int i11 = this.f24617d; i11 != this.f24618e; i11++) {
                    byte[] bArr2 = this.f24616c;
                    if (bArr2[i11] == 10) {
                        int i12 = this.f24617d;
                        if (i11 != i12) {
                            i10 = i11 - 1;
                            if (bArr2[i10] == 13) {
                                String str = new String(bArr2, i12, i10 - i12, this.f24615b.name());
                                this.f24617d = i11 + 1;
                                return str;
                            }
                        }
                        i10 = i11;
                        String str2 = new String(bArr2, i12, i10 - i12, this.f24615b.name());
                        this.f24617d = i11 + 1;
                        return str2;
                    }
                }
                h hVar = new h(this, (this.f24618e - this.f24617d) + 80);
                while (true) {
                    byte[] bArr3 = this.f24616c;
                    int i13 = this.f24617d;
                    hVar.write(bArr3, i13, this.f24618e - i13);
                    this.f24618e = -1;
                    FileInputStream fileInputStream = this.f24614a;
                    byte[] bArr4 = this.f24616c;
                    int read2 = fileInputStream.read(bArr4, 0, bArr4.length);
                    if (read2 == -1) {
                        throw new EOFException();
                    }
                    this.f24617d = 0;
                    this.f24618e = read2;
                    for (int i14 = 0; i14 != this.f24618e; i14++) {
                        byte[] bArr5 = this.f24616c;
                        if (bArr5[i14] == 10) {
                            int i15 = this.f24617d;
                            if (i14 != i15) {
                                hVar.write(bArr5, i15, i14 - i15);
                            }
                            this.f24617d = i14 + 1;
                            return hVar.toString();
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
        synchronized (this.f24614a) {
            try {
                if (this.f24616c != null) {
                    this.f24616c = null;
                    this.f24614a.close();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
