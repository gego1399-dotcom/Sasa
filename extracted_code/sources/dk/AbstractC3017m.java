package dk;

import B.O0;
import ak.InterfaceC1191j;
import bk.InterfaceC1536h;
import zk.C5435f;

/* renamed from: dk.m, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC3017m extends O0 implements InterfaceC1191j {

    /* renamed from: b, reason: collision with root package name */
    public final C5435f f42849b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC3017m(InterfaceC1536h interfaceC1536h, C5435f c5435f) {
        super(interfaceC1536h);
        if (interfaceC1536h == null) {
            t2(0);
            throw null;
        }
        if (c5435f == null) {
            t2(1);
            throw null;
        }
        this.f42849b = c5435f;
    }

    public static String b3(InterfaceC1191j interfaceC1191j) {
        try {
            String str = Bk.o.f2115c.w(interfaceC1191j) + "[" + interfaceC1191j.getClass().getSimpleName() + "@" + Integer.toHexString(System.identityHashCode(interfaceC1191j)) + "]";
            if (str != null) {
                return str;
            }
            t2(5);
            throw null;
        } catch (Throwable unused) {
            String str2 = interfaceC1191j.getClass().getSimpleName() + " " + interfaceC1191j.getName();
            if (str2 != null) {
                return str2;
            }
            t2(6);
            throw null;
        }
    }

    public static /* synthetic */ void t2(int i10) {
        String str = (i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = "name";
                break;
            case 2:
            case 3:
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
                break;
            case 4:
                objArr[0] = "descriptor";
                break;
            default:
                objArr[0] = "annotations";
                break;
        }
        if (i10 == 2) {
            objArr[1] = "getName";
        } else if (i10 == 3) {
            objArr[1] = "getOriginal";
        } else if (i10 == 5 || i10 == 6) {
            objArr[1] = "toString";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
        }
        if (i10 != 2 && i10 != 3) {
            if (i10 == 4) {
                objArr[2] = "toString";
            } else if (i10 != 5 && i10 != 6) {
                objArr[2] = "<init>";
            }
        }
        String format = String.format(str, objArr);
        if (i10 != 2 && i10 != 3 && i10 != 5 && i10 != 6) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    /* renamed from: a */
    public InterfaceC1191j c3() {
        return this;
    }

    @Override // ak.InterfaceC1191j
    public final C5435f getName() {
        C5435f c5435f = this.f42849b;
        if (c5435f != null) {
            return c5435f;
        }
        t2(2);
        throw null;
    }

    public String toString() {
        return b3(this);
    }
}
