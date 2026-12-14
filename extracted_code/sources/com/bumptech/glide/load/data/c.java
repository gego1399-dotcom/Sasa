package com.bumptech.glide.load.data;

import java.io.FileOutputStream;
import java.io.OutputStream;

/* loaded from: classes3.dex */
public final class c extends OutputStream {

    /* renamed from: a, reason: collision with root package name */
    public final FileOutputStream f25524a;

    /* renamed from: b, reason: collision with root package name */
    public byte[] f25525b;

    /* renamed from: c, reason: collision with root package name */
    public final F6.f f25526c;

    /* renamed from: d, reason: collision with root package name */
    public int f25527d;

    public c(FileOutputStream fileOutputStream, F6.f fVar) {
        this.f25524a = fileOutputStream;
        this.f25526c = fVar;
        this.f25525b = (byte[]) fVar.o(65536, byte[].class);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        FileOutputStream fileOutputStream = this.f25524a;
        try {
            flush();
            fileOutputStream.close();
            byte[] bArr = this.f25525b;
            if (bArr != null) {
                this.f25526c.s(bArr);
                this.f25525b = null;
            }
        } catch (Throwable th2) {
            fileOutputStream.close();
            throw th2;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
        int i10 = this.f25527d;
        FileOutputStream fileOutputStream = this.f25524a;
        if (i10 > 0) {
            fileOutputStream.write(this.f25525b, 0, i10);
            this.f25527d = 0;
        }
        fileOutputStream.flush();
    }

    @Override // java.io.OutputStream
    public final void write(int i10) {
        byte[] bArr = this.f25525b;
        int i11 = this.f25527d;
        int i12 = i11 + 1;
        this.f25527d = i12;
        bArr[i11] = (byte) i10;
        if (i12 != bArr.length || i12 <= 0) {
            return;
        }
        this.f25524a.write(bArr, 0, i12);
        this.f25527d = 0;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i10, int i11) {
        int i12 = 0;
        do {
            int i13 = i11 - i12;
            int i14 = i10 + i12;
            int i15 = this.f25527d;
            FileOutputStream fileOutputStream = this.f25524a;
            if (i15 == 0 && i13 >= this.f25525b.length) {
                fileOutputStream.write(bArr, i14, i13);
                return;
            }
            int min = Math.min(i13, this.f25525b.length - i15);
            System.arraycopy(bArr, i14, this.f25525b, this.f25527d, min);
            int i16 = this.f25527d + min;
            this.f25527d = i16;
            i12 += min;
            byte[] bArr2 = this.f25525b;
            if (i16 == bArr2.length && i16 > 0) {
                fileOutputStream.write(bArr2, 0, i16);
                this.f25527d = 0;
            }
        } while (i12 < i11);
    }
}
