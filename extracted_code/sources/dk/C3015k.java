package dk;

import Qk.C0732m;
import ak.AbstractC1177V;
import ak.AbstractC1196o;
import ak.C1195n;
import ak.InterfaceC1170N;
import ak.InterfaceC1186e;
import ak.InterfaceC1191j;
import bk.C1535g;
import bk.InterfaceC1536h;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import zk.C5435f;

/* renamed from: dk.k, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public class C3015k extends AbstractC3014j {

    /* renamed from: g, reason: collision with root package name */
    public final int f42841g;

    /* renamed from: h, reason: collision with root package name */
    public final int f42842h;

    /* renamed from: i, reason: collision with root package name */
    public final C0732m f42843i;

    /* renamed from: j, reason: collision with root package name */
    public Jk.o f42844j;

    /* renamed from: k, reason: collision with root package name */
    public Set f42845k;

    /* renamed from: l, reason: collision with root package name */
    public C3013i f42846l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3015k(InterfaceC1191j interfaceC1191j, C5435f c5435f, int i10, int i11, Collection collection, Pk.o oVar) {
        super(oVar, interfaceC1191j, c5435f, InterfaceC1170N.f20014i0);
        if (interfaceC1191j == null) {
            r(0);
            throw null;
        }
        if (c5435f == null) {
            r(1);
            throw null;
        }
        if (i10 == 0) {
            r(2);
            throw null;
        }
        if (i11 == 0) {
            r(3);
            throw null;
        }
        if (collection == null) {
            r(4);
            throw null;
        }
        if (oVar == null) {
            r(6);
            throw null;
        }
        this.f42841g = i10;
        this.f42842h = i11;
        this.f42843i = new C0732m(this, Collections.EMPTY_LIST, collection, oVar);
    }

    public static /* synthetic */ void r(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 12:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                i11 = 2;
                break;
            case 12:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "name";
                break;
            case 2:
                objArr[0] = "modality";
                break;
            case 3:
                objArr[0] = "kind";
                break;
            case 4:
                objArr[0] = "supertypes";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "storageManager";
                break;
            case 7:
                objArr[0] = "unsubstitutedMemberScope";
                break;
            case 8:
                objArr[0] = "constructors";
                break;
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorImpl";
                break;
            case 12:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i10) {
            case 9:
                objArr[1] = "getAnnotations";
                break;
            case 10:
                objArr[1] = "getTypeConstructor";
                break;
            case 11:
                objArr[1] = "getConstructors";
                break;
            case 12:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorImpl";
                break;
            case 13:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 14:
                objArr[1] = "getStaticScope";
                break;
            case 15:
                objArr[1] = "getKind";
                break;
            case 16:
                objArr[1] = "getModality";
                break;
            case 17:
                objArr[1] = "getVisibility";
                break;
            case 18:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 19:
                objArr[1] = "getSealedSubclasses";
                break;
        }
        switch (i10) {
            case 7:
            case 8:
                objArr[2] = "initialize";
                break;
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                break;
            case 12:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        switch (i10) {
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                throw new IllegalStateException(format);
            case 12:
            default:
                throw new IllegalArgumentException(format);
        }
    }

    @Override // ak.InterfaceC1186e
    public final InterfaceC1186e A1() {
        return null;
    }

    @Override // ak.InterfaceC1186e
    public final Collection C() {
        Set set = this.f42845k;
        if (set != null) {
            return set;
        }
        r(11);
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
        int i10 = this.f42842h;
        if (i10 != 0) {
            return i10;
        }
        r(15);
        throw null;
    }

    @Override // ak.InterfaceC1186e
    public final Collection T() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        r(19);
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
        return C1535g.f23178a;
    }

    @Override // ak.InterfaceC1186e, ak.InterfaceC1194m, ak.InterfaceC1205x
    public final C1195n getVisibility() {
        C1195n c1195n = AbstractC1196o.f20042e;
        if (c1195n != null) {
            return c1195n;
        }
        r(17);
        throw null;
    }

    @Override // ak.InterfaceC1186e
    public final boolean h1() {
        return false;
    }

    @Override // ak.InterfaceC1186e
    public final C3013i i0() {
        return this.f42846l;
    }

    @Override // ak.InterfaceC1186e
    public final boolean isInline() {
        return false;
    }

    @Override // dk.y
    public final Jk.o n(Rk.f fVar) {
        Jk.o oVar = this.f42844j;
        if (oVar != null) {
            return oVar;
        }
        r(13);
        throw null;
    }

    @Override // ak.InterfaceC1186e, ak.InterfaceC1189h
    public final List o() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        r(18);
        throw null;
    }

    @Override // ak.InterfaceC1186e, ak.InterfaceC1205x
    public final int p() {
        int i10 = this.f42841g;
        if (i10 != 0) {
            return i10;
        }
        r(16);
        throw null;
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

    public final void t(Jk.o oVar, Set set, C3013i c3013i) {
        this.f42844j = oVar;
        this.f42845k = set;
        this.f42846l = c3013i;
    }

    public String toString() {
        return "class " + getName();
    }

    @Override // ak.InterfaceC1188g
    public final Qk.Q v() {
        C0732m c0732m = this.f42843i;
        if (c0732m != null) {
            return c0732m;
        }
        r(10);
        throw null;
    }

    @Override // ak.InterfaceC1186e
    public final Jk.o z1() {
        return Jk.n.f8587b;
    }
}
