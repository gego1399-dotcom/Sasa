package S0;

import Q0.InterfaceC0718y;
import a1.InterfaceC1114n;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.AndroidComposeView;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import t0.AbstractC4836q;
import t0.InterfaceC4835p;
import y.AbstractC5256N;
import y.C5247E;
import y0.InterfaceC5287e;

/* loaded from: classes3.dex */
public abstract class l0 {

    /* renamed from: a, reason: collision with root package name */
    public static final C5247E f14860a;

    static {
        C5247E c5247e = AbstractC5256N.f57892a;
        f14860a = new C5247E();
    }

    public static final void a(AbstractC4836q abstractC4836q, int i10, int i11) {
        if (!(abstractC4836q instanceof AbstractC0881p)) {
            b(abstractC4836q, i10 & abstractC4836q.f55000c, i11);
            return;
        }
        AbstractC0881p abstractC0881p = (AbstractC0881p) abstractC4836q;
        int i12 = abstractC0881p.f14867o;
        b(abstractC4836q, i12 & i10, i11);
        int i13 = (~i12) & i10;
        for (AbstractC4836q abstractC4836q2 = abstractC0881p.f14868p; abstractC4836q2 != null; abstractC4836q2 = abstractC4836q2.f55003f) {
            a(abstractC4836q2, i13, i11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(AbstractC4836q abstractC4836q, int i10, int i11) {
        if (i11 != 0 || abstractC4836q.z0()) {
            if ((i10 & 2) != 0 && (abstractC4836q instanceof C)) {
                AbstractC0882q.j((C) abstractC4836q);
                if (i11 == 2) {
                    AbstractC0880o.e(abstractC4836q, 2).c1();
                }
            }
            if ((i10 & 128) != 0 && (abstractC4836q instanceof B) && i11 != 2) {
                AbstractC0880o.g(abstractC4836q).F();
            }
            if ((i10 & 256) != 0 && (abstractC4836q instanceof InterfaceC0884t)) {
                if (i11 == 1) {
                    LayoutNode g8 = AbstractC0880o.g(abstractC4836q);
                    g8.f0(g8.f20948O + 1);
                } else if (i11 == 2) {
                    AbstractC0880o.g(abstractC4836q).f0(r0.f20948O - 1);
                }
                if (i11 != 2) {
                    LayoutNode g9 = AbstractC0880o.g(abstractC4836q);
                    if (g9.f20948O != 0 && !g9.p() && !g9.q() && !g9.f20947N) {
                        AndroidComposeView androidComposeView = (AndroidComposeView) N.a(g9);
                        Y.i iVar = androidComposeView.f21034O.f14743e;
                        iVar.getClass();
                        if (g9.f20948O > 0) {
                            ((j0.e) iVar.f18534a).b(g9);
                            g9.f20947N = true;
                        }
                        androidComposeView.C(null);
                    }
                }
            }
            if ((i10 & 4) != 0 && (abstractC4836q instanceof InterfaceC0883s)) {
                AbstractC0882q.i((InterfaceC0883s) abstractC4836q);
            }
            if ((i10 & 8) != 0 && (abstractC4836q instanceof D0)) {
                AbstractC0880o.g(abstractC4836q).f20964q = true;
            }
            if ((i10 & 64) != 0 && (abstractC4836q instanceof x0)) {
                O o3 = AbstractC0880o.g((x0) abstractC4836q).f20939F;
                o3.f14690p.f14771q = true;
                X x10 = o3.f14691q;
                if (x10 != null) {
                    x10.f14733v = true;
                }
            }
            if ((i10 & 2048) != 0 && (abstractC4836q instanceof y0.p)) {
                y0.p pVar = (y0.p) abstractC4836q;
                C0870h.f14813b = null;
                pVar.h0(C0870h.f14812a);
                if (C0870h.f14813b != null) {
                    AbstractC4836q abstractC4836q2 = (AbstractC4836q) pVar;
                    if (!abstractC4836q2.f54998a.n) {
                        P0.a.b("visitChildren called on an unattached node");
                    }
                    j0.e eVar = new j0.e(new AbstractC4836q[16]);
                    AbstractC4836q abstractC4836q3 = abstractC4836q2.f54998a;
                    AbstractC4836q abstractC4836q4 = abstractC4836q3.f55003f;
                    if (abstractC4836q4 == null) {
                        AbstractC0880o.a(eVar, abstractC4836q3);
                    } else {
                        eVar.b(abstractC4836q4);
                    }
                    while (true) {
                        int i12 = eVar.f49737c;
                        if (i12 == 0) {
                            break;
                        }
                        AbstractC4836q abstractC4836q5 = (AbstractC4836q) eVar.n(i12 - 1);
                        if ((abstractC4836q5.f55001d & 1024) == 0) {
                            AbstractC0880o.a(eVar, abstractC4836q5);
                        } else {
                            while (true) {
                                if (abstractC4836q5 == null) {
                                    break;
                                }
                                if ((abstractC4836q5.f55000c & 1024) != 0) {
                                    j0.e eVar2 = null;
                                    while (abstractC4836q5 != null) {
                                        if (abstractC4836q5 instanceof y0.x) {
                                            y0.x xVar = (y0.x) abstractC4836q5;
                                            y0.h hVar = ((y0.l) AbstractC0880o.h(xVar).getFocusOwner()).f57997d;
                                            if (hVar.f57988c.a(xVar)) {
                                                hVar.a();
                                            }
                                        } else if ((abstractC4836q5.f55000c & 1024) != 0 && (abstractC4836q5 instanceof AbstractC0881p)) {
                                            int i13 = 0;
                                            for (AbstractC4836q abstractC4836q6 = ((AbstractC0881p) abstractC4836q5).f14868p; abstractC4836q6 != null; abstractC4836q6 = abstractC4836q6.f55003f) {
                                                if ((abstractC4836q6.f55000c & 1024) != 0) {
                                                    i13++;
                                                    if (i13 == 1) {
                                                        abstractC4836q5 = abstractC4836q6;
                                                    } else {
                                                        if (eVar2 == null) {
                                                            eVar2 = new j0.e(new AbstractC4836q[16]);
                                                        }
                                                        if (abstractC4836q5 != null) {
                                                            eVar2.b(abstractC4836q5);
                                                            abstractC4836q5 = null;
                                                        }
                                                        eVar2.b(abstractC4836q6);
                                                    }
                                                }
                                            }
                                            if (i13 == 1) {
                                            }
                                        }
                                        abstractC4836q5 = AbstractC0880o.b(eVar2);
                                    }
                                } else {
                                    abstractC4836q5 = abstractC4836q5.f55003f;
                                }
                            }
                        }
                    }
                }
            }
            if ((i10 & 4096) == 0 || !(abstractC4836q instanceof InterfaceC5287e)) {
                return;
            }
            InterfaceC5287e interfaceC5287e = (InterfaceC5287e) abstractC4836q;
            y0.h hVar2 = ((y0.l) AbstractC0880o.h(interfaceC5287e).getFocusOwner()).f57997d;
            if (hVar2.f57989d.a(interfaceC5287e)) {
                hVar2.a();
            }
        }
    }

    public static final void c(AbstractC4836q abstractC4836q) {
        if (!abstractC4836q.n) {
            P0.a.b("autoInvalidateUpdatedNode called on unattached node");
        }
        a(abstractC4836q, -1, 0);
    }

    public static final int d(InterfaceC4835p interfaceC4835p) {
        int i10 = interfaceC4835p instanceof InterfaceC0718y ? 3 : 1;
        if (interfaceC4835p instanceof D.Z) {
            i10 |= 4;
        }
        if (interfaceC4835p instanceof InterfaceC1114n) {
            i10 |= 8;
        }
        if (interfaceC4835p instanceof M0.D) {
            i10 |= 16;
        }
        if ((interfaceC4835p instanceof R0.c) || (interfaceC4835p instanceof I.S)) {
            i10 |= 32;
        }
        if (interfaceC4835p instanceof Q0.V) {
            i10 |= 256;
        }
        if (interfaceC4835p instanceof Q0.Y) {
            i10 |= 64;
        }
        return interfaceC4835p instanceof X0.a ? 524288 | i10 : i10;
    }

    public static final int e(AbstractC4836q abstractC4836q) {
        int i10 = abstractC4836q.f55000c;
        if (i10 != 0) {
            return i10;
        }
        Class<?> cls = abstractC4836q.getClass();
        C5247E c5247e = f14860a;
        int d7 = c5247e.d(cls);
        if (d7 >= 0) {
            return c5247e.f57849c[d7];
        }
        int i11 = abstractC4836q instanceof C ? 3 : 1;
        if (abstractC4836q instanceof InterfaceC0883s) {
            i11 |= 4;
        }
        if (abstractC4836q instanceof D0) {
            i11 |= 8;
        }
        if (abstractC4836q instanceof z0) {
            i11 |= 16;
        }
        if (abstractC4836q instanceof R0.e) {
            i11 |= 32;
        }
        if (abstractC4836q instanceof x0) {
            i11 |= 64;
        }
        if (abstractC4836q instanceof B) {
            i11 |= 128;
        }
        if (abstractC4836q instanceof InterfaceC0884t) {
            i11 |= 256;
        }
        if (abstractC4836q instanceof y0.x) {
            i11 |= 1024;
        }
        if (abstractC4836q instanceof y0.p) {
            i11 |= 2048;
        }
        if (abstractC4836q instanceof InterfaceC5287e) {
            i11 |= 4096;
        }
        if (abstractC4836q instanceof K0.d) {
            i11 |= JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        if (abstractC4836q instanceof O0.a) {
            i11 |= 16384;
        }
        if (abstractC4836q instanceof InterfaceC0878m) {
            i11 |= 32768;
        }
        if (abstractC4836q instanceof I0) {
            i11 |= 262144;
        }
        if (abstractC4836q instanceof X0.a) {
            i11 |= 524288;
        }
        c5247e.h(i11, cls);
        return i11;
    }

    public static final int f(AbstractC4836q abstractC4836q) {
        if (!(abstractC4836q instanceof AbstractC0881p)) {
            return e(abstractC4836q);
        }
        AbstractC0881p abstractC0881p = (AbstractC0881p) abstractC4836q;
        int i10 = abstractC0881p.f14867o;
        for (AbstractC4836q abstractC4836q2 = abstractC0881p.f14868p; abstractC4836q2 != null; abstractC4836q2 = abstractC4836q2.f55003f) {
            i10 |= f(abstractC4836q2);
        }
        return i10;
    }

    public static final boolean g(int i10) {
        return (i10 & 128) != 0;
    }
}
