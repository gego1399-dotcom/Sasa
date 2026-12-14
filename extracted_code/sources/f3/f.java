package F3;

import C2.y;
import java.io.EOFException;
import k3.o;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final g f4911a = new g();

    /* renamed from: b, reason: collision with root package name */
    public final y f4912b = new y(0, new byte[65025]);

    /* renamed from: c, reason: collision with root package name */
    public int f4913c = -1;

    /* renamed from: d, reason: collision with root package name */
    public int f4914d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f4915e;

    public final int a(int i10) {
        int i11;
        int i12 = 0;
        this.f4914d = 0;
        do {
            int i13 = this.f4914d;
            int i14 = i10 + i13;
            g gVar = this.f4911a;
            if (i14 >= gVar.f4918c) {
                break;
            }
            int[] iArr = gVar.f4921f;
            this.f4914d = i13 + 1;
            i11 = iArr[i14];
            i12 += i11;
        } while (i11 == 255);
        return i12;
    }

    public final boolean b(o oVar) {
        int i10;
        P4.y.x(oVar != null);
        boolean z5 = this.f4915e;
        y yVar = this.f4912b;
        if (z5) {
            this.f4915e = false;
            yVar.J(0);
        }
        while (!this.f4915e) {
            int i11 = this.f4913c;
            g gVar = this.f4911a;
            if (i11 < 0) {
                if (gVar.b(oVar, -1L) && gVar.a(oVar, true)) {
                    int i12 = gVar.f4919d;
                    if ((gVar.f4916a & 1) == 1 && yVar.f2401c == 0) {
                        i12 += a(0);
                        i10 = this.f4914d;
                    } else {
                        i10 = 0;
                    }
                    try {
                        oVar.z(i12);
                        this.f4913c = i10;
                    } catch (EOFException unused) {
                    }
                }
                return false;
            }
            int a2 = a(this.f4913c);
            int i13 = this.f4913c + this.f4914d;
            if (a2 > 0) {
                yVar.c(yVar.f2401c + a2);
                try {
                    oVar.readFully(yVar.f2399a, yVar.f2401c, a2);
                    yVar.L(yVar.f2401c + a2);
                    this.f4915e = gVar.f4921f[i13 + (-1)] != 255;
                } catch (EOFException unused2) {
                    return false;
                }
            }
            if (i13 == gVar.f4918c) {
                i13 = -1;
            }
            this.f4913c = i13;
        }
        return true;
    }
}
