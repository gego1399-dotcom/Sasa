package dk;

import ak.InterfaceC1170N;
import ak.InterfaceC1191j;
import ak.InterfaceC1192k;
import bk.InterfaceC1536h;
import zk.C5435f;

/* renamed from: dk.n, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC3018n extends AbstractC3017m implements InterfaceC1192k {

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC1191j f42850c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC1170N f42851d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC3018n(InterfaceC1191j interfaceC1191j, InterfaceC1536h interfaceC1536h, C5435f c5435f, InterfaceC1170N interfaceC1170N) {
        super(interfaceC1536h, c5435f);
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
        this.f42850c = interfaceC1191j;
        this.f42851d = interfaceC1170N;
    }

    public static /* synthetic */ void t2(int i10) {
        String str = (i10 == 4 || i10 == 5 || i10 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 4 || i10 == 5 || i10 == 6) ? 2 : 3];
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
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        if (i10 == 4) {
            objArr[1] = "getOriginal";
        } else if (i10 == 5) {
            objArr[1] = "getContainingDeclaration";
        } else if (i10 != 6) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i10 != 4 && i10 != 5 && i10 != 6) {
            objArr[2] = "<init>";
        }
        String format = String.format(str, objArr);
        if (i10 != 4 && i10 != 5 && i10 != 6) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    public InterfaceC1170N b() {
        InterfaceC1170N interfaceC1170N = this.f42851d;
        if (interfaceC1170N != null) {
            return interfaceC1170N;
        }
        t2(6);
        throw null;
    }

    @Override // dk.AbstractC3017m, ak.InterfaceC1191j, ak.InterfaceC1188g
    public InterfaceC1192k c3() {
        return this;
    }

    public InterfaceC1191j j() {
        InterfaceC1191j interfaceC1191j = this.f42850c;
        if (interfaceC1191j != null) {
            return interfaceC1191j;
        }
        t2(5);
        throw null;
    }
}
