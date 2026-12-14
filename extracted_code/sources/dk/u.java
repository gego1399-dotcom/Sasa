package dk;

import B.O0;
import Qk.AbstractC0744z;
import Qk.a0;
import ak.AbstractC1196o;
import ak.C1195n;
import ak.InterfaceC1166J;
import ak.InterfaceC1170N;
import ak.InterfaceC1183b;
import ak.InterfaceC1186e;
import ak.InterfaceC1191j;
import ak.InterfaceC1193l;
import bk.C1535g;
import bk.InterfaceC1536h;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import zk.AbstractC5437h;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class u extends AbstractC3017m implements InterfaceC1166J {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f42905c = 0;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC1191j f42906d;

    /* renamed from: e, reason: collision with root package name */
    public final Kk.d f42907e;

    public u(InterfaceC1186e interfaceC1186e) {
        super(C1535g.f23178a, AbstractC5437h.f59221d);
        this.f42906d = interfaceC1186e;
        this.f42907e = new Kk.c(interfaceC1186e);
    }

    public static /* synthetic */ void c3(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "substitutor";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
            default:
                objArr[0] = "annotations";
                break;
        }
        switch (i10) {
            case 4:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 5:
                objArr[1] = "getTypeParameters";
                break;
            case 6:
                objArr[1] = "getType";
                break;
            case 7:
                objArr[1] = "getValueParameters";
                break;
            case 8:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 9:
                objArr[1] = "getVisibility";
                break;
            case 10:
                objArr[1] = "getOriginal";
                break;
            case 11:
                objArr[1] = "getSource";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
        }
        switch (i10) {
            case 3:
                objArr[2] = "substitute";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                throw new IllegalStateException(format);
            default:
                throw new IllegalArgumentException(format);
        }
    }

    public static /* synthetic */ void t2(int i10) {
        String str = (i10 == 1 || i10 == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 1 || i10 == 2) ? 2 : 3];
        if (i10 == 1 || i10 == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
        } else if (i10 != 3) {
            objArr[0] = "descriptor";
        } else {
            objArr[0] = "newOwner";
        }
        if (i10 == 1) {
            objArr[1] = "getValue";
        } else if (i10 != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
        } else {
            objArr[1] = "getContainingDeclaration";
        }
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "copy";
            }
        }
        String format = String.format(str, objArr);
        if (i10 != 1 && i10 != 2) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    public static /* synthetic */ void u2(int i10) {
        String str = (i10 == 7 || i10 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 7 || i10 == 8) ? 2 : 3];
        switch (i10) {
            case 1:
            case 4:
                objArr[0] = AppMeasurementSdk.ConditionalUserProperty.VALUE;
                break;
            case 2:
            case 5:
                objArr[0] = "annotations";
                break;
            case 3:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 6:
                objArr[0] = "name";
                break;
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
                break;
            case 9:
                objArr[0] = "newOwner";
                break;
            case 10:
                objArr[0] = "outType";
                break;
        }
        if (i10 == 7) {
            objArr[1] = "getValue";
        } else if (i10 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
        } else {
            objArr[1] = "getContainingDeclaration";
        }
        switch (i10) {
            case 7:
            case 8:
                break;
            case 9:
                objArr[2] = "copy";
                break;
            case 10:
                objArr[2] = "setOutType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        if (i10 != 7 && i10 != 8) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    @Override // ak.InterfaceC1183b
    public final u A0() {
        return null;
    }

    @Override // ak.InterfaceC1191j
    public final Object F0(InterfaceC1193l interfaceC1193l, Object obj) {
        return interfaceC1193l.f(this, obj);
    }

    @Override // dk.AbstractC3017m, ak.InterfaceC1191j, ak.InterfaceC1188g
    /* renamed from: a */
    public final InterfaceC1183b c3() {
        return this;
    }

    @Override // ak.InterfaceC1192k
    public final InterfaceC1170N b() {
        return InterfaceC1170N.f20014i0;
    }

    public final Kk.d d3() {
        switch (this.f42905c) {
            case 0:
                Kk.c cVar = (Kk.c) this.f42907e;
                if (cVar != null) {
                    return cVar;
                }
                t2(1);
                throw null;
            default:
                O0 o02 = (O0) this.f42907e;
                if (o02 != null) {
                    return o02;
                }
                u2(7);
                throw null;
        }
    }

    @Override // ak.InterfaceC1172P
    /* renamed from: e3, reason: merged with bridge method [inline-methods] */
    public final u c(a0 a0Var) {
        if (a0Var == null) {
            c3(3);
            throw null;
        }
        if (!a0Var.f13018a.e()) {
            AbstractC0744z i10 = j() instanceof InterfaceC1186e ? a0Var.i(3, getType()) : a0Var.i(1, getType());
            if (i10 == null) {
                return null;
            }
            if (i10 != getType()) {
                return new u(j(), new Kk.e(i10), getAnnotations());
            }
        }
        return this;
    }

    @Override // ak.InterfaceC1183b
    public final AbstractC0744z getReturnType() {
        return getType();
    }

    @Override // B.O0, Kk.d
    public final AbstractC0744z getType() {
        AbstractC0744z type = d3().getType();
        if (type != null) {
            return type;
        }
        c3(6);
        throw null;
    }

    @Override // ak.InterfaceC1183b
    public final List getTypeParameters() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        c3(5);
        throw null;
    }

    @Override // ak.InterfaceC1194m, ak.InterfaceC1205x
    public final C1195n getVisibility() {
        C1195n c1195n = AbstractC1196o.f20043f;
        if (c1195n != null) {
            return c1195n;
        }
        c3(9);
        throw null;
    }

    @Override // ak.InterfaceC1191j
    public final InterfaceC1191j j() {
        switch (this.f42905c) {
            case 0:
                InterfaceC1186e interfaceC1186e = (InterfaceC1186e) this.f42906d;
                if (interfaceC1186e != null) {
                    return interfaceC1186e;
                }
                t2(2);
                throw null;
            default:
                InterfaceC1191j interfaceC1191j = this.f42906d;
                if (interfaceC1191j != null) {
                    return interfaceC1191j;
                }
                u2(8);
                throw null;
        }
    }

    @Override // ak.InterfaceC1183b
    public final Collection k() {
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            return set;
        }
        c3(8);
        throw null;
    }

    @Override // ak.InterfaceC1183b
    public final boolean l1() {
        return false;
    }

    @Override // ak.InterfaceC1183b
    public final List o0() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        c3(7);
        throw null;
    }

    @Override // dk.AbstractC3017m
    public String toString() {
        switch (this.f42905c) {
            case 0:
                return "class " + ((InterfaceC1186e) this.f42906d).getName() + "::this";
            default:
                return super.toString();
        }
    }

    @Override // ak.InterfaceC1183b
    public final u x0() {
        return null;
    }

    @Override // dk.AbstractC3017m, ak.InterfaceC1191j, ak.InterfaceC1188g
    /* renamed from: a */
    public final InterfaceC1191j c3() {
        return this;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public u(InterfaceC1191j interfaceC1191j, O0 o02, InterfaceC1536h interfaceC1536h) {
        this(interfaceC1191j, o02, interfaceC1536h, AbstractC5437h.f59221d);
        if (interfaceC1191j == null) {
            u2(0);
            throw null;
        }
        if (interfaceC1536h != null) {
        } else {
            u2(2);
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(InterfaceC1191j interfaceC1191j, O0 o02, InterfaceC1536h interfaceC1536h, C5435f c5435f) {
        super(interfaceC1536h, c5435f);
        if (interfaceC1191j == null) {
            u2(3);
            throw null;
        }
        if (interfaceC1536h == null) {
            u2(5);
            throw null;
        }
        if (c5435f != null) {
            this.f42906d = interfaceC1191j;
            this.f42907e = o02;
            return;
        }
        u2(6);
        throw null;
    }
}
