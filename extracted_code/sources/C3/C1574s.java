package c3;

import F2.InterfaceC0375h;
import android.net.Uri;
import java.util.Map;

/* renamed from: c3.s, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1574s implements InterfaceC0375h {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0375h f23507a;

    /* renamed from: b, reason: collision with root package name */
    public final int f23508b;

    /* renamed from: c, reason: collision with root package name */
    public final T f23509c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f23510d;

    /* renamed from: e, reason: collision with root package name */
    public int f23511e;

    public C1574s(InterfaceC0375h interfaceC0375h, int i10, T t9) {
        P4.y.k(i10 > 0);
        this.f23507a = interfaceC0375h;
        this.f23508b = i10;
        this.f23509c = t9;
        this.f23510d = new byte[1];
        this.f23511e = i10;
    }

    @Override // F2.InterfaceC0375h
    public final void close() {
        throw new UnsupportedOperationException();
    }

    @Override // F2.InterfaceC0375h
    public final long d(F2.l lVar) {
        throw new UnsupportedOperationException();
    }

    @Override // F2.InterfaceC0375h
    public final Uri getUri() {
        return this.f23507a.getUri();
    }

    @Override // F2.InterfaceC0375h
    public final Map n() {
        return this.f23507a.n();
    }

    @Override // F2.InterfaceC0375h
    public final void o(F2.F f6) {
        f6.getClass();
        this.f23507a.o(f6);
    }

    @Override // z2.InterfaceC5383i
    public final int read(byte[] bArr, int i10, int i11) {
        int i12 = this.f23511e;
        InterfaceC0375h interfaceC0375h = this.f23507a;
        if (i12 == 0) {
            byte[] bArr2 = this.f23510d;
            int i13 = 0;
            if (interfaceC0375h.read(bArr2, 0, 1) != -1) {
                int i14 = (bArr2[0] & 255) << 4;
                if (i14 != 0) {
                    byte[] bArr3 = new byte[i14];
                    int i15 = i14;
                    while (i15 > 0) {
                        int read = interfaceC0375h.read(bArr3, i13, i15);
                        if (read != -1) {
                            i13 += read;
                            i15 -= read;
                        }
                    }
                    while (i14 > 0 && bArr3[i14 - 1] == 0) {
                        i14--;
                    }
                    if (i14 > 0) {
                        C2.y yVar = new C2.y(i14, bArr3);
                        T t9 = this.f23509c;
                        long max = !t9.f23318l ? t9.f23315i : Math.max(t9.m.w(true), t9.f23315i);
                        int a2 = yVar.a();
                        k3.F f6 = t9.f23317k;
                        f6.getClass();
                        f6.c(a2, yVar);
                        f6.d(max, 1, a2, 0, null);
                        t9.f23318l = true;
                    }
                }
                this.f23511e = this.f23508b;
            }
            return -1;
        }
        int read2 = interfaceC0375h.read(bArr, i10, Math.min(this.f23511e, i11));
        if (read2 != -1) {
            this.f23511e -= read2;
        }
        return read2;
    }
}
