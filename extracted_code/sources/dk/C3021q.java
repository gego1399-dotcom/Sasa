package dk;

import Qk.C0732m;
import ak.AbstractC1177V;
import ak.AbstractC1196o;
import ak.C1195n;
import ak.InterfaceC1170N;
import ak.InterfaceC1186e;
import bk.InterfaceC1536h;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import zk.C5435f;

/* renamed from: dk.q, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3021q extends AbstractC3014j {

    /* renamed from: g, reason: collision with root package name */
    public final C0732m f42858g;

    /* renamed from: h, reason: collision with root package name */
    public final C3020p f42859h;

    /* renamed from: i, reason: collision with root package name */
    public final Pk.m f42860i;

    /* renamed from: j, reason: collision with root package name */
    public final InterfaceC1536h f42861j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3021q(Pk.o oVar, InterfaceC1186e interfaceC1186e, Qk.F f6, C5435f c5435f, Pk.m mVar, InterfaceC1536h interfaceC1536h, InterfaceC1170N interfaceC1170N) {
        super(oVar, interfaceC1186e, c5435f, interfaceC1170N);
        if (oVar == null) {
            r(6);
            throw null;
        }
        if (interfaceC1186e == null) {
            r(7);
            throw null;
        }
        if (f6 == null) {
            r(8);
            throw null;
        }
        if (c5435f == null) {
            r(9);
            throw null;
        }
        if (mVar == null) {
            r(10);
            throw null;
        }
        this.f42861j = interfaceC1536h;
        this.f42858g = new C0732m(this, Collections.EMPTY_LIST, Collections.singleton(f6), oVar);
        this.f42859h = new C3020p(this, oVar);
        this.f42860i = mVar;
    }

    public static /* synthetic */ void r(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "enumClass";
                break;
            case 2:
            case 9:
                objArr[0] = "name";
                break;
            case 3:
            case 10:
                objArr[0] = "enumMemberNames";
                break;
            case 4:
            case 11:
                objArr[0] = "annotations";
                break;
            case 5:
            case 12:
                objArr[0] = "source";
                break;
            case 6:
            default:
                objArr[0] = "storageManager";
                break;
            case 7:
                objArr[0] = "containingClass";
                break;
            case 8:
                objArr[0] = "supertype";
                break;
            case 13:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                break;
        }
        switch (i10) {
            case 14:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 15:
                objArr[1] = "getStaticScope";
                break;
            case 16:
                objArr[1] = "getConstructors";
                break;
            case 17:
                objArr[1] = "getTypeConstructor";
                break;
            case 18:
                objArr[1] = "getKind";
                break;
            case 19:
                objArr[1] = "getModality";
                break;
            case 20:
                objArr[1] = "getVisibility";
                break;
            case 21:
                objArr[1] = "getAnnotations";
                break;
            case 22:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 23:
                objArr[1] = "getSealedSubclasses";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                break;
        }
        switch (i10) {
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "<init>";
                break;
            case 13:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                break;
            default:
                objArr[2] = "create";
                break;
        }
        String format = String.format(str, objArr);
        switch (i10) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                throw new IllegalStateException(format);
            default:
                throw new IllegalArgumentException(format);
        }
    }

    public static C3021q t(Pk.o oVar, InterfaceC1186e interfaceC1186e, C5435f c5435f, Pk.i iVar, InterfaceC1536h interfaceC1536h, InterfaceC1170N interfaceC1170N) {
        if (oVar == null) {
            r(0);
            throw null;
        }
        if (interfaceC1186e == null) {
            r(1);
            throw null;
        }
        if (c5435f == null) {
            r(2);
            throw null;
        }
        if (iVar != null) {
            return new C3021q(oVar, interfaceC1186e, interfaceC1186e.m(), c5435f, iVar, interfaceC1536h, interfaceC1170N);
        }
        r(3);
        throw null;
    }

    @Override // ak.InterfaceC1186e
    public final InterfaceC1186e A1() {
        return null;
    }

    @Override // ak.InterfaceC1186e
    public final Collection C() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        r(16);
        throw null;
    }

    @Override // ak.InterfaceC1186e
    public final AbstractC1177V M0() {
        return null;
    }

    @Override // ak.InterfaceC1205x
    public final boolean P0() {
        return false;
    }

    @Override // ak.InterfaceC1186e
    public final int P1() {
        return 4;
    }

    @Override // ak.InterfaceC1186e
    public final Collection T() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        r(23);
        throw null;
    }

    @Override // ak.InterfaceC1186e
    public final boolean a1() {
        return false;
    }

    @Override // ak.InterfaceC1189h
    public final boolean f() {
        return false;
    }

    @Override // bk.InterfaceC1529a
    public final InterfaceC1536h getAnnotations() {
        InterfaceC1536h interfaceC1536h = this.f42861j;
        if (interfaceC1536h != null) {
            return interfaceC1536h;
        }
        r(21);
        throw null;
    }

    @Override // ak.InterfaceC1186e, ak.InterfaceC1194m, ak.InterfaceC1205x
    public final C1195n getVisibility() {
        C1195n c1195n = AbstractC1196o.f20042e;
        if (c1195n != null) {
            return c1195n;
        }
        r(20);
        throw null;
    }

    @Override // ak.InterfaceC1186e
    public final boolean h1() {
        return false;
    }

    @Override // ak.InterfaceC1186e
    public final C3013i i0() {
        return null;
    }

    @Override // ak.InterfaceC1186e
    public final boolean isInline() {
        return false;
    }

    @Override // dk.y
    public final Jk.o n(Rk.f fVar) {
        C3020p c3020p = this.f42859h;
        if (c3020p != null) {
            return c3020p;
        }
        r(14);
        throw null;
    }

    @Override // ak.InterfaceC1186e, ak.InterfaceC1189h
    public final List o() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        r(22);
        throw null;
    }

    @Override // ak.InterfaceC1186e, ak.InterfaceC1205x
    public final int p() {
        return 1;
    }

    @Override // ak.InterfaceC1186e
    public final boolean q() {
        return false;
    }

    @Override // ak.InterfaceC1205x
    public final boolean r1() {
        return false;
    }

    @Override // ak.InterfaceC1186e
    public final boolean r2() {
        return false;
    }

    public final String toString() {
        return "enum entry " + getName();
    }

    @Override // ak.InterfaceC1188g
    public final Qk.Q v() {
        C0732m c0732m = this.f42858g;
        if (c0732m != null) {
            return c0732m;
        }
        r(17);
        throw null;
    }

    @Override // ak.InterfaceC1186e
    public final Jk.o z1() {
        return Jk.n.f8587b;
    }
}
