package lk;

import Ck.n;
import Qk.AbstractC0744z;
import Re.j;
import ak.InterfaceC1170N;
import ak.InterfaceC1182a;
import ak.InterfaceC1186e;
import ak.InterfaceC1191j;
import ak.InterfaceC1201t;
import bk.C1535g;
import bk.InterfaceC1536h;
import dk.AbstractC3023t;
import dk.C3013i;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import za.i;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class b extends C3013i implements InterfaceC4171a {

    /* renamed from: E, reason: collision with root package name */
    public Boolean f51526E;

    /* renamed from: F, reason: collision with root package name */
    public Boolean f51527F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(InterfaceC1186e interfaceC1186e, b bVar, InterfaceC1536h interfaceC1536h, boolean z5, int i10, InterfaceC1170N interfaceC1170N) {
        super(interfaceC1186e, bVar, interfaceC1536h, z5, i10, interfaceC1170N);
        if (interfaceC1186e == null) {
            t2(0);
            throw null;
        }
        if (interfaceC1536h == null) {
            t2(1);
            throw null;
        }
        if (i10 == 0) {
            t2(2);
            throw null;
        }
        if (interfaceC1170N == null) {
            t2(3);
            throw null;
        }
        this.f51526E = null;
        this.f51527F = null;
    }

    public static /* synthetic */ void t2(int i10) {
        String str = (i10 == 11 || i10 == 18) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 11 || i10 == 18) ? 2 : 3];
        switch (i10) {
            case 1:
            case 5:
            case 9:
            case 15:
                objArr[0] = "annotations";
                break;
            case 2:
            case 8:
            case 13:
                objArr[0] = "kind";
                break;
            case 3:
            case 6:
            case 10:
                objArr[0] = "source";
                break;
            case 4:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 7:
            case 12:
                objArr[0] = "newOwner";
                break;
            case 11:
            case 18:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
                break;
            case 14:
                objArr[0] = "sourceElement";
                break;
            case 16:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 17:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i10 == 11) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i10 != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i10) {
            case 4:
            case 5:
            case 6:
                objArr[2] = "createJavaConstructor";
                break;
            case 7:
            case 8:
            case 9:
            case 10:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 11:
            case 18:
                break;
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[2] = "createDescriptor";
                break;
            case 16:
            case 17:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        if (i10 != 11 && i10 != 18) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    public static b u3(InterfaceC1186e interfaceC1186e, InterfaceC1536h interfaceC1536h, boolean z5, fk.g gVar) {
        if (interfaceC1186e != null) {
            return new b(interfaceC1186e, null, interfaceC1536h, z5, 1, gVar);
        }
        t2(4);
        throw null;
    }

    @Override // lk.InterfaceC4171a
    public final InterfaceC4171a K0(AbstractC0744z abstractC0744z, ArrayList arrayList, AbstractC0744z abstractC0744z2, Pair pair) {
        if (abstractC0744z2 == null) {
            t2(17);
            throw null;
        }
        b v32 = v3(j(), null, l(), getAnnotations(), b());
        v32.i3(abstractC0744z != null ? n.k(v32, abstractC0744z, C1535g.f23178a) : null, this.f42891j, CollectionsKt.emptyList(), getTypeParameters(), i.m(arrayList, o0(), v32), abstractC0744z2, p(), getVisibility());
        if (pair != null) {
            v32.k3((InterfaceC1182a) pair.getFirst(), pair.getSecond());
        }
        return v32;
    }

    @Override // dk.C3013i, dk.AbstractC3023t
    public final /* bridge */ /* synthetic */ AbstractC3023t f3(int i10, InterfaceC1191j interfaceC1191j, InterfaceC1201t interfaceC1201t, InterfaceC1170N interfaceC1170N, InterfaceC1536h interfaceC1536h, C5435f c5435f) {
        return v3(interfaceC1191j, interfaceC1201t, i10, interfaceC1536h, interfaceC1170N);
    }

    @Override // dk.AbstractC3023t, ak.InterfaceC1183b
    public final boolean l1() {
        return this.f51527F.booleanValue();
    }

    @Override // dk.AbstractC3023t
    public final void l3(boolean z5) {
        this.f51526E = Boolean.valueOf(z5);
    }

    @Override // dk.AbstractC3023t
    public final void m3(boolean z5) {
        this.f51527F = Boolean.valueOf(z5);
    }

    @Override // dk.C3013i
    /* renamed from: o3 */
    public final /* bridge */ /* synthetic */ C3013i f3(int i10, InterfaceC1191j interfaceC1191j, InterfaceC1201t interfaceC1201t, InterfaceC1170N interfaceC1170N, InterfaceC1536h interfaceC1536h, C5435f c5435f) {
        return v3(interfaceC1191j, interfaceC1201t, i10, interfaceC1536h, interfaceC1170N);
    }

    public final b v3(InterfaceC1191j interfaceC1191j, InterfaceC1201t interfaceC1201t, int i10, InterfaceC1536h interfaceC1536h, InterfaceC1170N interfaceC1170N) {
        if (interfaceC1191j == null) {
            t2(7);
            throw null;
        }
        if (i10 == 0) {
            t2(8);
            throw null;
        }
        if (interfaceC1536h == null) {
            t2(9);
            throw null;
        }
        if (interfaceC1170N == null) {
            t2(10);
            throw null;
        }
        if (i10 != 1 && i10 != 4) {
            throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + interfaceC1191j + "\nkind: " + j.x(i10));
        }
        InterfaceC1186e interfaceC1186e = (InterfaceC1186e) interfaceC1191j;
        b bVar = (b) interfaceC1201t;
        if (i10 == 0) {
            t2(13);
            throw null;
        }
        b bVar2 = new b(interfaceC1186e, bVar, interfaceC1536h, this.f42838D, i10, interfaceC1170N);
        Boolean bool = this.f51526E;
        bool.getClass();
        bVar2.f51526E = bool;
        Boolean bool2 = this.f51527F;
        bool2.getClass();
        bVar2.f51527F = bool2;
        return bVar2;
    }
}
