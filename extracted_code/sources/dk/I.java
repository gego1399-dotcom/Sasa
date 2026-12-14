package dk;

import Qk.AbstractC0744z;
import Qk.X;
import Qk.a0;
import ak.C1195n;
import ak.InterfaceC1167K;
import ak.InterfaceC1168L;
import ak.InterfaceC1170N;
import ak.InterfaceC1182a;
import ak.InterfaceC1191j;
import ak.InterfaceC1193l;
import ak.InterfaceC1201t;
import bk.C1535g;
import bk.InterfaceC1536h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function0;
import zk.C5435f;

/* loaded from: classes4.dex */
public class I extends T implements InterfaceC1168L {

    /* renamed from: f, reason: collision with root package name */
    public final boolean f42784f;

    /* renamed from: g, reason: collision with root package name */
    public Pk.h f42785g;

    /* renamed from: h, reason: collision with root package name */
    public Function0 f42786h;

    /* renamed from: i, reason: collision with root package name */
    public final int f42787i;

    /* renamed from: j, reason: collision with root package name */
    public C1195n f42788j;

    /* renamed from: k, reason: collision with root package name */
    public Collection f42789k;

    /* renamed from: l, reason: collision with root package name */
    public final InterfaceC1168L f42790l;
    public final int m;
    public final boolean n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f42791o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f42792p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f42793q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f42794r;

    /* renamed from: s, reason: collision with root package name */
    public List f42795s;

    /* renamed from: t, reason: collision with root package name */
    public u f42796t;
    public u u;

    /* renamed from: v, reason: collision with root package name */
    public ArrayList f42797v;

    /* renamed from: w, reason: collision with root package name */
    public J f42798w;

    /* renamed from: x, reason: collision with root package name */
    public K f42799x;

    /* renamed from: y, reason: collision with root package name */
    public r f42800y;

    /* renamed from: z, reason: collision with root package name */
    public r f42801z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(InterfaceC1191j interfaceC1191j, InterfaceC1168L interfaceC1168L, InterfaceC1536h interfaceC1536h, int i10, C1195n c1195n, boolean z5, C5435f c5435f, int i11, InterfaceC1170N interfaceC1170N, boolean z6, boolean z10, boolean z11, boolean z12, boolean z13) {
        super(interfaceC1191j, interfaceC1536h, c5435f, null, interfaceC1170N);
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
        if (i11 == 0) {
            t2(5);
            throw null;
        }
        if (interfaceC1170N == null) {
            t2(6);
            throw null;
        }
        this.f42784f = z5;
        this.f42789k = null;
        this.f42795s = Collections.EMPTY_LIST;
        this.f42787i = i10;
        this.f42788j = c1195n;
        this.f42790l = interfaceC1168L == null ? this : interfaceC1168L;
        this.m = i11;
        this.n = z6;
        this.f42791o = z10;
        this.f42792p = z11;
        this.f42793q = z12;
        this.f42794r = z13;
    }

    public static I e3(InterfaceC1191j interfaceC1191j, int i10, C1195n c1195n, boolean z5, C5435f c5435f, int i11, InterfaceC1170N interfaceC1170N) {
        if (interfaceC1191j == null) {
            t2(7);
            throw null;
        }
        if (i10 == 0) {
            t2(9);
            throw null;
        }
        if (c1195n == null) {
            t2(10);
            throw null;
        }
        if (c5435f == null) {
            t2(11);
            throw null;
        }
        if (i11 == 0) {
            t2(12);
            throw null;
        }
        if (interfaceC1170N != null) {
            return new I(interfaceC1191j, null, C1535g.f23178a, i10, c1195n, z5, c5435f, i11, interfaceC1170N, false, false, false, false, false);
        }
        t2(13);
        throw null;
    }

