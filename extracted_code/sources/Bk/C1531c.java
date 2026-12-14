package bk;

import Bk.o;
import Qk.AbstractC0744z;
import Qk.F;
import ak.InterfaceC1170N;
import ak.InterfaceC1186e;
import java.util.Map;
import zk.C5432c;

/* renamed from: bk.c, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1531c implements InterfaceC1530b {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0744z f23159a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f23160b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC1170N f23161c;

    public C1531c(F f6, Map map, InterfaceC1170N interfaceC1170N) {
        if (f6 == null) {
            d(0);
            throw null;
        }
        if (map == null) {
            d(1);
            throw null;
        }
        this.f23159a = f6;
        this.f23160b = map;
        this.f23161c = interfaceC1170N;
    }

    public static /* synthetic */ void d(int i10) {
        String str = (i10 == 3 || i10 == 4 || i10 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 3 || i10 == 4 || i10 == 5) ? 2 : 3];
        if (i10 == 1) {
            objArr[0] = "valueArguments";
        } else if (i10 == 2) {
            objArr[0] = "source";
        } else if (i10 == 3 || i10 == 4 || i10 == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[0] = "annotationType";
        }
        if (i10 == 3) {
            objArr[1] = "getType";
        } else if (i10 == 4) {
            objArr[1] = "getAllValueArguments";
        } else if (i10 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i10 != 3 && i10 != 4 && i10 != 5) {
            objArr[2] = "<init>";
        }
        String format = String.format(str, objArr);
        if (i10 != 3 && i10 != 4 && i10 != 5) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    @Override // bk.InterfaceC1530b
    public final Map a() {
        Map map = this.f23160b;
        if (map != null) {
            return map;
        }
        d(4);
        throw null;
    }

    @Override // bk.InterfaceC1530b
    public final InterfaceC1170N b() {
        InterfaceC1170N interfaceC1170N = this.f23161c;
        if (interfaceC1170N != null) {
            return interfaceC1170N;
        }
        d(5);
        throw null;
    }

    @Override // bk.InterfaceC1530b
    public final C5432c c() {
        InterfaceC1186e d7 = Gk.e.d(this);
        if (d7 != null) {
            if (Sk.i.f(d7)) {
                d7 = null;
            }
            if (d7 != null) {
                return Gk.e.c(d7);
            }
        }
        return null;
    }

    @Override // bk.InterfaceC1530b
    public final AbstractC0744z getType() {
        AbstractC0744z abstractC0744z = this.f23159a;
        if (abstractC0744z != null) {
            return abstractC0744z;
        }
        d(3);
        throw null;
    }

    public final String toString() {
        return o.f2113a.x(this, null);
    }
}
