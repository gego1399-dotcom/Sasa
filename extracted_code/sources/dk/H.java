package dk;

import Qk.AbstractC0722c;
import Qk.AbstractC0744z;
import Qk.X;
import Qk.a0;
import ak.AbstractC1196o;
import ak.C1171O;
import ak.C1195n;
import ak.InterfaceC1168L;
import ak.InterfaceC1170N;
import ak.InterfaceC1191j;
import bk.InterfaceC1536h;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class H {

    /* renamed from: a, reason: collision with root package name */
    public InterfaceC1191j f42773a;

    /* renamed from: b, reason: collision with root package name */
    public int f42774b;

    /* renamed from: c, reason: collision with root package name */
    public C1195n f42775c;

    /* renamed from: e, reason: collision with root package name */
    public int f42777e;

    /* renamed from: h, reason: collision with root package name */
    public final u f42780h;

    /* renamed from: i, reason: collision with root package name */
    public final C5435f f42781i;

    /* renamed from: j, reason: collision with root package name */
    public final AbstractC0744z f42782j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ I f42783k;

    /* renamed from: d, reason: collision with root package name */
    public InterfaceC1168L f42776d = null;

    /* renamed from: f, reason: collision with root package name */
    public X f42778f = X.f13014a;

    /* renamed from: g, reason: collision with root package name */
    public boolean f42779g = true;

    public H(I i10) {
        this.f42783k = i10;
        this.f42773a = i10.j();
        this.f42774b = i10.p();
        this.f42775c = i10.getVisibility();
        this.f42777e = i10.l();
        this.f42780h = i10.f42796t;
        this.f42781i = i10.getName();
        this.f42782j = i10.getType();
    }

    public static /* synthetic */ void a(int i10) {
        String str = (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 5 || i10 == 7 || i10 == 9 || i10 == 11 || i10 == 19 || i10 == 13 || i10 == 14 || i10 == 16 || i10 == 17) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 1 || i10 == 2 || i10 == 3 || i10 == 5 || i10 == 7 || i10 == 9 || i10 == 11 || i10 == 19 || i10 == 13 || i10 == 14 || i10 == 16 || i10 == 17) ? 2 : 3];
        switch (i10) {
            case 1:
            case 2:
            case 3:
            case 5:
            case 7:
            case 9:
            case 11:
            case 13:
            case 14:
            case 16:
            case 17:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
                break;
            case 4:
                objArr[0] = "type";
                break;
            case 6:
                objArr[0] = "modality";
                break;
            case 8:
                objArr[0] = RemoteMessageConst.Notification.VISIBILITY;
                break;
            case 10:
                objArr[0] = "kind";
                break;
            case 12:
                objArr[0] = "typeParameters";
                break;
            case 15:
                objArr[0] = "substitution";
                break;
            case 18:
                objArr[0] = "name";
                break;
            default:
                objArr[0] = "owner";
                break;
        }
        if (i10 == 1) {
            objArr[1] = "setOwner";
        } else if (i10 == 2) {
            objArr[1] = "setOriginal";
        } else if (i10 == 3) {
            objArr[1] = "setPreserveSourceElement";
        } else if (i10 == 5) {
            objArr[1] = "setReturnType";
        } else if (i10 == 7) {
            objArr[1] = "setModality";
        } else if (i10 == 9) {
            objArr[1] = "setVisibility";
        } else if (i10 == 11) {
            objArr[1] = "setKind";
        } else if (i10 == 19) {
            objArr[1] = "setName";
        } else if (i10 == 13) {
            objArr[1] = "setTypeParameters";
        } else if (i10 == 14) {
            objArr[1] = "setDispatchReceiverParameter";
        } else if (i10 == 16) {
            objArr[1] = "setSubstitution";
        } else if (i10 != 17) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
        } else {
            objArr[1] = "setCopyOverrides";
        }
        switch (i10) {
            case 1:
            case 2:
            case 3:
            case 5:
            case 7:
            case 9:
            case 11:
            case 13:
            case 14:
            case 16:
            case 17:
            case 19:
                break;
            case 4:
                objArr[2] = "setReturnType";
                break;
            case 6:
                objArr[2] = "setModality";
                break;
            case 8:
                objArr[2] = "setVisibility";
                break;
            case 10:
                objArr[2] = "setKind";
                break;
            case 12:
                objArr[2] = "setTypeParameters";
                break;
            case 15:
                objArr[2] = "setSubstitution";
                break;
            case 18:
                objArr[2] = "setName";
                break;
            default:
                objArr[2] = "setOwner";
                break;
        }
        String format = String.format(str, objArr);
        if (i10 != 1 && i10 != 2 && i10 != 3 && i10 != 5 && i10 != 7 && i10 != 9 && i10 != 11 && i10 != 19 && i10 != 13 && i10 != 14 && i10 != 16 && i10 != 17) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0, types: [java.lang.Throwable] */
    public final I b() {
        u uVar;
        u uVar2;
        J j10;
        K k10;
        a0 a0Var;
        Function0 function0;
        u uVar3;
        u uVar4;
        AbstractC0744z i10;
        InterfaceC1191j interfaceC1191j = this.f42773a;
        int i11 = this.f42774b;
        C1195n c1195n = this.f42775c;
        InterfaceC1168L interfaceC1168L = this.f42776d;
        int i12 = this.f42777e;
        C5435f c5435f = this.f42781i;
        I i13 = this.f42783k;
        I f32 = i13.f3(interfaceC1191j, i11, c1195n, interfaceC1168L, i12, c5435f);
        List typeParameters = i13.getTypeParameters();
        ArrayList arrayList = new ArrayList(((ArrayList) typeParameters).size());
        a0 v10 = AbstractC0722c.v(typeParameters, this.f42778f, f32, arrayList);
        AbstractC0744z abstractC0744z = this.f42782j;
        AbstractC0744z i14 = v10.i(3, abstractC0744z);
        u uVar5 = null;
        if (i14 != null) {
            AbstractC0744z i15 = v10.i(2, abstractC0744z);
            if (i15 != null) {
                f32.j3(i15);
            }
            u uVar6 = this.f42780h;
            if (uVar6 != null) {
                u c2 = uVar6.c(v10);
                uVar = c2 != null ? c2 : null;
            }
            u uVar7 = i13.u;
            if (uVar7 == null || (i10 = v10.i(2, uVar7.getType())) == null) {
                uVar2 = null;
            } else {
                uVar7.d3();
                uVar2 = new u(f32, new Kk.b(f32, i10), uVar7.getAnnotations());
            }
            ArrayList arrayList2 = new ArrayList();
            for (u uVar8 : i13.f42795s) {
                AbstractC0744z i16 = v10.i(2, uVar8.getType());
                if (i16 == null) {
                    uVar3 = uVar5;
                    uVar4 = uVar3;
                } else {
                    uVar4 = uVar5;
                    C5435f b32 = ((Kk.a) uVar8.d3()).b3();
                    uVar8.d3();
                    uVar3 = new u(f32, new Kk.a(f32, i16, b32), uVar8.getAnnotations());
                }
                if (uVar3 != null) {
                    arrayList2.add(uVar3);
                }
                uVar5 = uVar4;
            }
            ?? r19 = uVar5;
            f32.k3(i14, arrayList, uVar, uVar2, arrayList2);
            J j11 = i13.f42798w;
            C1171O c1171o = InterfaceC1170N.f20014i0;
            if (j11 == null) {
                j10 = r19;
            } else {
                InterfaceC1536h annotations = j11.getAnnotations();
                int i17 = this.f42774b;
                C1195n visibility = i13.f42798w.getVisibility();
                if (this.f42777e == 2 && AbstractC1196o.e(AbstractC1196o.f(visibility.f20036a.c()))) {
                    visibility = AbstractC1196o.f20045h;
                }
                C1195n c1195n2 = visibility;
                J j12 = i13.f42798w;
                boolean z5 = j12.f42765e;
                boolean z6 = j12.f42766f;
                boolean z10 = j12.f42769i;
                int i18 = this.f42777e;
                InterfaceC1168L interfaceC1168L2 = this.f42776d;
                j10 = new J(f32, annotations, i17, c1195n2, z5, z6, z10, i18, interfaceC1168L2 == null ? r19 : interfaceC1168L2.g(), c1171o);
            }
            if (j10 != null) {
                J j13 = i13.f42798w;
                AbstractC0744z abstractC0744z2 = j13.m;
                j10.f42772l = I.g3(v10, j13);
                j10.g3(abstractC0744z2 != null ? v10.i(3, abstractC0744z2) : r19);
            }
            K k11 = i13.f42799x;
            if (k11 == null) {
                k10 = r19;
            } else {
                InterfaceC1536h annotations2 = k11.getAnnotations();
                int i19 = this.f42774b;
                C1195n visibility2 = i13.f42799x.getVisibility();
                if (this.f42777e == 2 && AbstractC1196o.e(AbstractC1196o.f(visibility2.f20036a.c()))) {
                    visibility2 = AbstractC1196o.f20045h;
                }
                C1195n c1195n3 = visibility2;
                K k12 = i13.f42799x;
                boolean z11 = k12.f42765e;
                boolean z12 = k12.f42766f;
                boolean z13 = k12.f42769i;
                int i20 = this.f42777e;
                InterfaceC1168L interfaceC1168L3 = this.f42776d;
                k10 = new K(f32, annotations2, i19, c1195n3, z11, z12, z13, i20, interfaceC1168L3 == null ? r19 : interfaceC1168L3.h(), c1171o);
            }
            if (k10 != null) {
                a0Var = v10;
                List h32 = AbstractC3023t.h3(k10, i13.f42799x.o0(), a0Var, false, false, null);
                if (h32 == null) {
                    h32 = Collections.singletonList(K.f3(k10, Gk.e.e(this.f42773a).m(), ((S) i13.f42799x.o0().get(0)).getAnnotations()));
                }
                if (h32.size() != 1) {
                    throw new IllegalStateException();
                }
                k10.f42772l = I.g3(a0Var, i13.f42799x);
                S s6 = (S) h32.get(0);
                if (s6 == null) {
                    K.t2(6);
                    throw r19;
                }
                k10.m = s6;
            } else {
                a0Var = v10;
            }
            r rVar = i13.f42800y;
            r rVar2 = rVar == null ? r19 : new r(rVar.getAnnotations(), f32);
            r rVar3 = i13.f42801z;
            f32.h3(j10, k10, rVar2, rVar3 == null ? r19 : new r(rVar3.getAnnotations(), f32));
            if (this.f42779g) {
                Zk.n nVar = new Zk.n();
                Iterator it = i13.k().iterator();
                while (it.hasNext()) {
                    nVar.add(((InterfaceC1168L) it.next()).c(a0Var));
                }
                f32.f42789k = nVar;
            }
            if (i13.b1() && (function0 = i13.f42786h) != null) {
                f32.i3(i13.f42785g, function0);
            }
            return f32;
        }
        return null;
    }
}