    public static InterfaceC1201t g3(a0 a0Var, InterfaceC1167K interfaceC1167K) {
        if (interfaceC1167K == null) {
            t2(31);
            throw null;
        }
        InterfaceC1201t interfaceC1201t = ((G) interfaceC1167K).f42772l;
        if (interfaceC1201t != null) {
            return interfaceC1201t.c(a0Var);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x011e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void t2(int r11) {
        /*
            Method dump skipped, instructions count: 538
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dk.I.t2(int):void");
    }

    @Override // dk.T, ak.InterfaceC1183b
    public final u A0() {
        return this.u;
    }

    @Override // ak.InterfaceC1168L
    public final r B0() {
        return this.f42801z;
    }

    @Override // ak.InterfaceC1179X
    public final Ek.g B1() {
        Pk.h hVar = this.f42785g;
        if (hVar != null) {
            return (Ek.g) hVar.invoke();
        }
        return null;
    }

    @Override // ak.InterfaceC1191j
    public final Object F0(InterfaceC1193l interfaceC1193l, Object obj) {
        return interfaceC1193l.e(this, obj);
    }

    @Override // ak.InterfaceC1205x
    public final boolean P0() {
        return false;
    }

    @Override // ak.InterfaceC1168L
    public final r T1() {
        return this.f42800y;
    }

    @Override // ak.InterfaceC1183b
    public final List U1() {
        List list = this.f42795s;
        if (list != null) {
            return list;
        }
        t2(22);
        throw null;
    }

    @Override // ak.InterfaceC1179X
    public final boolean V1() {
        return this.n;
    }

    @Override // ak.InterfaceC1179X
    public boolean b1() {
        return this.f42791o;
    }

    @Override // ak.InterfaceC1168L
    public final boolean c0() {
        return this.f42794r;
    }

    @Override // ak.InterfaceC1184c
    public final void d2(Collection collection) {
        if (collection != null) {
            this.f42789k = collection;
        } else {
            t2(40);
            throw null;
        }
    }

    @Override // ak.InterfaceC1184c
    /* renamed from: d3, reason: merged with bridge method [inline-methods] */
    public final I I1(InterfaceC1191j interfaceC1191j, int i10, C1195n c1195n) {
        H h6 = new H(this);
        if (interfaceC1191j == null) {
            H.a(0);
            throw null;
        }
        h6.f42773a = interfaceC1191j;
        h6.f42776d = null;
        if (i10 == 0) {
            H.a(6);
            throw null;
        }
        h6.f42774b = i10;
        if (c1195n == null) {
            H.a(8);
            throw null;
        }
        h6.f42775c = c1195n;
        h6.f42777e = 2;
        h6.f42779g = false;
        I b7 = h6.b();
        if (b7 != null) {
            return b7;
        }
        t2(42);
        throw null;
    }

    public I f3(InterfaceC1191j interfaceC1191j, int i10, C1195n c1195n, InterfaceC1168L interfaceC1168L, int i11, C5435f c5435f) {
        if (interfaceC1191j == null) {
            t2(32);
            throw null;
        }
        if (i10 == 0) {
            t2(33);
            throw null;
        }
        if (c1195n == null) {
            t2(34);
            throw null;
        }
        if (i11 == 0) {
            t2(35);
            throw null;
        }
        if (c5435f == null) {
            t2(36);
            throw null;
        }
        return new I(interfaceC1191j, interfaceC1168L, getAnnotations(), i10, c1195n, this.f42784f, c5435f, i11, InterfaceC1170N.f20014i0, this.n, b1(), this.f42792p, isExternal(), this.f42794r);
    }

    @Override // ak.InterfaceC1168L
    public final J g() {
        return this.f42798w;
    }

    @Override // dk.T, ak.InterfaceC1183b
    public final AbstractC0744z getReturnType() {
        AbstractC0744z type = getType();
        if (type != null) {
            return type;
        }
        t2(23);
        throw null;
    }

    @Override // dk.T, ak.InterfaceC1183b
    public final List getTypeParameters() {
        ArrayList arrayList = this.f42797v;
        if (arrayList != null) {
            return arrayList;
        }
        throw new IllegalStateException("typeParameters == null for ".concat(AbstractC3017m.b3(this)));
    }

    @Override // ak.InterfaceC1194m, ak.InterfaceC1205x
    public final C1195n getVisibility() {
        C1195n c1195n = this.f42788j;
        if (c1195n != null) {
            return c1195n;
        }
        t2(25);
        throw null;
    }

    @Override // ak.InterfaceC1168L
    public final K h() {
        return this.f42799x;
    }

    public final void h3(J j10, K k10, r rVar, r rVar2) {
        this.f42798w = j10;
        this.f42799x = k10;
        this.f42800y = rVar;
        this.f42801z = rVar2;
    }

    public final void i3(Pk.h hVar, Function0 function0) {
        if (function0 == null) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "compileTimeInitializerFactory", "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorWithInitializerImpl", "setCompileTimeInitializer"));
        }
        this.f42786h = function0;
        if (hVar == null) {
            hVar = (Pk.h) function0.invoke();
        }
        this.f42785g = hVar;
    }

