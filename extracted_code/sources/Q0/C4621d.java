package q0;

import B.C0124a;
import Rh.C;
import com.google.android.recaptcha.internal.I7;
import d1.x;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import h0.P0;
import h0.W;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import mi.K0;
import oi.C4528d;
import oi.C4529e;
import p0.C4557b;
import y.C5252J;
import y.S;

/* renamed from: q0.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4621d implements InterfaceC4620c {

    /* renamed from: e, reason: collision with root package name */
    public static final I7 f54229e = new I7(new x(17), new K0(6));

    /* renamed from: a, reason: collision with root package name */
    public final Map f54230a;

    /* renamed from: b, reason: collision with root package name */
    public final C5252J f54231b;

    /* renamed from: c, reason: collision with root package name */
    public InterfaceC4623f f54232c;

    /* renamed from: d, reason: collision with root package name */
    public final C4528d f54233d;

    public C4621d(Map map) {
        this.f54230a = map;
        long[] jArr = S.f57898a;
        this.f54231b = new C5252J();
        this.f54233d = new C4528d(1, this);
    }

    @Override // q0.InterfaceC4620c
    public final void b(Object obj, C4557b c4557b, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(533563200);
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
            c3507s.Y(obj);
            Object K5 = c3507s.K();
            W w6 = C3498n.f45850a;
            if (K5 == w6) {
                C4528d c4528d = this.f54233d;
                if (!((Boolean) c4528d.invoke(obj)).booleanValue()) {
                    throw new IllegalArgumentException(C.q("Type of the key ", " is not supported. On Android you can only use types which can be stored inside the Bundle.", obj).toString());
                }
                Map map = (Map) this.f54230a.get(obj);
                P0 p02 = AbstractC4625h.f54237a;
                C4626i c4626i = new C4626i(new C4624g(map, c4528d));
                c3507s.g0(c4626i);
                K5 = c4626i;
            }
            C4626i c4626i2 = (C4626i) K5;
            C3474b.b(new C4529e[]{AbstractC4625h.f54237a.a(c4626i2), n4.a.f52145a.a(c4626i2)}, c4557b, c3507s, (i11 & 112) | 8);
            Unit unit = Unit.INSTANCE;
            boolean h6 = c3507s.h(this) | c3507s.h(obj) | c3507s.h(c4626i2);
            Object K9 = c3507s.K();
            if (h6 || K9 == w6) {
                K9 = new C0124a(this, obj, c4626i2, 22);
                c3507s.g0(K9);
            }
            C3474b.d(unit, (Function1) K9, c3507s);
            if (c3507s.f45949y && c3507s.f45913G.f45974i == c3507s.f45950z) {
                c3507s.f45950z = -1;
                c3507s.f45949y = false;
            }
            c3507s.p(false);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new D9.h(this, obj, c4557b, i10, 15);
        }
    }

    @Override // q0.InterfaceC4620c
    public final void c(Object obj) {
        if (this.f54231b.k(obj) == null) {
            this.f54230a.remove(obj);
        }
    }
}
