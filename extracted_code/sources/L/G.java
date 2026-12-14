package L;

import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import h0.P0;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import p0.C4557b;
import q0.AbstractC4625h;
import q0.C4624g;
import q0.InterfaceC4620c;
import q0.InterfaceC4622e;
import q0.InterfaceC4623f;
import y.C5253K;
import y.T;

/* loaded from: classes3.dex */
public final class G implements InterfaceC4623f, InterfaceC4620c {

    /* renamed from: a, reason: collision with root package name */
    public final C4624g f9414a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC4620c f9415b;

    /* renamed from: c, reason: collision with root package name */
    public final C5253K f9416c;

    public G(InterfaceC4623f interfaceC4623f, Map map, InterfaceC4620c interfaceC4620c) {
        B9.e eVar = new B9.e(17, interfaceC4623f);
        P0 p02 = AbstractC4625h.f54237a;
        this.f9414a = new C4624g(map, eVar);
        this.f9415b = interfaceC4620c;
        C5253K c5253k = T.f57899a;
        this.f9416c = new C5253K();
    }

    @Override // q0.InterfaceC4623f
    public final InterfaceC4622e a(String str, Function0 function0) {
        return this.f9414a.a(str, function0);
    }

    @Override // q0.InterfaceC4620c
    public final void b(Object obj, C4557b c4557b, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-858296452);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.h(obj) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.h(c4557b) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s.h(this) ? 256 : 128;
        }
        if (c3507s.N(i11 & 1, (i11 & 147) != 146)) {
            this.f9415b.b(obj, c4557b, c3507s, i11 & 126);
            boolean h6 = c3507s.h(this) | c3507s.h(obj);
            Object K5 = c3507s.K();
            if (h6 || K5 == C3498n.f45850a) {
                K5 = new B.M(18, this, obj);
                c3507s.g0(K5);
            }
            C3474b.d(obj, (Function1) K5, c3507s);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new D9.h(this, obj, c4557b, i10, 6);
        }
    }

    @Override // q0.InterfaceC4620c
    public final void c(Object obj) {
        this.f9415b.c(obj);
    }

    @Override // q0.InterfaceC4623f
    public final boolean d(Object obj) {
        return this.f9414a.d(obj);
    }

    @Override // q0.InterfaceC4623f
    public final Map e() {
        C5253K c5253k = this.f9416c;
        Object[] objArr = c5253k.f57877b;
        long[] jArr = c5253k.f57876a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            this.f9415b.c(objArr[(i10 << 3) + i12]);
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    }
                }
                if (i10 == length) {
                    break;
                }
                i10++;
            }
        }
        return this.f9414a.e();
    }

    @Override // q0.InterfaceC4623f
    public final Object f(String str) {
        return this.f9414a.f(str);
    }
}
