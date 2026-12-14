package k2;

import java.io.DataOutputStream;
import java.io.FilterOutputStream;
import java.io.OutputStream;
import java.nio.ByteOrder;

/* renamed from: k2.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4003c extends FilterOutputStream {

    /* renamed from: a, reason: collision with root package name */
    public final DataOutputStream f50318a;

    /* renamed from: b, reason: collision with root package name */
    public ByteOrder f50319b;

    public C4003c(OutputStream outputStream, ByteOrder byteOrder) {
        super(outputStream);
        this.f50318a = new DataOutputStream(outputStream);
        this.f50319b = byteOrder;
    }

    public final void a(int i10) {
        this.f50318a.write(i10);
    }

    public final void b(int i10) {
        ByteOrder byteOrder = this.f50319b;
        ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
        DataOutputStream dataOutputStream = this.f50318a;
        if (byteOrder == byteOrder2) {
            dataOutputStream.write(i10 & 255);
            dataOutputStream.write((i10 >>> 8) & 255);
            dataOutputStream.write((i10 >>> 16) & 255);
            dataOutputStream.write((i10 >>> 24) & 255);
            return;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            dataOutputStream.write((i10 >>> 24) & 255);
            dataOutputStream.write((i10 >>> 16) & 255);
            dataOutputStream.write((i10 >>> 8) & 255);
            dataOutputStream.write(i10 & 255);
        }
    }

    public final void c(short s6) {
        ByteOrder byteOrder = this.f50319b;
        ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
        DataOutputStream dataOutputStream = this.f50318a;
        if (byteOrder == byteOrder2) {
            dataOutputStream.write(s6 & 255);
            dataOutputStream.write((s6 >>> 8) & 255);
        } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
            dataOutputStream.write((s6 >>> 8) & 255);
            dataOutputStream.write(s6 & 255);
        }
    }

    public final void d(long j10) {
        if (j10 > 4294967295L) {
            throw new IllegalArgumentException("val is larger than the maximum value of a 32-bit unsigned integer");
        }
        b((int) j10);
    }

    public final void e(int i10) {
        if (i10 > 65535) {
            throw new IllegalArgumentException("val is larger than the maximum value of a 16-bit unsigned integer");
        }
        c((short) i10);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr) {
        this.f50318a.write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i10, int i11) {
        this.f50318a.write(bArr, i10, i11);
    }
}
