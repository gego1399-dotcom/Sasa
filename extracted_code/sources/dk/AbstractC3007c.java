package dk;

import A.AbstractC0032a;
import ak.C1171O;
import ak.InterfaceC1191j;
import bk.InterfaceC1536h;
import zk.C5435f;

/* renamed from: dk.c, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC3007c extends AbstractC3012h {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC3007c(Pk.o oVar, InterfaceC1191j interfaceC1191j, InterfaceC1536h interfaceC1536h, C5435f c5435f, int i10, boolean z5, int i11, C1171O c1171o) {
        super(oVar, interfaceC1191j, interfaceC1536h, c5435f, i10, z5, i11, c1171o);
        if (oVar == null) {
            t2(0);
            throw null;
        }
        if (interfaceC1191j == null) {
            t2(1);
            throw null;
        }
        if (i10 == 0) {
            t2(4);
            throw null;
        }
        if (c1171o != null) {
        } else {
            t2(6);
            throw null;
        }
    }

    public static /* synthetic */ void t2(int i10) {
        Object[] objArr = new Object[3];
        switch (i10) {
            case 1:
                objArr[0] = "containingDeclaration";
                break;
            case 2:
                objArr[0] = "annotations";
                break;
            case 3:
                objArr[0] = "name";
                break;
            case 4:
                objArr[0] = "variance";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "supertypeLoopChecker";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractLazyTypeParameterDescriptor";
        objArr[2] = "<init>";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // dk.AbstractC3017m
    public final String toString() {
        return (this.f42833f ? "reified " : "") + (X() != 1 ? AbstractC0032a.p(X()).concat(" ") : "") + getName();
    }
}