    public boolean isExternal() {
        return this.f42793q;
    }

    public void j3(AbstractC0744z abstractC0744z) {
    }

    @Override // ak.InterfaceC1183b
    public final Collection k() {
        Collection collection = this.f42789k;
        if (collection == null) {
            collection = Collections.EMPTY_LIST;
        }
        if (collection != null) {
            return collection;
        }
        t2(41);
        throw null;
    }

    public final void k3(AbstractC0744z abstractC0744z, List list, u uVar, u uVar2, List list2) {
        if (abstractC0744z == null) {
            t2(17);
            throw null;
        }
        if (list == null) {
            t2(18);
            throw null;
        }
        if (list2 == null) {
            t2(19);
            throw null;
        }
        this.f42817e = abstractC0744z;
        this.f42797v = new ArrayList(list);
        this.u = uVar2;
        this.f42796t = uVar;
        this.f42795s = list2;
    }

    @Override // ak.InterfaceC1184c
    public final int l() {
        int i10 = this.m;
        if (i10 != 0) {
            return i10;
        }
        t2(39);
        throw null;
    }

    @Override // ak.InterfaceC1205x
    public final int p() {
        int i10 = this.f42787i;
        if (i10 != 0) {
            return i10;
        }
        t2(24);
        throw null;
    }

    @Override // ak.InterfaceC1205x
    public final boolean r1() {
        return this.f42792p;
    }

    @Override // ak.InterfaceC1168L
    public final ArrayList u() {
        ArrayList arrayList = new ArrayList(2);
        J j10 = this.f42798w;
        if (j10 != null) {
            arrayList.add(j10);
        }
        K k10 = this.f42799x;
        if (k10 != null) {
            arrayList.add(k10);
        }
        return arrayList;
    }

    @Override // ak.InterfaceC1183b
    public Object w1(InterfaceC1182a interfaceC1182a) {
        return null;
    }

    @Override // dk.T, ak.InterfaceC1183b
    public final u x0() {
        return this.f42796t;
    }

    @Override // ak.InterfaceC1179X
    public final boolean z0() {
        return this.f42784f;
    }

    @Override // ak.InterfaceC1172P
    public final InterfaceC1168L c(a0 a0Var) {
        if (a0Var == null) {
            t2(27);
            throw null;
        }
        if (a0Var.f13018a.e()) {
            return this;
        }
        H h6 = new H(this);
        X f6 = a0Var.f();
        if (f6 == null) {
            H.a(15);
            throw null;
        }
        h6.f42778f = f6;
        h6.f42776d = c3();
        return h6.b();
    }

    @Override // dk.AbstractC3018n
    /* renamed from: a */
    public final InterfaceC1168L c3() {
        InterfaceC1168L interfaceC1168L = this.f42790l;
        InterfaceC1168L c32 = interfaceC1168L == this ? this : interfaceC1168L.c3();
        if (c32 != null) {
            return c32;
        }
        t2(38);
        throw null;
    }
}
