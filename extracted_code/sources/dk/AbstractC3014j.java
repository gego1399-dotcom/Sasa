package dk;

import ak.InterfaceC1170N;
import ak.InterfaceC1191j;
import zk.C5435f;

/* renamed from: dk.j, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC3014j extends AbstractC3006b {

    /* renamed from: e, reason: collision with root package name */
    public final InterfaceC1191j f42839e;

    /* renamed from: f, reason: collision with root package name */
    public final InterfaceC1170N f42840f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC3014j(Pk.o oVar, InterfaceC1191j interfaceC1191j, C5435f c5435f, InterfaceC1170N interfaceC1170N) {
        super(oVar, c5435f);
        if (oVar == null) {
            r(0);
            throw null;
        }
        if (interfaceC1191j == null) {
            r(1);
            throw null;
        }
        if (c5435f == null) {
            r(2);
            throw null;
        }
        this.f42839e = interfaceC1191j;
        this.f42840f = interfaceC1170N;
    }

    public static /* synthetic */ void r(int i10) {
        String str = (i10 == 4 || i10 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 4 || i10 == 5) ? 2 : 3];
        if (i10 == 1) {
            objArr[0] = "containingDeclaration";
        } else if (i10 == 2) {
            objArr[0] = "name";
        } else if (i10 == 3) {
            objArr[0] = "source";
        } else if (i10 == 4 || i10 == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[0] = "storageManager";
        }
        if (i10 == 4) {
            objArr[1] = "getContainingDeclaration";
        } else if (i10 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[1] = "getSource";
        }
        if (i10 != 4 && i10 != 5) {
            objArr[2] = "<init>";
        }
        String format = String.format(str, objArr);
        if (i10 != 4 && i10 != 5) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    @Override // ak.InterfaceC1192k
    public final InterfaceC1170N b() {
        InterfaceC1170N interfaceC1170N = this.f42840f;
        if (interfaceC1170N != null) {
            return interfaceC1170N;
        }
        r(5);
        throw null;
    }

    public boolean isExternal() {
        return false;
    }

    @Override // ak.InterfaceC1191j
    public final InterfaceC1191j j() {
        InterfaceC1191j interfaceC1191j = this.f42839e;
        if (interfaceC1191j != null) {
            return interfaceC1191j;
        }
        r(4);
        throw null;
    }
}
