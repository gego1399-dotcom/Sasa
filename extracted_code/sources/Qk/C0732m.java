package Qk;

import ak.C1171O;
import ak.InterfaceC1186e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import zk.C5434e;

/* renamed from: Qk.m, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0732m extends AbstractC0721b {

    /* renamed from: c, reason: collision with root package name */
    public final dk.y f13045c;

    /* renamed from: d, reason: collision with root package name */
    public final List f13046d;

    /* renamed from: e, reason: collision with root package name */
    public final Collection f13047e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0732m(dk.y yVar, List list, Collection collection, Pk.o oVar) {
        super(oVar);
        if (list == null) {
            m(1);
            throw null;
        }
        if (collection == null) {
            m(2);
            throw null;
        }
        if (oVar == null) {
            m(3);
            throw null;
        }
        this.f13045c = yVar;
        this.f13046d = Collections.unmodifiableList(new ArrayList(list));
        this.f13047e = Collections.unmodifiableCollection(collection);
    }

    public static /* synthetic */ void m(int i10) {
        String str = (i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = "parameters";
                break;
            case 2:
                objArr[0] = "supertypes";
                break;
            case 3:
                objArr[0] = "storageManager";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
                break;
            default:
                objArr[0] = "classDescriptor";
                break;
        }
        if (i10 == 4) {
            objArr[1] = "getParameters";
        } else if (i10 == 5) {
            objArr[1] = "getDeclarationDescriptor";
        } else if (i10 == 6) {
            objArr[1] = "computeSupertypes";
        } else if (i10 != 7) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
        } else {
            objArr[1] = "getSupertypeLoopChecker";
        }
        if (i10 != 4 && i10 != 5 && i10 != 6 && i10 != 7) {
            objArr[2] = "<init>";
        }
        String format = String.format(str, objArr);
        if (i10 != 4 && i10 != 5 && i10 != 6 && i10 != 7) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    @Override // Qk.AbstractC0729j
    public final Collection a() {
        Collection collection = this.f13047e;
        if (collection != null) {
            return collection;
        }
        m(6);
        throw null;
    }

    @Override // Qk.AbstractC0729j
    public final C1171O d() {
        return C1171O.f20016c;
    }

    @Override // Qk.Q
    public final List getParameters() {
        List list = this.f13046d;
        if (list != null) {
            return list;
        }
        m(4);
        throw null;
    }

    @Override // Qk.Q
    public final boolean l() {
        return true;
    }

    @Override // Qk.AbstractC0721b
    /* renamed from: n */
    public final InterfaceC1186e j() {
        dk.y yVar = this.f13045c;
        if (yVar != null) {
            return yVar;
        }
        m(5);
        throw null;
    }

    public final String toString() {
        String str = Ck.f.g(this.f13045c).f59211a;
        if (str != null) {
            return str;
        }
        C5434e.a(4);
        throw null;
    }
}
