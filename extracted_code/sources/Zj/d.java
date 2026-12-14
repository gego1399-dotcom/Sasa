package Zj;

import A.B;
import Rd.A0;
import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import zk.AbstractC5437h;
import zk.C5431b;
import zk.C5432c;
import zk.C5434e;
import zk.C5435f;
import zk.C5438i;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final String f19336a;

    /* renamed from: b, reason: collision with root package name */
    public static final String f19337b;

    /* renamed from: c, reason: collision with root package name */
    public static final String f19338c;

    /* renamed from: d, reason: collision with root package name */
    public static final String f19339d;

    /* renamed from: e, reason: collision with root package name */
    public static final C5431b f19340e;

    /* renamed from: f, reason: collision with root package name */
    public static final C5432c f19341f;

    /* renamed from: g, reason: collision with root package name */
    public static final C5431b f19342g;

    /* renamed from: h, reason: collision with root package name */
    public static final HashMap f19343h;

    /* renamed from: i, reason: collision with root package name */
    public static final HashMap f19344i;

    /* renamed from: j, reason: collision with root package name */
    public static final HashMap f19345j;

    /* renamed from: k, reason: collision with root package name */
    public static final HashMap f19346k;

    /* renamed from: l, reason: collision with root package name */
    public static final HashMap f19347l;
    public static final HashMap m;
    public static final List n;

    static {
        StringBuilder sb2 = new StringBuilder();
        Yj.e eVar = Yj.e.f18959d;
        sb2.append(eVar.f18964a.f59206a.toString());
        sb2.append('.');
        sb2.append(eVar.f18965b);
        f19336a = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        Yj.e eVar2 = Yj.e.f18961f;
        sb3.append(eVar2.f18964a.f59206a.toString());
        sb3.append('.');
        sb3.append(eVar2.f18965b);
        f19337b = sb3.toString();
        StringBuilder sb4 = new StringBuilder();
        Yj.e eVar3 = Yj.e.f18960e;
        sb4.append(eVar3.f18964a.f59206a.toString());
        sb4.append('.');
        sb4.append(eVar3.f18965b);
        f19338c = sb4.toString();
        StringBuilder sb5 = new StringBuilder();
        Yj.e eVar4 = Yj.e.f18962g;
        sb5.append(eVar4.f18964a.f59206a.toString());
        sb5.append('.');
        sb5.append(eVar4.f18965b);
        f19339d = sb5.toString();
        C5431b j10 = C5431b.j(new C5432c("kotlin.jvm.functions.FunctionN"));
        f19340e = j10;
        f19341f = j10.b();
        f19342g = C5438i.n;
        d(Class.class);
        f19343h = new HashMap();
        f19344i = new HashMap();
        f19345j = new HashMap();
        f19346k = new HashMap();
        f19347l = new HashMap();
        m = new HashMap();
        C5431b j11 = C5431b.j(Xj.m.f18425A);
        C5432c c5432c = Xj.m.f18433I;
        C5432c g8 = j11.g();
        C5432c g9 = j11.g();
        Intrinsics.c(g9, "kotlinReadOnly.packageFqName");
        C5432c U10 = A0.U(c5432c, g9);
        c cVar = new c(d(Iterable.class), j11, new C5431b(g8, U10, false));
        C5431b j12 = C5431b.j(Xj.m.f18474z);
        C5432c c5432c2 = Xj.m.f18432H;
        C5432c g10 = j12.g();
        C5432c g11 = j12.g();
        Intrinsics.c(g11, "kotlinReadOnly.packageFqName");
        c cVar2 = new c(d(Iterator.class), j12, new C5431b(g10, A0.U(c5432c2, g11), false));
        C5431b j13 = C5431b.j(Xj.m.f18426B);
        C5432c c5432c3 = Xj.m.f18434J;
        C5432c g12 = j13.g();
        C5432c g13 = j13.g();
        Intrinsics.c(g13, "kotlinReadOnly.packageFqName");
        c cVar3 = new c(d(Collection.class), j13, new C5431b(g12, A0.U(c5432c3, g13), false));
        C5431b j14 = C5431b.j(Xj.m.f18427C);
        C5432c c5432c4 = Xj.m.f18435K;
        C5432c g14 = j14.g();
        C5432c g15 = j14.g();
        Intrinsics.c(g15, "kotlinReadOnly.packageFqName");
        c cVar4 = new c(d(List.class), j14, new C5431b(g14, A0.U(c5432c4, g15), false));
        C5431b j15 = C5431b.j(Xj.m.f18429E);
        C5432c c5432c5 = Xj.m.f18437M;
        C5432c g16 = j15.g();
        C5432c g17 = j15.g();
        Intrinsics.c(g17, "kotlinReadOnly.packageFqName");
        c cVar5 = new c(d(Set.class), j15, new C5431b(g16, A0.U(c5432c5, g17), false));
        C5431b j16 = C5431b.j(Xj.m.f18428D);
        C5432c c5432c6 = Xj.m.f18436L;
        C5432c g18 = j16.g();
        C5432c g19 = j16.g();
        Intrinsics.c(g19, "kotlinReadOnly.packageFqName");
        c cVar6 = new c(d(ListIterator.class), j16, new C5431b(g18, A0.U(c5432c6, g19), false));
        C5432c c5432c7 = Xj.m.f18430F;
        C5431b j17 = C5431b.j(c5432c7);
        C5432c c5432c8 = Xj.m.f18438N;
        C5432c g20 = j17.g();
        C5432c g21 = j17.g();
        Intrinsics.c(g21, "kotlinReadOnly.packageFqName");
        c cVar7 = new c(d(Map.class), j17, new C5431b(g20, A0.U(c5432c8, g21), false));
        C5431b d7 = C5431b.j(c5432c7).d(Xj.m.f18431G.f());
        C5432c c5432c9 = Xj.m.f18439O;
        C5432c g22 = d7.g();
        C5432c g23 = d7.g();
        Intrinsics.c(g23, "kotlinReadOnly.packageFqName");
        List<c> listOf = CollectionsKt.listOf(cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, new c(d(Map.Entry.class), d7, new C5431b(g22, A0.U(c5432c9, g23), false)));
        n = listOf;
        c(Object.class, Xj.m.f18451a);
        c(String.class, Xj.m.f18457f);
        c(CharSequence.class, Xj.m.f18456e);
        a(d(Throwable.class), C5431b.j(Xj.m.f18462k));
        c(Cloneable.class, Xj.m.f18454c);
        c(Number.class, Xj.m.f18460i);
        a(d(Comparable.class), C5431b.j(Xj.m.f18463l));
        c(Enum.class, Xj.m.f18461j);
        a(d(Annotation.class), C5431b.j(Xj.m.f18468s));
        for (c cVar8 : listOf) {
            C5431b c5431b = cVar8.f19333a;
            C5431b c5431b2 = cVar8.f19334b;
            C5431b c5431b3 = cVar8.f19335c;
            a(c5431b, c5431b2);
            b(c5431b3.b(), c5431b);
            f19347l.put(c5431b3, c5431b2);
            m.put(c5431b2, c5431b3);
            C5432c b7 = c5431b2.b();
            C5432c b8 = c5431b3.b();
            HashMap hashMap = f19345j;
            C5434e i10 = c5431b3.b().i();
            Intrinsics.c(i10, "mutableClassId.asSingleFqName().toUnsafe()");
            hashMap.put(i10, b7);
            HashMap hashMap2 = f19346k;
            C5434e i11 = b7.i();
            Intrinsics.c(i11, "readOnlyFqName.toUnsafe()");
            hashMap2.put(i11, b8);
        }
        for (Hk.c cVar9 : Hk.c.values()) {
            C5431b j18 = C5431b.j(cVar9.e());
            Xj.j d8 = cVar9.d();
            Intrinsics.c(d8, "jvmType.primitiveType");
            a(j18, C5431b.j(Xj.n.f18484j.c(d8.f18414a)));
        }
        for (C5431b c5431b4 : Xj.d.f18393a) {
            a(C5431b.j(new C5432c("kotlin.jvm.internal." + c5431b4.i().b() + "CompanionObject")), c5431b4.d(AbstractC5437h.f59219b));
        }
        for (int i12 = 0; i12 < 23; i12++) {
            a(C5431b.j(new C5432c(j0.f.f(i12, "kotlin.jvm.functions.Function"))), new C5431b(Xj.n.f18484j, C5435f.e("Function" + i12)));
            b(new C5432c(B.j(i12, f19337b, new StringBuilder())), f19342g);
        }
        for (int i13 = 0; i13 < 22; i13++) {
            Yj.e eVar5 = Yj.e.f18962g;
            b(new C5432c((eVar5.f18964a.f59206a.toString() + '.' + eVar5.f18965b) + i13), f19342g);
        }
        b(Xj.m.f18453b.g(), d(Void.class));
    }

    public static void a(C5431b c5431b, C5431b c5431b2) {
        C5434e i10 = c5431b.b().i();
        Intrinsics.c(i10, "javaClassId.asSingleFqName().toUnsafe()");
        f19343h.put(i10, c5431b2);
        b(c5431b2.b(), c5431b);
    }

    public static void b(C5432c c5432c, C5431b c5431b) {
        C5434e i10 = c5432c.i();
        Intrinsics.c(i10, "kotlinFqNameUnsafe.toUnsafe()");
        f19344i.put(i10, c5431b);
    }

    public static void c(Class cls, C5434e c5434e) {
        a(d(cls), C5431b.j(c5434e.g()));
    }

    public static C5431b d(Class cls) {
        if (!cls.isPrimitive()) {
            cls.isArray();
        }
        Class<?> declaringClass = cls.getDeclaringClass();
        return declaringClass == null ? C5431b.j(new C5432c(cls.getCanonicalName())) : d(declaringClass).d(C5435f.e(cls.getSimpleName()));
    }

    public static boolean e(C5434e c5434e, String str) {
        Integer o12;
        String str2 = c5434e.f59211a;
        if (str2 != null) {
            String X12 = StringsKt.X1(str2, str, "");
            return X12.length() > 0 && !StringsKt.U1(X12, '0') && (o12 = kotlin.text.p.o1(X12)) != null && o12.intValue() >= 23;
        }
        C5434e.a(4);
        throw null;
    }

    public static C5431b f(C5434e c5434e) {
        return (e(c5434e, f19336a) || e(c5434e, f19338c)) ? f19340e : (e(c5434e, f19337b) || e(c5434e, f19339d)) ? f19342g : (C5431b) f19344i.get(c5434e);
    }
}
