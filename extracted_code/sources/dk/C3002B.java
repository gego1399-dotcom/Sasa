package dk;

import Qk.C0732m;
import ak.AbstractC1177V;
import ak.C1195n;
import ak.InterfaceC1170N;
import ak.InterfaceC1186e;
import bk.C1535g;
import bk.InterfaceC1536h;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import zk.C5435f;

/* renamed from: dk.B, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3002B extends AbstractC3014j {

    /* renamed from: g, reason: collision with root package name */
    public final int f42753g;

    /* renamed from: h, reason: collision with root package name */
    public int f42754h;

    /* renamed from: i, reason: collision with root package name */
    public C1195n f42755i;

    /* renamed from: j, reason: collision with root package name */
    public C0732m f42756j;

    /* renamed from: k, reason: collision with root package name */
    public ArrayList f42757k;

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList f42758l;
    public final Pk.o m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3002B(Zj.k kVar, C5435f c5435f, Pk.o oVar) {
        super(oVar, kVar, c5435f, InterfaceC1170N.f20014i0);
        if (c5435f == null) {
            r(2);
            throw null;
        }
        if (oVar == null) {
            r(4);
            throw null;
        }
        this.f42758l = new ArrayList();
        this.m = oVar;
        this.f42753g = 2;
    }

    public static /* synthetic */ void r(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                i11 = 2;
                break;
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "kind";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "source";
                break;
            case 4:
                objArr[0] = "storageManager";
                break;
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor";
                break;
            case 6:
                objArr[0] = "modality";
                break;
            case 9:
                objArr[0] = RemoteMessageConst.Notification.VISIBILITY;
                break;
            case 12:
                objArr[0] = "supertype";
                break;
            case 14:
                objArr[0] = "typeParameters";
                break;
            case 16:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i10) {
            case 5:
                objArr[1] = "getAnnotations";
                break;
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor";
                break;
            case 7:
                objArr[1] = "getModality";
                break;
            case 8:
                objArr[1] = "getKind";
                break;
            case 10:
                objArr[1] = "getVisibility";
                break;
            case 11:
                objArr[1] = "getTypeConstructor";
                break;
            case 13:
                objArr[1] = "getConstructors";
                break;
            case 15:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 17:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 18:
                objArr[1] = "getStaticScope";
                break;
            case 19:
                objArr[1] = "getSealedSubclasses";
                break;
        }
        switch (i10) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                break;
            case 6:
                objArr[2] = "setModality";
                break;
            case 9:
                objArr[2] = "setVisibility";
                break;
            case 12:
                objArr[2] = "addSupertype";
                break;
            case 14:
                objArr[2] = "setTypeParameterDescriptors";
                break;
            case 16:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        switch (i10) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                throw new IllegalStateException(format);
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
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
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            return set;
        }
        r(13);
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
        int i10 = this.f42753g;
        if (i10 != 0) {
            return i10;
        }
        r(8);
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
        C1195n c1195n = this.f42755i;
        if (c1195n != null) {
            return c1195n;
        }
        r(10);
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
        return Jk.n.f8587b;
    }

    @Override // ak.InterfaceC1186e, ak.InterfaceC1189h
    public final List o() {
        ArrayList arrayList = this.f42757k;
        if (arrayList != null) {
            return arrayList;
        }
        r(15);
        throw null;
    }

    @Override // ak.InterfaceC1186e, ak.InterfaceC1205x
    public final int p() {
        int i10 = this.f42754h;
        if (i10 != 0) {
            return i10;
        }
        r(7);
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

    public final String toString() {
        return AbstractC3017m.b3(this);
    }

    @Override // ak.InterfaceC1188g
    public final Qk.Q v() {
        C0732m c0732m = this.f42756j;
        if (c0732m != null) {
            return c0732m;
        }
        r(11);
        throw null;
    }

    @Override // ak.InterfaceC1186e
    public final Jk.o z1() {
        return Jk.n.f8587b;
    }
}
