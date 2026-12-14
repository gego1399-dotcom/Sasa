package lk;

import Ck.n;
import Qk.AbstractC0744z;
import Qk.c0;
import Xj.h;
import Xj.r;
import ak.C1195n;
import ak.InterfaceC1168L;
import ak.InterfaceC1170N;
import ak.InterfaceC1182a;
import ak.InterfaceC1191j;
import bk.C1535g;
import bk.C1537i;
import bk.InterfaceC1536h;
import com.huawei.hms.push.constant.RemoteMessageConst;
import dk.I;
import dk.J;
import dk.K;
import dk.S;
import java.util.ArrayList;
import jk.AbstractC3960B;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import mk.C4329c;
import rk.AbstractC4749u;
import zk.C5432c;
import zk.C5435f;

/* loaded from: classes4.dex */
public class f extends I implements InterfaceC4171a {

    /* renamed from: A, reason: collision with root package name */
    public final boolean f51532A;

    /* renamed from: B, reason: collision with root package name */
    public final Pair f51533B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(InterfaceC1191j interfaceC1191j, InterfaceC1536h interfaceC1536h, int i10, C1195n c1195n, boolean z5, C5435f c5435f, InterfaceC1170N interfaceC1170N, InterfaceC1168L interfaceC1168L, int i11, boolean z6, Pair pair) {
        super(interfaceC1191j, interfaceC1168L, interfaceC1536h, i10, c1195n, z5, c5435f, i11, interfaceC1170N, false, false, false, false, false);
        if (interfaceC1191j == null) {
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
        if (c1195n == null) {
            t2(3);
            throw null;
        }
        if (c5435f == null) {
            t2(4);
            throw null;
        }
        if (interfaceC1170N == null) {
            t2(5);
            throw null;
        }
        if (i11 == 0) {
            t2(6);
            throw null;
        }
        this.f51532A = z6;
        this.f51533B = pair;
    }

    public static f l3(InterfaceC1191j interfaceC1191j, C4329c c4329c, C1195n c1195n, boolean z5, C5435f c5435f, fk.g gVar, boolean z6) {
        if (interfaceC1191j == null) {
            t2(7);
            throw null;
        }
        if (c5435f != null) {
            return new f(interfaceC1191j, c4329c, 1, c1195n, z5, c5435f, gVar, null, 1, z6, null);
        }
        t2(11);
        throw null;
    }

    public static /* synthetic */ void t2(int i10) {
        String str = i10 != 21 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i10 != 21 ? 3 : 2];
        switch (i10) {
            case 1:
            case 8:
                objArr[0] = "annotations";
                break;
            case 2:
            case 9:
                objArr[0] = "modality";
                break;
            case 3:
            case 10:
                objArr[0] = RemoteMessageConst.Notification.VISIBILITY;
                break;
            case 4:
            case 11:
                objArr[0] = "name";
                break;
            case 5:
            case 12:
            case 18:
                objArr[0] = "source";
                break;
            case 6:
            case 16:
                objArr[0] = "kind";
                break;
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 13:
                objArr[0] = "newOwner";
                break;
            case 14:
                objArr[0] = "newModality";
                break;
            case 15:
                objArr[0] = "newVisibility";
                break;
            case 17:
                objArr[0] = "newName";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
                break;
            case 22:
                objArr[0] = "inType";
                break;
        }
        if (i10 != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i10) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "create";
                break;
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            case 21:
                break;
            case 22:
                objArr[2] = "setInType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        if (i10 == 21) {
            throw new IllegalStateException(format);
        }
    }

    @Override // lk.InterfaceC4171a
    public final InterfaceC4171a K0(AbstractC0744z abstractC0744z, ArrayList arrayList, AbstractC0744z abstractC0744z2, Pair pair) {
        J j10;
        K k10;
        if (abstractC0744z2 == null) {
            t2(20);
            throw null;
        }
        InterfaceC1168L c32 = c3() == this ? null : c3();
        f fVar = new f(j(), getAnnotations(), p(), getVisibility(), this.f42784f, getName(), b(), c32, l(), this.f51532A, pair);
        J j11 = this.f42798w;
        if (j11 != null) {
            J j12 = new J(fVar, j11.getAnnotations(), j11.p(), j11.getVisibility(), j11.f42765e, j11.f42766f, j11.f42769i, l(), c32 == null ? null : c32.g(), j11.b());
            j12.f42772l = j11.f42772l;
            j12.m = abstractC0744z2;
            j10 = j12;
        } else {
            j10 = null;
        }
        K k11 = this.f42799x;
        if (k11 != null) {
            K k12 = k11;
            k10 = new K(fVar, k11.getAnnotations(), k12.p(), k12.getVisibility(), k12.f42765e, k12.f42766f, k12.f42769i, l(), c32 == null ? null : c32.h(), k11.b());
            k10.f42772l = k10.f42772l;
            S s6 = (S) k11.o0().get(0);
            if (s6 == null) {
                K.t2(6);
                throw null;
            }
            k10.m = s6;
        } else {
            k10 = null;
        }
        fVar.h3(j10, k10, this.f42800y, this.f42801z);
        Function0 function0 = this.f42786h;
        if (function0 != null) {
            fVar.i3(this.f42785g, function0);
        }
        fVar.d2(k());
        fVar.k3(abstractC0744z2, getTypeParameters(), this.f42796t, abstractC0744z != null ? n.k(this, abstractC0744z, C1535g.f23178a) : null, CollectionsKt.emptyList());
        return fVar;
    }

    @Override // dk.I, ak.InterfaceC1179X
    public final boolean b1() {
        AbstractC0744z type = getType();
        if (!this.f51532A) {
            return false;
        }
        Intrinsics.d(type, "type");
        if (((!h.E(type) && !r.a(type)) || c0.f(type)) && !h.G(type)) {
            return false;
        }
        C1537i c1537i = AbstractC4749u.f54685a;
        C5432c ENHANCED_NULLABILITY_ANNOTATION = AbstractC3960B.f50170p;
        Intrinsics.c(ENHANCED_NULLABILITY_ANNOTATION, "ENHANCED_NULLABILITY_ANNOTATION");
        return !Rk.g.u(type, ENHANCED_NULLABILITY_ANNOTATION) || h.G(type);
    }

    @Override // dk.I
    public final I f3(InterfaceC1191j interfaceC1191j, int i10, C1195n c1195n, InterfaceC1168L interfaceC1168L, int i11, C5435f c5435f) {
        if (interfaceC1191j == null) {
            t2(13);
            throw null;
        }
        if (i10 == 0) {
            t2(14);
            throw null;
        }
        if (c1195n == null) {
            t2(15);
            throw null;
        }
        if (i11 == 0) {
            t2(16);
            throw null;
        }
        if (c5435f == null) {
            t2(17);
            throw null;
        }
        return new f(interfaceC1191j, getAnnotations(), i10, c1195n, this.f42784f, c5435f, InterfaceC1170N.f20014i0, interfaceC1168L, i11, this.f51532A, this.f51533B);
    }

    @Override // dk.I
    public final void j3(AbstractC0744z abstractC0744z) {
    }

    @Override // dk.T, ak.InterfaceC1183b
    public final boolean l1() {
        return false;
    }

    @Override // dk.I, ak.InterfaceC1183b
    public final Object w1(InterfaceC1182a interfaceC1182a) {
        Pair pair = this.f51533B;
        if (pair == null || !((InterfaceC1182a) pair.getFirst()).equals(interfaceC1182a)) {
            return null;
        }
        return pair.getSecond();
    }
}
