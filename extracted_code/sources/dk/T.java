package dk;

import Qk.AbstractC0744z;
import ak.InterfaceC1170N;
import ak.InterfaceC1179X;
import ak.InterfaceC1191j;
import bk.InterfaceC1536h;
import java.util.Collections;
import java.util.List;
import zk.C5435f;

/* loaded from: classes4.dex */
public abstract class T extends AbstractC3018n implements InterfaceC1179X {

    /* renamed from: e, reason: collision with root package name */
    public AbstractC0744z f42817e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T(InterfaceC1191j interfaceC1191j, InterfaceC1536h interfaceC1536h, C5435f c5435f, AbstractC0744z abstractC0744z, InterfaceC1170N interfaceC1170N) {
        super(interfaceC1191j, interfaceC1536h, c5435f, interfaceC1170N);
        if (interfaceC1191j == null) {
            t2(0);
            throw null;
        }
        if (interfaceC1536h == null) {
            t2(1);
            throw null;
        }
        if (c5435f == null) {
            t2(2);
            throw null;
        }
        if (interfaceC1170N == null) {
            t2(3);
            throw null;
        }
        this.f42817e = abstractC0744z;
    }

    public static /* synthetic */ void t2(int i10) {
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
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "source";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i10) {
            case 4:
                objArr[1] = "getType";
                break;
            case 5:
                objArr[1] = "getOriginal";
                break;
            case 6:
                objArr[1] = "getValueParameters";
                break;
            case 7:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 8:
                objArr[1] = "getTypeParameters";
                break;
            case 9:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 10:
                objArr[1] = "getReturnType";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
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
                throw new IllegalStateException(format);
            default:
                throw new IllegalArgumentException(format);
        }
    }

    public u A0() {
        return null;
    }

    public AbstractC0744z getReturnType() {
        AbstractC0744z type = getType();
        if (type != null) {
            return type;
        }
        t2(10);
        throw null;
    }

    @Override // B.O0, Kk.d
    public final AbstractC0744z getType() {
        AbstractC0744z abstractC0744z = this.f42817e;
        if (abstractC0744z != null) {
            return abstractC0744z;
        }
        t2(4);
        throw null;
    }

    public List getTypeParameters() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        t2(8);
        throw null;
    }

    @Override // ak.InterfaceC1183b
    public boolean l1() {
        return false;
    }

    @Override // ak.InterfaceC1183b
    public final List o0() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        t2(6);
        throw null;
    }

    public u x0() {
        return null;
    }
}
