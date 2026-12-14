package v9;

import S0.AbstractC0880o;
import S0.C0871h0;
import S0.F0;
import androidx.compose.ui.node.LayoutNode;
import dl.E0;
import gl.l0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import t0.AbstractC4836q;
import w9.C5092c;
import y.C5253K;
import y0.InterfaceC5287e;
import z9.C5407d;
import z9.InterfaceC5406c;

/* loaded from: classes3.dex */
public final /* synthetic */ class x extends kotlin.jvm.internal.i implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56783a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x(int i10, Object obj, Class cls, String str, String str2, int i11, int i12) {
        super(i10, i11, cls, obj, str, str2);
        this.f56783a = i12;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object value;
        Object value2;
        Object value3;
        C0871h0 c0871h0;
        switch (this.f56783a) {
            case 0:
                l0 l0Var = ((J9.t) this.receiver).f8390z.f8410g;
                do {
                    value = l0Var.getValue();
                } while (!l0Var.h(value, J9.u.a((J9.u) value, false, null, 31743)));
            case 1:
                l0 l0Var2 = ((J9.t) this.receiver).f8390z.f8410g;
                do {
                    value2 = l0Var2.getValue();
                } while (!l0Var2.h(value2, J9.u.a((J9.u) value2, false, null, 30719)));
            case 2:
                x9.e eVar = (x9.e) this.receiver;
                InterfaceC5406c interfaceC5406c = eVar.f57494A;
                E0 e02 = eVar.f57498E;
                if (e02 != null) {
                    e02.b(null);
                }
                l0 l0Var3 = eVar.f57496C;
                l0Var3.j(null, G9.e.a((G9.e) l0Var3.getValue(), false));
                C5407d c5407d = (C5407d) interfaceC5406c;
                l0 l0Var4 = c5407d.f59073c;
                do {
                    value3 = l0Var4.getValue();
                } while (!l0Var4.h(value3, null));
                c5407d.b(null);
                break;
            case 3:
                ((C5092c) this.receiver).x();
                break;
            default:
                y0.h hVar = (y0.h) this.receiver;
                C5253K c5253k = hVar.f57988c;
                C5253K c5253k2 = hVar.f57989d;
                y0.l lVar = hVar.f57986a;
                y0.x xVar = lVar.f58001h;
                if (xVar == null) {
                    Object[] objArr = c5253k2.f57877b;
                    long[] jArr = c5253k2.f57876a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i10 = 0;
                        while (true) {
                            long j10 = jArr[i10];
                            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i11 = 8 - ((~(i10 - length)) >>> 31);
                                for (int i12 = 0; i12 < i11; i12++) {
                                    if ((j10 & 255) < 128) {
                                        ((InterfaceC5287e) objArr[(i10 << 3) + i12]).U(y0.u.f58025d);
                                    }
                                    j10 >>= 8;
                                }
                                if (i11 != 8) {
                                }
                            }
                            if (i10 != length) {
                                i10++;
                            }
                        }
                    }
                } else if (xVar.n) {
                    if (c5253k.c(xVar)) {
                        xVar.N0();
                    }
                    y0.u M02 = xVar.M0();
                    if (!xVar.f54998a.n) {
                        P0.a.b("visitAncestors called on an unattached node");
                    }
                    AbstractC4836q abstractC4836q = xVar.f54998a;
                    LayoutNode g8 = AbstractC0880o.g(xVar);
                    int i13 = 0;
                    while (g8 != null) {
                        if ((((AbstractC4836q) g8.f20938E.f14820g).f55001d & 5120) != 0) {
                            while (abstractC4836q != null) {
                                int i14 = abstractC4836q.f55000c;
                                if ((i14 & 5120) != 0) {
                                    if ((i14 & 1024) != 0) {
                                        i13++;
                                    }
                                    if ((abstractC4836q instanceof InterfaceC5287e) && c5253k2.c(abstractC4836q)) {
                                        if (i13 <= 1) {
                                            ((InterfaceC5287e) abstractC4836q).U(M02);
                                        } else {
                                            ((InterfaceC5287e) abstractC4836q).U(y0.u.f58023b);
                                        }
                                        c5253k2.l(abstractC4836q);
                                    }
                                }
                                abstractC4836q = abstractC4836q.f55002e;
                            }
                        }
                        g8 = g8.v();
                        abstractC4836q = (g8 == null || (c0871h0 = g8.f20938E) == null) ? null : (F0) c0871h0.f14819f;
                    }
                    Object[] objArr2 = c5253k2.f57877b;
                    long[] jArr2 = c5253k2.f57876a;
                    int length2 = jArr2.length - 2;
                    if (length2 >= 0) {
                        int i15 = 0;
                        while (true) {
                            long j11 = jArr2[i15];
                            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i16 = 8 - ((~(i15 - length2)) >>> 31);
                                for (int i17 = 0; i17 < i16; i17++) {
                                    if ((j11 & 255) < 128) {
                                        ((InterfaceC5287e) objArr2[(i15 << 3) + i17]).U(y0.u.f58025d);
                                    }
                                    j11 >>= 8;
                                }
                                if (i16 != 8) {
                                }
                            }
                            if (i15 != length2) {
                                i15++;
                            }
                        }
                    }
                }
                if (lVar.f58001h == null || lVar.f57996c.M0() == y0.u.f58025d) {
                    lVar.d();
                }
                c5253k.b();
                c5253k2.b();
                hVar.f57990e = false;
                break;
        }
        return Unit.INSTANCE;
    }
}
