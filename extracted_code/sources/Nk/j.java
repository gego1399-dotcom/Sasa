package nk;

import Qk.Q;
import ak.AbstractC1177V;
import ak.AbstractC1196o;
import ak.C1169M;
import ak.C1195n;
import ak.InterfaceC1186e;
import ak.InterfaceC1188g;
import ak.i0;
import bk.InterfaceC1536h;
import com.google.android.gms.internal.auth.AbstractC2083t;
import dc.C2914i0;
import de.C2959j;
import dk.AbstractC3014j;
import dk.C3013i;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import jk.AbstractC3990s;
import kotlin.Lazy;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import mk.C4329c;
import ok.C4536a;

/* loaded from: classes4.dex */
public final class j extends AbstractC3014j implements lk.c {

    /* renamed from: g, reason: collision with root package name */
    public final Km.f f53239g;

    /* renamed from: h, reason: collision with root package name */
    public final gk.r f53240h;

    /* renamed from: i, reason: collision with root package name */
    public final InterfaceC1186e f53241i;

    /* renamed from: j, reason: collision with root package name */
    public final Km.f f53242j;

    /* renamed from: k, reason: collision with root package name */
    public final Lazy f53243k;

    /* renamed from: l, reason: collision with root package name */
    public final int f53244l;
    public final int m;
    public final i0 n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f53245o;

    /* renamed from: p, reason: collision with root package name */
    public final Ok.i f53246p;

    /* renamed from: q, reason: collision with root package name */
    public final o f53247q;

    /* renamed from: r, reason: collision with root package name */
    public final C1169M f53248r;

    /* renamed from: s, reason: collision with root package name */
    public final Jk.i f53249s;

    /* renamed from: t, reason: collision with root package name */
    public final G f53250t;
    public final C4329c u;

    /* renamed from: v, reason: collision with root package name */
    public final Pk.i f53251v;

    static {
        ArraysKt.o0(new String[]{"equals", "hashCode", "getClass", "wait", "notify", "notifyAll", "toString"});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public j(Km.f r11, ak.InterfaceC1191j r12, gk.r r13, ak.InterfaceC1186e r14) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nk.j.<init>(Km.f, ak.j, gk.r, ak.e):void");
    }

    @Override // ak.InterfaceC1186e
    public final InterfaceC1186e A1() {
        return null;
    }

    @Override // ak.InterfaceC1186e
    public final Collection C() {
        return (List) this.f53247q.f53262q.invoke();
    }

    @Override // dk.AbstractC3006b, ak.InterfaceC1186e
    public final Jk.o L0() {
        return this.f53249s;
    }

    @Override // ak.InterfaceC1186e
    public final AbstractC1177V M0() {
        return null;
    }

    @Override // dk.AbstractC3006b, ak.InterfaceC1186e
    public final Jk.o O0() {
        return (o) super.O0();
    }

    @Override // ak.InterfaceC1205x
    public final boolean P0() {
        return false;
    }

    @Override // ak.InterfaceC1186e
    public final int P1() {
        return this.f53244l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v19, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r3v8 */
    @Override // ak.InterfaceC1186e
    public final Collection T() {
        Class[] clsArr;
        List emptyList;
        if (this.m != 2) {
            return CollectionsKt.emptyList();
        }
        Object obj = null;
        C4536a M8 = com.bumptech.glide.c.M(2, false, null, 7);
        Class clazz = this.f53240h.f45513a;
        Intrinsics.d(clazz, "clazz");
        C2959j c2959j = AbstractC2083t.f29451c;
        if (c2959j == null) {
            try {
                c2959j = new C2959j((Object) Class.class.getMethod("isSealed", null), (Object) Class.class.getMethod("getPermittedSubclasses", null), (Object) Class.class.getMethod("isRecord", null), (Object) Class.class.getMethod("getRecordComponents", null), 4, false);
            } catch (NoSuchMethodException unused) {
                c2959j = new C2959j(obj, obj, obj, obj, 4, false);
            }
            AbstractC2083t.f29451c = c2959j;
        }
        Method method = (Method) c2959j.f42406e;
        if (method == null) {
            clsArr = null;
        } else {
            Object invoke = method.invoke(clazz, null);
            Intrinsics.b(invoke, "null cannot be cast to non-null type kotlin.Array<java.lang.Class<*>>");
            clsArr = (Class[]) invoke;
        }
        if (clsArr != null) {
            emptyList = new ArrayList(clsArr.length);
            for (Class cls : clsArr) {
                emptyList.add(new gk.t(cls));
            }
        } else {
            emptyList = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((Iterable) emptyList).iterator();
        while (it.hasNext()) {
            InterfaceC1188g j10 = ((C2914i0) this.f53242j.f9364f).v((gk.t) it.next(), M8).x().j();
            InterfaceC1186e interfaceC1186e = j10 instanceof InterfaceC1186e ? (InterfaceC1186e) j10 : null;
            if (interfaceC1186e != null) {
                arrayList.add(interfaceC1186e);
            }
        }
        return CollectionsKt.w0(arrayList, new C4448h());
    }

    @Override // ak.InterfaceC1186e
    public final boolean a1() {
        return false;
    }

    @Override // ak.InterfaceC1189h
    public final boolean f() {
        return this.f53245o;
    }

    @Override // bk.InterfaceC1529a
    public final InterfaceC1536h getAnnotations() {
        return this.u;
    }

    @Override // ak.InterfaceC1186e, ak.InterfaceC1194m, ak.InterfaceC1205x
    public final C1195n getVisibility() {
        C1195n c1195n = AbstractC1196o.f20038a;
        i0 i0Var = this.n;
        if (Intrinsics.areEqual(i0Var, c1195n)) {
            Class<?> declaringClass = this.f53240h.f45513a.getDeclaringClass();
            if ((declaringClass != null ? new gk.r(declaringClass) : null) == null) {
                C1195n c1195n2 = AbstractC3990s.f50251a;
                Intrinsics.c(c1195n2, "{\n            JavaDescri…KAGE_VISIBILITY\n        }");
                return c1195n2;
            }
        }
        return Qb.a.E(i0Var);
    }

    @Override // ak.InterfaceC1186e
    public final boolean h1() {
        return false;
    }

    @Override // ak.InterfaceC1186e
    public final C3013i i0() {
        return null;
    }

    @Override // ak.InterfaceC1186e
    public final boolean isInline() {
        return false;
    }

    @Override // dk.y
    public final Jk.o n(Rk.f fVar) {
        C1169M c1169m = this.f53248r;
        Gk.e.j(c1169m.f20011a);
        return (o) ((Jk.o) io.sentry.config.a.M(c1169m.f20013c, C1169M.f20010e[0]));
    }

    @Override // ak.InterfaceC1186e, ak.InterfaceC1189h
    public final List o() {
        return (List) this.f53251v.invoke();
    }

    @Override // ak.InterfaceC1186e, ak.InterfaceC1205x
    public final int p() {
        return this.m;
    }

    @Override // ak.InterfaceC1186e
    public final boolean q() {
        return false;
    }

    @Override // ak.InterfaceC1205x
    public final boolean r1() {
        return false;
    }

    @Override // ak.InterfaceC1186e
    public final boolean r2() {
        return false;
    }

    public final o t() {
        return (o) super.O0();
    }

    public final String toString() {
        return "Lazy Java class " + Gk.e.h(this);
    }

    @Override // ak.InterfaceC1188g
    public final Q v() {
        return this.f53246p;
    }

    @Override // ak.InterfaceC1186e
    public final Jk.o z1() {
        return this.f53250t;
    }
}
