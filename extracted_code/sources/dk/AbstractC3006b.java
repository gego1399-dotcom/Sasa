package dk;

import Qk.X;
import Qk.a0;
import ak.InterfaceC1186e;
import ak.InterfaceC1188g;
import ak.InterfaceC1191j;
import ak.InterfaceC1193l;
import java.util.Collections;
import java.util.List;
import zk.C5435f;

/* renamed from: dk.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC3006b extends y {

    /* renamed from: a, reason: collision with root package name */
    public final C5435f f42820a;

    /* renamed from: b, reason: collision with root package name */
    public final Pk.i f42821b;

    /* renamed from: c, reason: collision with root package name */
    public final Pk.i f42822c;

    /* renamed from: d, reason: collision with root package name */
    public final Pk.i f42823d;

    public AbstractC3006b(Pk.o oVar, C5435f c5435f) {
        if (oVar == null) {
            r(0);
            throw null;
        }
        if (c5435f == null) {
            r(1);
            throw null;
        }
        this.f42820a = c5435f;
        Pk.l lVar = (Pk.l) oVar;
        this.f42821b = lVar.b(new C3005a(this, 0));
        this.f42822c = lVar.b(new C3005a(this, 1));
        this.f42823d = lVar.b(new C3005a(this, 2));
    }

    public static /* synthetic */ void r(int i10) {
        String str = (i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 6 || i10 == 9 || i10 == 12 || i10 == 14 || i10 == 16 || i10 == 17 || i10 == 19 || i10 == 20) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 6 || i10 == 9 || i10 == 12 || i10 == 14 || i10 == 16 || i10 == 17 || i10 == 19 || i10 == 20) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = "name";
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
                break;
            case 7:
            case 13:
                objArr[0] = "typeArguments";
                break;
            case 8:
            case 11:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 10:
            case 15:
                objArr[0] = "typeSubstitution";
                break;
            case 18:
                objArr[0] = "substitutor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i10 == 2) {
            objArr[1] = "getName";
        } else if (i10 == 3) {
            objArr[1] = "getOriginal";
        } else if (i10 == 4) {
            objArr[1] = "getUnsubstitutedInnerClassesScope";
        } else if (i10 == 5) {
            objArr[1] = "getThisAsReceiverParameter";
        } else if (i10 == 6) {
            objArr[1] = "getContextReceivers";
        } else if (i10 == 9 || i10 == 12 || i10 == 14 || i10 == 16) {
            objArr[1] = "getMemberScope";
        } else if (i10 == 17) {
            objArr[1] = "getUnsubstitutedMemberScope";
        } else if (i10 == 19) {
            objArr[1] = "substitute";
        } else if (i10 != 20) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
        } else {
            objArr[1] = "getDefaultType";
        }
        switch (i10) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
                break;
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
                objArr[2] = "getMemberScope";
                break;
            case 18:
                objArr[2] = "substitute";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        if (i10 != 2 && i10 != 3 && i10 != 4 && i10 != 5 && i10 != 6 && i10 != 9 && i10 != 12 && i10 != 14 && i10 != 16 && i10 != 17 && i10 != 19 && i10 != 20) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    @Override // ak.InterfaceC1191j
    public final Object F0(InterfaceC1193l interfaceC1193l, Object obj) {
        return interfaceC1193l.I(this, obj);
    }

    @Override // ak.InterfaceC1186e
    public Jk.o L0() {
        Jk.o oVar = (Jk.o) this.f42822c.invoke();
        if (oVar != null) {
            return oVar;
        }
        r(4);
        throw null;
    }

    @Override // ak.InterfaceC1186e
    public Jk.o O0() {
        Gk.e.i(Ck.f.d(this));
        Jk.o n = n(Rk.f.f14588a);
        if (n != null) {
            return n;
        }
        r(17);
        throw null;
    }

    @Override // ak.InterfaceC1186e
    public List S0() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        r(6);
        throw null;
    }

    @Override // ak.InterfaceC1186e
    public final Jk.o V0(X x10) {
        Gk.e.i(Ck.f.d(this));
        Jk.o d7 = d(x10, Rk.f.f14588a);
        if (d7 != null) {
            return d7;
        }
        r(16);
        throw null;
    }

    @Override // dk.y, ak.InterfaceC1186e, ak.InterfaceC1191j, ak.InterfaceC1188g
    /* renamed from: a */
    public final InterfaceC1188g c3() {
        return this;
    }

    @Override // dk.y
    public Jk.o d(X x10, Rk.f fVar) {
        if (!x10.e()) {
            return new Jk.t(n(fVar), new a0(x10));
        }
        Jk.o n = n(fVar);
        if (n != null) {
            return n;
        }
        r(12);
        throw null;
    }

    @Override // ak.InterfaceC1191j
    public final C5435f getName() {
        C5435f c5435f = this.f42820a;
        if (c5435f != null) {
            return c5435f;
        }
        r(2);
        throw null;
    }

    @Override // ak.InterfaceC1186e, ak.InterfaceC1188g
    public final Qk.F m() {
        Qk.F f6 = (Qk.F) this.f42821b.invoke();
        if (f6 != null) {
            return f6;
        }
        r(20);
        throw null;
    }

    @Override // ak.InterfaceC1172P
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public InterfaceC1186e c(a0 a0Var) {
        if (a0Var != null) {
            return a0Var.f13018a.e() ? this : new x(this, a0Var);
        }
        r(18);
        throw null;
    }

    @Override // ak.InterfaceC1186e
    public final u s2() {
        u uVar = (u) this.f42823d.invoke();
        if (uVar != null) {
            return uVar;
        }
        r(5);
        throw null;
    }

    @Override // dk.y, ak.InterfaceC1191j, ak.InterfaceC1188g
    /* renamed from: a */
    public final InterfaceC1191j c3() {
        return this;
    }

    @Override // dk.y, ak.InterfaceC1186e, ak.InterfaceC1191j, ak.InterfaceC1188g
    /* renamed from: a */
    public final InterfaceC1186e c3() {
        return this;
    }
}
