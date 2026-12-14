package D;

import M0.C0596o;
import a1.InterfaceC1098A;
import android.view.KeyEvent;
import dl.InterfaceC3061p0;
import kotlin.jvm.functions.Function0;
import y.C5245C;

/* loaded from: classes3.dex */
public final class C extends AbstractC0236i {

    /* renamed from: K, reason: collision with root package name */
    public final C5245C f2807K;

    /* renamed from: L, reason: collision with root package name */
    public final C5245C f2808L;

    public C(G.j jVar, Function0 function0) {
        super(jVar, null, false, true, null, null, function0);
        int i10 = y.r.f57943a;
        this.f2807K = new C5245C(6);
        this.f2808L = new C5245C(6);
    }

    @Override // t0.AbstractC4836q
    public final void E0() {
        X0();
    }

    @Override // D.AbstractC0236i
    public final void N0(InterfaceC1098A interfaceC1098A) {
    }

    @Override // D.AbstractC0236i
    public final M0.O O0() {
        C0239l c0239l = new C0239l(1, this);
        C0596o c0596o = M0.J.f9948a;
        return new M0.O(null, null, c0239l);
    }

    @Override // D.AbstractC0236i
    public final void T0() {
        X0();
    }

    @Override // D.AbstractC0236i
    public final boolean U0(KeyEvent keyEvent) {
        return false;
    }

    @Override // D.AbstractC0236i
    public final void V0(KeyEvent keyEvent) {
        long E10 = K0.c.E(keyEvent);
        C5245C c5245c = this.f2807K;
        boolean z5 = false;
        if (c5245c.d(E10) != null) {
            InterfaceC3061p0 interfaceC3061p0 = (InterfaceC3061p0) c5245c.d(E10);
            if (interfaceC3061p0 != null) {
                if (interfaceC3061p0.i()) {
                    interfaceC3061p0.b(null);
                } else {
                    z5 = true;
                }
            }
            c5245c.f(E10);
        }
        if (z5) {
            return;
        }
        this.f2932w.invoke();
    }

    public final void X0() {
        char c2;
        long j10;
        long j11;
        long j12;
        char c4;
        long j13;
        C5245C c5245c = this.f2807K;
        Object[] objArr = c5245c.f57838c;
        long[] jArr = c5245c.f57836a;
        int length = jArr.length - 2;
        char c10 = 7;
        long j14 = -9187201950435737472L;
        if (length >= 0) {
            int i10 = 0;
            j11 = 128;
            while (true) {
                long j15 = jArr[i10];
                j12 = 255;
                if ((((~j15) << c10) & j15 & j14) != j14) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    int i12 = 0;
                    while (i12 < i11) {
                        if ((j15 & 255) < 128) {
                            c4 = c10;
                            j13 = j14;
                            ((InterfaceC3061p0) objArr[(i10 << 3) + i12]).b(null);
                        } else {
                            c4 = c10;
                            j13 = j14;
                        }
                        j15 >>= 8;
                        i12++;
                        c10 = c4;
                        j14 = j13;
                    }
                    c2 = c10;
                    j10 = j14;
                    if (i11 != 8) {
                        break;
                    }
                } else {
                    c2 = c10;
                    j10 = j14;
                }
                if (i10 == length) {
                    break;
                }
                i10++;
                c10 = c2;
                j14 = j10;
            }
        } else {
            c2 = 7;
            j10 = -9187201950435737472L;
            j11 = 128;
            j12 = 255;
        }
        c5245c.a();
        C5245C c5245c2 = this.f2808L;
        Object[] objArr2 = c5245c2.f57838c;
        long[] jArr2 = c5245c2.f57836a;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i13 = 0;
            while (true) {
                long j16 = jArr2[i13];
                if ((((~j16) << c2) & j16 & j10) != j10) {
                    int i14 = 8 - ((~(i13 - length2)) >>> 31);
                    for (int i15 = 0; i15 < i14; i15++) {
                        if ((j16 & j12) < j11) {
                            ((A) objArr2[(i13 << 3) + i15]).getClass();
                            throw null;
                        }
                        j16 >>= 8;
                    }
                    if (i14 != 8) {
                        break;
                    }
                }
                if (i13 == length2) {
                    break;
                } else {
                    i13++;
                }
            }
        }
        c5245c2.a();
    }
}
