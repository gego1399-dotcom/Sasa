package com.bumptech.glide.load.data;

import j$.io.DesugarInputStream;
import j$.io.InputStreamRetargetInterface;
import java.io.FilterInputStream;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes3.dex */
public final class i extends FilterInputStream implements InputStreamRetargetInterface {

    /* renamed from: c, reason: collision with root package name */
    public static final byte[] f25531c = {-1, -31, 0, 28, 69, 120, 105, 102, 0, 0, 77, 77, 0, 0, 0, 0, 0, 8, 0, 1, 1, 18, 0, 2, 0, 0, 0, 1, 0};

    /* renamed from: d, reason: collision with root package name */
    public static final int f25532d = 31;

    /* renamed from: a, reason: collision with root package name */
    public final byte f25533a;

    /* renamed from: b, reason: collision with root package name */
    public int f25534b;

    public i(int i10, InputStream inputStream) {
        super(inputStream);
        if (i10 < -1 || i10 > 8) {
            throw new IllegalArgumentException(j0.f.f(i10, "Cannot add invalid orientation: "));
        }
        this.f25533a = (byte) i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void mark(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() {
        int i10;
        int i11 = this.f25534b;
        int read = (i11 < 2 || i11 > (i10 = f25532d)) ? super.read() : i11 == i10 ? this.f25533a : f25531c[i11 - 2] & 255;
        if (read != -1) {
            this.f25534b++;
        }
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void reset() {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j10) {
        long skip = super.skip(j10);
        if (skip > 0) {
            this.f25534b = (int) (this.f25534b + skip);
        }
        return skip;
    }

    @Override // java.io.InputStream, j$.io.InputStreamRetargetInterface
    public /* synthetic */ long transferTo(OutputStream outputStream) {
        return DesugarInputStream.transferTo(this, outputStream);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) {
        int i12;
        int i13 = this.f25534b;
        int i14 = f25532d;
        if (i13 > i14) {
            i12 = super.read(bArr, i10, i11);
        } else if (i13 == i14) {
            bArr[i10] = this.f25533a;
            i12 = 1;
        } else if (i13 < 2) {
            i12 = super.read(bArr, i10, 2 - i13);
        } else {
            int min = Math.min(i14 - i13, i11);
            System.arraycopy(f25531c, this.f25534b - 2, bArr, i10, min);
            i12 = min;
        }
        if (i12 > 0) {
            this.f25534b += i12;
        }
        return i12;
    }
}
