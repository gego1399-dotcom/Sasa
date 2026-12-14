package dk;

import Qk.AbstractC0729j;
import Qk.AbstractC0744z;
import ak.C1171O;
import ak.InterfaceC1173Q;
import ak.InterfaceC1188g;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* renamed from: dk.g, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3011g extends AbstractC0729j {

    /* renamed from: c, reason: collision with root package name */
    public final C1171O f42830c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractC3012h f42831d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3011g(AbstractC3012h abstractC3012h, Pk.o oVar, C1171O c1171o) {
        super(oVar);
        if (oVar == null) {
            m(0);
            throw null;
        }
        this.f42831d = abstractC3012h;
        this.f42830c = c1171o;
    }

    public static /* synthetic */ void m(int i10) {
        String str = (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 8) ? 2 : 3];
        switch (i10) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
                break;
            case 6:
                objArr[0] = "type";
                break;
            case 7:
                objArr[0] = "supertypes";
                break;
            case 9:
                objArr[0] = "classifier";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i10 == 1) {
            objArr[1] = "computeSupertypes";
        } else if (i10 == 2) {
            objArr[1] = "getParameters";
        } else if (i10 == 3) {
            objArr[1] = "getDeclarationDescriptor";
        } else if (i10 == 4) {
            objArr[1] = "getBuiltIns";
        } else if (i10 == 5) {
            objArr[1] = "getSupertypeLoopChecker";
        } else if (i10 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
        } else {
            objArr[1] = "processSupertypesWithoutCycles";
        }
        switch (i10) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 8:
                break;
            case 6:
                objArr[2] = "reportSupertypeLoopError";
                break;
            case 7:
                objArr[2] = "processSupertypesWithoutCycles";
                break;
            case 9:
                objArr[2] = "isSameClassifier";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        if (i10 != 1 && i10 != 2 && i10 != 3 && i10 != 4 && i10 != 5 && i10 != 8) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    @Override // Qk.AbstractC0729j
    public final Collection a() {
        List f32 = this.f42831d.f3();
        if (f32 != null) {
            return f32;
        }
        m(1);
        throw null;
    }

    @Override // Qk.AbstractC0729j
    public final AbstractC0744z b() {
        return Sk.i.c(Sk.h.CYCLIC_UPPER_BOUNDS, new String[0]);
    }

    @Override // Qk.AbstractC0729j
    public final C1171O d() {
        C1171O c1171o = this.f42830c;
        if (c1171o != null) {
            return c1171o;
        }
        m(5);
        throw null;
    }

    @Override // Qk.AbstractC0729j
    public final boolean f(InterfaceC1188g interfaceC1188g) {
        if (!(interfaceC1188g instanceof InterfaceC1173Q)) {
            return false;
        }
        return Ck.d.f2770a.d(this.f42831d, (InterfaceC1173Q) interfaceC1188g, true, Ck.c.f2769c);
    }

    @Override // Qk.AbstractC0729j
    public final List g(List list) {
        if (list == null) {
            m(7);
            throw null;
        }
        List d32 = this.f42831d.d3(list);
        if (d32 != null) {
            return d32;
        }
        m(8);
        throw null;
    }

    @Override // Qk.Q
    public final List getParameters() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        m(2);
        throw null;
    }

    @Override // Qk.AbstractC0729j
    public final void h(AbstractC0744z abstractC0744z) {
        if (abstractC0744z != null) {
            this.f42831d.e3(abstractC0744z);
        } else {
            m(6);
            throw null;
        }
    }

    @Override // Qk.Q
    public final Xj.h i() {
        Xj.h e10 = Gk.e.e(this.f42831d);
        if (e10 != null) {
            return e10;
        }
        m(4);
        throw null;
    }

    @Override // Qk.Q
    public final InterfaceC1188g j() {
        AbstractC3012h abstractC3012h = this.f42831d;
        if (abstractC3012h != null) {
            return abstractC3012h;
        }
        m(3);
        throw null;
    }

    @Override // Qk.Q
    public final boolean l() {
        return true;
    }

    public final String toString() {
        return this.f42831d.getName().f59215a;
    }
}
