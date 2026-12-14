package Ig;

import Vl.C1019j;
import Vl.InterfaceC1020k;
import Vl.InterfaceC1021l;
import java.io.IOException;

/* loaded from: classes4.dex */
public abstract class r {
    public final r failOnUnknown() {
        return new C0530p(this, 2);
    }

    public abstract Object fromJson(y yVar);

    public final Object fromJson(String str) throws IOException {
        C1019j c1019j = new C1019j();
        c1019j.i0(str);
        z zVar = new z(c1019j);
        Object fromJson = fromJson(zVar);
        if (isLenient() || zVar.d() == x.f8068j) {
            return fromJson;
        }
        throw new C0533t("JSON document was not fully consumed.");
    }

    public final Object fromJsonValue(Object obj) {
        C c2 = new C();
        int[] iArr = c2.f8071b;
        int i10 = c2.f8070a;
        iArr[i10] = 7;
        Object[] objArr = new Object[32];
        c2.f7948g = objArr;
        c2.f8070a = i10 + 1;
        objArr[i10] = obj;
        try {
            return fromJson(c2);
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    public r indent(String str) {
        if (str != null) {
            return new C0521g(this, str);
        }
        throw new NullPointerException("indent == null");
    }

    public boolean isLenient() {
        return false;
    }

    public final r lenient() {
        return new C0530p(this, 1);
    }

    public final r nonNull() {
        return this instanceof Kg.a ? this : new Kg.a(this);
    }

    public final r nullSafe() {
        return this instanceof Kg.b ? this : new Kg.b(this);
    }

    public final r serializeNulls() {
        return new C0530p(this, 0);
    }

    public final String toJson(Object obj) {
        C1019j c1019j = new C1019j();
        try {
            toJson(c1019j, obj);
            return c1019j.m();
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    public abstract void toJson(E e10, Object obj);

    public final Object toJsonValue(Object obj) {
        D d7 = new D();
        d7.f7949j = new Object[32];
        d7.j(6);
        try {
            toJson(d7, obj);
            int i10 = d7.f7951a;
            if (i10 > 1 || (i10 == 1 && d7.f7952b[i10 - 1] != 7)) {
                throw new IllegalStateException("Incomplete document");
            }
            return d7.f7949j[0];
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    public final void toJson(InterfaceC1020k interfaceC1020k, Object obj) throws IOException {
        toJson(new A(interfaceC1020k), obj);
    }

    public final Object fromJson(InterfaceC1021l interfaceC1021l) throws IOException {
        return fromJson(new z(interfaceC1021l));
    }
}
