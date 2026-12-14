package k3;

import C2.P;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import z2.AbstractC5399z;
import z2.InterfaceC5383i;

/* loaded from: classes.dex */
public final class k implements o {

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC5383i f50470b;

    /* renamed from: c, reason: collision with root package name */
    public final long f50471c;

    /* renamed from: d, reason: collision with root package name */
    public long f50472d;

    /* renamed from: f, reason: collision with root package name */
    public int f50474f;

    /* renamed from: g, reason: collision with root package name */
    public int f50475g;

    /* renamed from: e, reason: collision with root package name */
    public byte[] f50473e = new byte[65536];

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f50469a = new byte[4096];

    static {
        AbstractC5399z.a("media3.extractor");
    }

    public k(InterfaceC5383i interfaceC5383i, long j10, long j11) {
        this.f50470b = interfaceC5383i;
        this.f50472d = j10;
        this.f50471c = j11;
    }

    public final boolean a(int i10, boolean z5) {
        e(i10);
        int i11 = this.f50475g - this.f50474f;
        while (i11 < i10) {
            int i12 = i10;
            boolean z6 = z5;
            i11 = g(this.f50473e, this.f50474f, i12, i11, z6);
            if (i11 == -1) {
                return false;
            }
            this.f50475g = this.f50474f + i11;
            i10 = i12;
            z5 = z6;
        }
        this.f50474f += i10;
        return true;
    }

    @Override // k3.o
    public final void b(int i10, int i11, byte[] bArr) {
        l(bArr, i10, i11, false);
    }

    public final void e(int i10) {
        int i11 = this.f50474f + i10;
        byte[] bArr = this.f50473e;
        if (i11 > bArr.length) {
            this.f50473e = Arrays.copyOf(this.f50473e, P.j(bArr.length * 2, 65536 + i11, i11 + 524288));
        }
    }

    public final int g(byte[] bArr, int i10, int i11, int i12, boolean z5) {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int read = this.f50470b.read(bArr, i10 + i12, i11 - i12);
        if (read != -1) {
            return i12 + read;
        }
        if (i12 == 0 && z5) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // k3.o
    public final long getLength() {
        return this.f50471c;
    }

    @Override // k3.o
    public final long getPosition() {
        return this.f50472d;
    }

    public final void h(int i10) {
        int i11 = this.f50475g - i10;
        this.f50475g = i11;
        this.f50474f = 0;
        byte[] bArr = this.f50473e;
        byte[] bArr2 = i11 < bArr.length - 524288 ? new byte[65536 + i11] : bArr;
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        this.f50473e = bArr2;
    }

    @Override // k3.o
    public final int j(int i10, int i11, byte[] bArr) {
        k kVar;
        int min;
        e(i11);
        int i12 = this.f50475g;
        int i13 = this.f50474f;
        int i14 = i12 - i13;
        if (i14 == 0) {
            kVar = this;
            min = kVar.g(this.f50473e, i13, i11, 0, true);
            if (min == -1) {
                return -1;
            }
            kVar.f50475g += min;
        } else {
            kVar = this;
            min = Math.min(i11, i14);
        }
        System.arraycopy(kVar.f50473e, kVar.f50474f, bArr, i10, min);
        kVar.f50474f += min;
        return min;
    }

    @Override // k3.o
    public final boolean k(int i10, boolean z5) {
        int min = Math.min(this.f50475g, i10);
        h(min);
        int i11 = min;
        while (i11 < i10 && i11 != -1) {
            byte[] bArr = this.f50469a;
            i11 = g(bArr, -i11, Math.min(i10, bArr.length + i11), i11, z5);
        }
        if (i11 != -1) {
            this.f50472d += i11;
        }
        return i11 != -1;
    }

    @Override // k3.o
    public final boolean l(byte[] bArr, int i10, int i11, boolean z5) {
        if (!a(i11, z5)) {
            return false;
        }
        System.arraycopy(this.f50473e, this.f50474f - i11, bArr, i10, i11);
        return true;
    }

    @Override // k3.o
    public final void p() {
        this.f50474f = 0;
    }

    @Override // k3.o
    public final boolean r(byte[] bArr, int i10, int i11, boolean z5) {
        int min;
        int i12 = this.f50475g;
        if (i12 == 0) {
            min = 0;
        } else {
            min = Math.min(i12, i11);
            System.arraycopy(this.f50473e, 0, bArr, i10, min);
            h(min);
        }
        int i13 = min;
        while (i13 < i11 && i13 != -1) {
            i13 = g(bArr, i10, i11, i13, z5);
        }
        if (i13 != -1) {
            this.f50472d += i13;
        }
        return i13 != -1;
    }

    @Override // z2.InterfaceC5383i
    public final int read(byte[] bArr, int i10, int i11) {
        k kVar;
        int i12 = this.f50475g;
        int i13 = 0;
        if (i12 != 0) {
            int min = Math.min(i12, i11);
            System.arraycopy(this.f50473e, 0, bArr, i10, min);
            h(min);
            i13 = min;
        }
        if (i13 == 0) {
            kVar = this;
            i13 = kVar.g(bArr, i10, i11, 0, true);
        } else {
            kVar = this;
        }
        if (i13 != -1) {
            kVar.f50472d += i13;
        }
        return i13;
    }

    @Override // k3.o
    public final void readFully(byte[] bArr, int i10, int i11) {
        r(bArr, i10, i11, false);
    }

    @Override // k3.o
    public final long u() {
        return this.f50472d + this.f50474f;
    }

    @Override // k3.o
    public final void w(int i10) {
        a(i10, false);
    }

    @Override // k3.o
    public final int x(int i10) {
        k kVar;
        int min = Math.min(this.f50475g, i10);
        h(min);
        if (min == 0) {
            byte[] bArr = this.f50469a;
            kVar = this;
            min = kVar.g(bArr, 0, Math.min(i10, bArr.length), 0, true);
        } else {
            kVar = this;
        }
        if (min != -1) {
            kVar.f50472d += min;
        }
        return min;
    }

    @Override // k3.o
    public final void z(int i10) {
        k(i10, false);
    }
}
