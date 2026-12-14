package Qk;

import A.AbstractC0032a;
import h1.AbstractC3533l;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class a0 {

    /* renamed from: b, reason: collision with root package name */
    public static final a0 f13017b = new a0(X.f13014a);

    /* renamed from: a, reason: collision with root package name */
    public final X f13018a;

    public a0(X x10) {
        this.f13018a = x10;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00fc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x003b A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0021 A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void a(int r13) {
        /*
            Method dump skipped, instructions count: 660
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Qk.a0.a(int):void");
    }

    public static int b(int i10, int i11) {
        if (i10 == 0) {
            a(38);
            throw null;
        }
        if (i11 == 0) {
            a(39);
            throw null;
        }
        if (i10 == 1) {
            if (i11 == 0) {
                a(40);
                throw null;
            }
        } else {
            if (i11 == 1) {
                if (i10 != 0) {
                    return i10;
                }
                a(41);
                throw null;
            }
            if (i10 != i11) {
                throw new AssertionError("Variance conflict: type parameter variance '" + AbstractC0032a.p(i10) + "' and projection kind '" + AbstractC0032a.p(i11) + "' cannot be combined");
            }
            if (i11 == 0) {
                a(42);
                throw null;
            }
        }
        return i11;
    }

    public static int c(int i10, int i11) {
        if (i10 == 2 && i11 == 3) {
            return 3;
        }
        return (i10 == 3 && i11 == 2) ? 2 : 1;
    }

    public static a0 d(AbstractC0744z abstractC0744z) {
        if (abstractC0744z == null) {
            a(6);
            throw null;
        }
        return new a0(S.f13009b.f(abstractC0744z.x(), abstractC0744z.t()));
    }

    public static a0 e(X x10, X x11) {
        if (x10 == null) {
            a(3);
            throw null;
        }
        if (x11 == null) {
            a(4);
            throw null;
        }
        if (x10.e()) {
            x10 = x11;
        } else if (!x11.e()) {
            x10 = new C0737s(x10, x11);
        }
        return new a0(x10);
    }

    public static String h(Object obj) {
        try {
            return obj.toString();
        } catch (Throwable th2) {
            if (Zk.q.f(th2)) {
                throw th2;
            }
            return "[Exception while computing toString(): " + th2 + "]";
        }
    }

    public final X f() {
        X x10 = this.f13018a;
        if (x10 != null) {
            return x10;
        }
        a(8);
        throw null;
    }

    public final AbstractC0744z g(int i10, AbstractC0744z abstractC0744z) {
        if (abstractC0744z == null) {
            a(9);
            throw null;
        }
        if (i10 == 0) {
            a(10);
            throw null;
        }
        if (this.f13018a.e()) {
            return abstractC0744z;
        }
        try {
            AbstractC0744z b7 = j(new V(i10, abstractC0744z), null, 0).b();
            if (b7 != null) {
                return b7;
            }
            a(12);
            throw null;
        } catch (Z e10) {
            return Sk.i.c(Sk.h.UNABLE_TO_SUBSTITUTE_TYPE, e10.getMessage());
        }
    }

    public final AbstractC0744z i(int i10, AbstractC0744z abstractC0744z) {
        if (abstractC0744z == null) {
            a(14);
            throw null;
        }
        if (i10 == 0) {
            a(15);
            throw null;
        }
        U v10 = new V(i10, f().f(i10, abstractC0744z));
        X x10 = this.f13018a;
        if (!x10.e()) {
            try {
                v10 = j(v10, null, 0);
            } catch (Z unused) {
                v10 = null;
            }
        }
        if (x10.a() || x10.b()) {
            boolean b7 = x10.b();
            if (v10 != null) {
                if (!v10.c()) {
                    AbstractC0744z b8 = v10.b();
                    Intrinsics.c(b8, "typeProjection.type");
                    if (c0.c(b8, Vk.b.f17097c)) {
                        int a2 = v10.a();
                        AbstractC3533l.z(a2, "typeProjection.projectionKind");
                        if (a2 == 3) {
                            v10 = new V(a2, (AbstractC0744z) kotlin.jvm.internal.k.m(b8).f17096b);
                        } else if (b7) {
                            v10 = new V(a2, (AbstractC0744z) kotlin.jvm.internal.k.m(b8).f17095a);
                        } else {
                            Vk.c cVar = new Vk.c();
                            a0 a0Var = new a0(cVar);
                            if (!cVar.e()) {
                                try {
                                    v10 = a0Var.j(v10, null, 0);
                                } catch (Z unused2) {
                                }
                            }
                        }
                    }
                }
            }
            v10 = null;
        }
        if (v10 == null) {
            return null;
        }
        return v10.b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x028c, code lost:
    
        if (r1 != 2) goto L133;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Qk.U j(Qk.U r17, ak.InterfaceC1173Q r18, int r19) {
        /*
            Method dump skipped, instructions count: 789
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Qk.a0.j(Qk.U, ak.Q, int):Qk.U");
    }
}
