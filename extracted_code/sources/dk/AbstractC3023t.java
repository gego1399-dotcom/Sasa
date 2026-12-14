package dk;

import Qk.AbstractC0722c;
import Qk.AbstractC0744z;
import Qk.a0;
import ak.AbstractC1196o;
import ak.C1195n;
import ak.InterfaceC1170N;
import ak.InterfaceC1173Q;
import ak.InterfaceC1182a;
import ak.InterfaceC1191j;
import ak.InterfaceC1193l;
import ak.InterfaceC1200s;
import ak.InterfaceC1201t;
import bk.InterfaceC1536h;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.oppwa.mobile.connect.BuildConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import zk.C5435f;

/* renamed from: dk.t, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC3023t extends AbstractC3018n implements InterfaceC1201t {

    /* renamed from: A, reason: collision with root package name */
    public final int f42883A;

    /* renamed from: B, reason: collision with root package name */
    public InterfaceC1201t f42884B;

    /* renamed from: C, reason: collision with root package name */
    public Map f42885C;

    /* renamed from: e, reason: collision with root package name */
    public List f42886e;

    /* renamed from: f, reason: collision with root package name */
    public List f42887f;

    /* renamed from: g, reason: collision with root package name */
    public AbstractC0744z f42888g;

    /* renamed from: h, reason: collision with root package name */
    public List f42889h;

    /* renamed from: i, reason: collision with root package name */
    public u f42890i;

    /* renamed from: j, reason: collision with root package name */
    public u f42891j;

    /* renamed from: k, reason: collision with root package name */
    public int f42892k;

    /* renamed from: l, reason: collision with root package name */
    public C1195n f42893l;
    public boolean m;
    public boolean n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f42894o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f42895p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f42896q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f42897r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f42898s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f42899t;
    public boolean u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f42900v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f42901w;

    /* renamed from: x, reason: collision with root package name */
    public Collection f42902x;

    /* renamed from: y, reason: collision with root package name */
    public volatile W7.c f42903y;

    /* renamed from: z, reason: collision with root package name */
    public final InterfaceC1201t f42904z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC3023t(int i10, InterfaceC1191j interfaceC1191j, InterfaceC1201t interfaceC1201t, InterfaceC1170N interfaceC1170N, InterfaceC1536h interfaceC1536h, C5435f c5435f) {
        super(interfaceC1191j, interfaceC1536h, c5435f, interfaceC1170N);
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
        if (i10 == 0) {
            t2(3);
            throw null;
        }
        if (interfaceC1170N == null) {
            t2(4);
            throw null;
        }
        this.f42893l = AbstractC1196o.f20046i;
        this.m = false;
        this.n = false;
        this.f42894o = false;
        this.f42895p = false;
        this.f42896q = false;
        this.f42897r = false;
        this.f42898s = false;
        this.f42899t = false;
        this.u = false;
        this.f42900v = true;
        this.f42901w = false;
        this.f42902x = null;
        this.f42903y = null;
        this.f42884B = null;
        this.f42885C = null;
        this.f42904z = interfaceC1201t == null ? this : interfaceC1201t;
        this.f42883A = i10;
    }

    public static ArrayList h3(InterfaceC1201t interfaceC1201t, List list, a0 a0Var, boolean z5, boolean z6, boolean[] zArr) {
        if (list == null) {
            t2(30);
            throw null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            S s6 = (S) it.next();
            S s10 = s6;
            AbstractC0744z i10 = a0Var.i(2, s10.getType());
            AbstractC0744z abstractC0744z = s6.f42815j;
            AbstractC0744z i11 = abstractC0744z == null ? null : a0Var.i(2, abstractC0744z);
            if (i10 == null) {
                return null;
            }
            if ((i10 != s10.getType() || abstractC0744z != i11) && zArr != null) {
                zArr[0] = true;
            }
            C3010f c3010f = s6 instanceof Q ? new C3010f(2, (List) ((Q) s6).f42810l.getValue()) : null;
            S s11 = z5 ? null : s6;
            int i12 = s6.f42811f;
            InterfaceC1536h annotations = s6.getAnnotations();
            C5435f name = s6.getName();
            boolean e32 = s6.e3();
            boolean z10 = s6.f42813h;
            boolean z11 = s6.f42814i;
            InterfaceC1170N source = z6 ? s6.b() : InterfaceC1170N.f20014i0;
            Intrinsics.d(annotations, "annotations");
            Intrinsics.d(name, "name");
            Intrinsics.d(source, "source");
            arrayList.add(c3010f == null ? new S(interfaceC1201t, s11, i12, annotations, name, i10, e32, z10, z11, i11, source) : new Q(interfaceC1201t, s11, i12, annotations, name, i10, e32, z10, z11, i11, source, c3010f));
        }
        return arrayList;
    }

    public static /* synthetic */ void t2(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                i11 = 2;
                break;
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "kind";
                break;
            case 4:
                objArr[0] = "source";
                break;
            case 5:
                objArr[0] = "contextReceiverParameters";
                break;
            case 6:
                objArr[0] = "typeParameters";
                break;
            case 7:
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
            case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 8:
            case 10:
                objArr[0] = RemoteMessageConst.Notification.VISIBILITY;
                break;
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
                break;
            case 11:
                objArr[0] = "unsubstitutedReturnType";
                break;
            case 12:
                objArr[0] = "extensionReceiverParameter";
                break;
            case 17:
                objArr[0] = "overriddenDescriptors";
                break;
            case 22:
                objArr[0] = "originalSubstitutor";
                break;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
            case AvailableCode.HMS_IS_SPOOF /* 29 */:
            case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
                objArr[0] = "substitutor";
                break;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                objArr[0] = "configuration";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i10) {
            case 9:
                objArr[1] = "initialize";
                break;
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
                break;
            case 13:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 14:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 15:
                objArr[1] = "getModality";
                break;
            case 16:
                objArr[1] = "getVisibility";
                break;
            case 18:
                objArr[1] = "getTypeParameters";
                break;
            case 19:
                objArr[1] = "getValueParameters";
                break;
            case 20:
                objArr[1] = "getOriginal";
                break;
            case 21:
                objArr[1] = "getKind";
                break;
            case 23:
                objArr[1] = "newCopyBuilder";
                break;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                objArr[1] = "copy";
                break;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                objArr[1] = "getSourceToUseForCopy";
                break;
        }
        switch (i10) {
            case 5:
            case 6:
            case 7:
            case 8:
                objArr[2] = "initialize";
                break;
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                break;
            case 10:
                objArr[2] = "setVisibility";
                break;
            case 11:
                objArr[2] = "setReturnType";
                break;
            case 12:
                objArr[2] = "setExtensionReceiverParameter";
                break;
            case 17:
                objArr[2] = "setOverriddenDescriptors";
                break;
            case 22:
                objArr[2] = "substitute";
                break;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                objArr[2] = "newCopyBuilder";
                break;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                objArr[2] = "doSubstitute";
                break;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
            case AvailableCode.HMS_IS_SPOOF /* 29 */:
            case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
            case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
                objArr[2] = "getSubstitutedValueParameters";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        switch (i10) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                throw new IllegalStateException(format);
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
            default:
                throw new IllegalArgumentException(format);
        }
    }

    @Override // ak.InterfaceC1183b
    public final u A0() {
        return this.f42890i;
    }

    public Object F0(InterfaceC1193l interfaceC1193l, Object obj) {
        return interfaceC1193l.G(this, obj);
    }

    @Override // ak.InterfaceC1201t
    public final InterfaceC1201t L1() {
        return this.f42884B;
    }

    @Override // ak.InterfaceC1205x
    public final boolean P0() {
        return false;
    }

    @Override // ak.InterfaceC1183b
    public final List U1() {
        List list = this.f42889h;
        if (list != null) {
            return list;
        }
        t2(13);
        throw null;
    }

    @Override // dk.AbstractC3018n, dk.AbstractC3017m, ak.InterfaceC1191j, ak.InterfaceC1188g
    /* renamed from: a */
    public InterfaceC1201t c3() {
        InterfaceC1201t interfaceC1201t = this.f42904z;
        InterfaceC1201t c32 = interfaceC1201t == this ? this : interfaceC1201t.c3();
        if (c32 != null) {
            return c32;
        }
        t2(20);
        throw null;
    }

    @Override // ak.InterfaceC1201t
    public final boolean b2() {
        return this.f42898s;
    }

    public void d2(Collection collection) {
        if (collection == null) {
            t2(17);
            throw null;
        }
        this.f42902x = collection;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (((InterfaceC1201t) it.next()).h2()) {
                this.f42899t = true;
                return;
            }
        }
    }

    public final InterfaceC1201t d3(InterfaceC1191j interfaceC1191j, int i10, C1195n c1195n) {
        InterfaceC1201t build = j2().s(interfaceC1191j).u(i10).d(c1195n).j(2).l().build();
        if (build != null) {
            return build;
        }
        t2(26);
        throw null;
    }

    @Override // ak.InterfaceC1184c
    /* renamed from: e3, reason: merged with bridge method [inline-methods] */
    public L I1(InterfaceC1191j interfaceC1191j, int i10, C1195n c1195n) {
        return (L) d3(interfaceC1191j, i10, c1195n);
    }

    public abstract AbstractC3023t f3(int i10, InterfaceC1191j interfaceC1191j, InterfaceC1201t interfaceC1201t, InterfaceC1170N interfaceC1170N, InterfaceC1536h interfaceC1536h, C5435f c5435f);

    public boolean g0() {
        return this.f42896q;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2 */
    public AbstractC3023t g3(C3022s c3022s) {
        ?? r10;
        u uVar;
        u uVar2;
        AbstractC0744z i10;
        boolean[] zArr = new boolean[1];
        InterfaceC1536h v10 = c3022s.f42878s != null ? Hf.c.v(getAnnotations(), c3022s.f42878s) : getAnnotations();
        InterfaceC1191j interfaceC1191j = c3022s.f42863b;
        InterfaceC1201t interfaceC1201t = c3022s.f42866e;
        int i11 = c3022s.f42867f;
        C5435f c5435f = c3022s.f42873l;
        InterfaceC1170N b7 = c3022s.f42874o ? ((AbstractC3018n) (interfaceC1201t != null ? interfaceC1201t : c3())).b() : InterfaceC1170N.f20014i0;
        if (b7 == null) {
            t2(27);
            throw null;
        }
        AbstractC3023t f32 = f3(i11, interfaceC1191j, interfaceC1201t, b7, v10, c5435f);
        List list = c3022s.f42877r;
        if (list == null) {
            list = getTypeParameters();
        }
        zArr[0] = zArr[0] | (!list.isEmpty());
        ArrayList arrayList = new ArrayList(list.size());
        a0 w6 = AbstractC0722c.w(list, c3022s.f42862a, f32, arrayList, zArr);
        if (w6 != null) {
            ArrayList arrayList2 = new ArrayList();
            if (!c3022s.f42869h.isEmpty()) {
                int i12 = 0;
                for (u uVar3 : c3022s.f42869h) {
                    AbstractC0744z i13 = w6.i(2, uVar3.getType());
                    if (i13 != null) {
                        int i14 = i12 + 1;
                        arrayList2.add(Ck.n.e(f32, i13, ((Kk.a) uVar3.d3()).b3(), uVar3.getAnnotations(), i12));
                        zArr[0] = zArr[0] | (i13 != uVar3.getType());
                        i12 = i14;
                    }
                }
            }
            u uVar4 = c3022s.f42870i;
            if (uVar4 != null) {
                AbstractC0744z i15 = w6.i(2, uVar4.getType());
                if (i15 == null) {
                    return null;
                }
                c3022s.f42870i.d3();
                u uVar5 = new u(f32, new Kk.b(f32, i15), c3022s.f42870i.getAnnotations());
                zArr[0] = (i15 != c3022s.f42870i.getType()) | zArr[0];
                r10 = 0;
                uVar = uVar5;
            } else {
                r10 = 0;
                uVar = null;
            }
            u uVar6 = c3022s.f42871j;
            if (uVar6 != null) {
                u c2 = uVar6.c(w6);
                if (c2 == null) {
                    return null;
                }
                zArr[r10] = zArr[r10] | (c2 != c3022s.f42871j ? true : r10);
                uVar2 = c2;
            } else {
                uVar2 = null;
            }
            ArrayList h32 = h3(f32, c3022s.f42868g, w6, c3022s.f42875p, c3022s.f42874o, zArr);
            if (h32 == null || (i10 = w6.i(3, c3022s.f42872k)) == null) {
                return null;
            }
            boolean z5 = zArr[r10] | (i10 != c3022s.f42872k ? true : r10);
            zArr[r10] = z5;
            if (!z5 && c3022s.f42881w) {
                return this;
            }
            f32.i3(uVar, uVar2, arrayList2, arrayList, h32, i10, c3022s.f42864c, c3022s.f42865d);
            f32.m = this.m;
            f32.n = this.n;
            f32.f42894o = this.f42894o;
            f32.f42895p = this.f42895p;
            f32.f42896q = this.f42896q;
            f32.u = this.u;
            f32.f42897r = this.f42897r;
            f32.l3(this.f42900v);
            f32.f42898s = c3022s.f42876q;
            f32.f42899t = c3022s.f42879t;
            Boolean bool = c3022s.f42880v;
            f32.m3(bool != null ? bool.booleanValue() : this.f42901w);
            if (!c3022s.u.isEmpty() || this.f42885C != null) {
                LinkedHashMap linkedHashMap = c3022s.u;
                Map map = this.f42885C;
                if (map != null) {
                    for (Map.Entry entry : map.entrySet()) {
                        if (!linkedHashMap.containsKey(entry.getKey())) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                }
                if (linkedHashMap.size() == 1) {
                    f32.f42885C = Collections.singletonMap(linkedHashMap.keySet().iterator().next(), linkedHashMap.values().iterator().next());
                } else {
                    f32.f42885C = linkedHashMap;
                }
            }
            if (c3022s.n || this.f42884B != null) {
                InterfaceC1201t interfaceC1201t2 = this.f42884B;
                if (interfaceC1201t2 == null) {
                    interfaceC1201t2 = this;
                }
                f32.f42884B = interfaceC1201t2.c(w6);
            }
            if (c3022s.m && !c3().k().isEmpty()) {
                if (c3022s.f42862a.e()) {
                    W7.c cVar = this.f42903y;
                    if (cVar != null) {
                        f32.f42903y = cVar;
                        return f32;
                    }
                    f32.d2(k());
                    return f32;
                }
                f32.f42903y = new W7.c(this, w6, 2);
            }
            return f32;
        }
        return null;
    }

    public AbstractC0744z getReturnType() {
        return this.f42888g;
    }

    @Override // ak.InterfaceC1183b
    public final List getTypeParameters() {
        List list = this.f42886e;
        if (list != null) {
            return list;
        }
        throw new IllegalStateException("typeParameters == null for " + this);
    }

    @Override // ak.InterfaceC1194m, ak.InterfaceC1205x
    public final C1195n getVisibility() {
        C1195n c1195n = this.f42893l;
        if (c1195n != null) {
            return c1195n;
        }
        t2(16);
        throw null;
    }

    @Override // ak.InterfaceC1201t
    public final boolean h2() {
        return this.f42899t;
    }

    public void i3(u uVar, u uVar2, List list, List list2, List list3, AbstractC0744z abstractC0744z, int i10, C1195n c1195n) {
        if (list == null) {
            t2(5);
            throw null;
        }
        if (list2 == null) {
            t2(6);
            throw null;
        }
        if (list3 == null) {
            t2(7);
            throw null;
        }
        if (c1195n == null) {
            t2(8);
            throw null;
        }
        this.f42886e = CollectionsKt.G0(list2);
        this.f42887f = CollectionsKt.G0(list3);
        this.f42888g = abstractC0744z;
        this.f42892k = i10;
        this.f42893l = c1195n;
        this.f42890i = uVar;
        this.f42891j = uVar2;
        this.f42889h = list;
        for (int i11 = 0; i11 < list2.size(); i11++) {
            InterfaceC1173Q interfaceC1173Q = (InterfaceC1173Q) list2.get(i11);
            if (interfaceC1173Q.getIndex() != i11) {
                throw new IllegalStateException(interfaceC1173Q + " index is " + interfaceC1173Q.getIndex() + " but position is " + i11);
            }
        }
        for (int i12 = 0; i12 < list3.size(); i12++) {
            S s6 = (S) list3.get(i12);
            if (s6.f42811f != i12) {
                throw new IllegalStateException(s6 + "index is " + s6.f42811f + " but position is " + i12);
            }
        }
    }

    public boolean isExternal() {
        return this.f42894o;
    }

    @Override // ak.InterfaceC1201t
    public final boolean isInfix() {
        if (this.n) {
            return true;
        }
        Iterator it = c3().k().iterator();
        while (it.hasNext()) {
            if (((InterfaceC1201t) it.next()).isInfix()) {
                return true;
            }
        }
        return false;
    }

    public boolean isInline() {
        return this.f42895p;
    }

    @Override // ak.InterfaceC1201t
    public final boolean isOperator() {
        if (this.m) {
            return true;
        }
        Iterator it = c3().k().iterator();
        while (it.hasNext()) {
            if (((InterfaceC1201t) it.next()).isOperator()) {
                return true;
            }
        }
        return false;
    }

    public boolean isSuspend() {
        return this.u;
    }

    public InterfaceC1200s j2() {
        return j3(a0.f13017b);
    }

    public final C3022s j3(a0 a0Var) {
        if (a0Var != null) {
            return new C3022s(this, a0Var.f(), j(), p(), getVisibility(), l(), o0(), U1(), this.f42890i, getReturnType());
        }
        t2(24);
        throw null;
    }

    public Collection k() {
        W7.c cVar = this.f42903y;
        if (cVar != null) {
            this.f42902x = (Collection) cVar.invoke();
            this.f42903y = null;
        }
        Collection collection = this.f42902x;
        if (collection == null) {
            collection = Collections.EMPTY_LIST;
        }
        if (collection != null) {
            return collection;
        }
        t2(14);
        throw null;
    }

    public final void k3(InterfaceC1182a interfaceC1182a, Object obj) {
        if (this.f42885C == null) {
            this.f42885C = new LinkedHashMap();
        }
        this.f42885C.put(interfaceC1182a, obj);
    }

    @Override // ak.InterfaceC1184c
    public final int l() {
        int i10 = this.f42883A;
        if (i10 != 0) {
            return i10;
        }
        t2(21);
        throw null;
    }

    @Override // ak.InterfaceC1183b
    public boolean l1() {
        return this.f42901w;
    }

    public void l3(boolean z5) {
        this.f42900v = z5;
    }

    public void m3(boolean z5) {
        this.f42901w = z5;
    }

    public final void n3(Qk.F f6) {
        if (f6 != null) {
            this.f42888g = f6;
        } else {
            t2(11);
            throw null;
        }
    }

    @Override // ak.InterfaceC1183b
    public final List o0() {
        List list = this.f42887f;
        if (list != null) {
            return list;
        }
        t2(19);
        throw null;
    }

    @Override // ak.InterfaceC1205x
    public final int p() {
        int i10 = this.f42892k;
        if (i10 != 0) {
            return i10;
        }
        t2(15);
        throw null;
    }

    @Override // ak.InterfaceC1205x
    public final boolean r1() {
        return this.f42897r;
    }

    public Object w1(InterfaceC1182a interfaceC1182a) {
        Map map = this.f42885C;
        if (map == null) {
            return null;
        }
        return map.get(interfaceC1182a);
    }

    @Override // ak.InterfaceC1183b
    public final u x0() {
        return this.f42891j;
    }

    @Override // ak.InterfaceC1172P
    public InterfaceC1201t c(a0 a0Var) {
        if (a0Var == null) {
            t2(22);
            throw null;
        }
        if (a0Var.f13018a.e()) {
            return this;
        }
        C3022s j32 = j3(a0Var);
        j32.f42866e = c3();
        j32.f42874o = true;
        j32.f42881w = true;
        return j32.f42882x.g3(j32);
    }
}
