package jk;

import ak.InterfaceC1186e;
import bk.InterfaceC1530b;
import bk.InterfaceC1536h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import rk.C4736h;
import zk.C5432c;
import zk.C5435f;

/* renamed from: jk.d, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3975d {

    /* renamed from: c, reason: collision with root package name */
    public static final LinkedHashMap f50231c;

    /* renamed from: a, reason: collision with root package name */
    public final x f50232a;

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f50233b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (EnumC3973b enumC3973b : EnumC3973b.values()) {
            String str = enumC3973b.f50223a;
            if (linkedHashMap.get(str) == null) {
                linkedHashMap.put(str, enumC3973b);
            }
        }
        f50231c = linkedHashMap;
    }

    public C3975d(x javaTypeEnhancementState) {
        Intrinsics.d(javaTypeEnhancementState, "javaTypeEnhancementState");
        this.f50232a = javaTypeEnhancementState;
        this.f50233b = new ConcurrentHashMap();
    }

    public static ArrayList a(Object obj, boolean z5) {
        InterfaceC1530b interfaceC1530b = (InterfaceC1530b) obj;
        Intrinsics.d(interfaceC1530b, "<this>");
        Map a2 = interfaceC1530b.a();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : a2.entrySet()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, (!z5 || Intrinsics.areEqual((C5435f) entry.getKey(), AbstractC3960B.f50158b)) ? k((Ek.g) entry.getValue()) : CollectionsKt.emptyList());
        }
        return arrayList;
    }

    public static Object d(Object obj, C5432c c5432c) {
        for (Object obj2 : f(obj)) {
            if (Intrinsics.areEqual(e(obj2), c5432c)) {
                return obj2;
            }
        }
        return null;
    }

    public static C5432c e(Object obj) {
        InterfaceC1530b interfaceC1530b = (InterfaceC1530b) obj;
        Intrinsics.d(interfaceC1530b, "<this>");
        return interfaceC1530b.c();
    }

    public static Iterable f(Object obj) {
        InterfaceC1536h annotations;
        InterfaceC1530b interfaceC1530b = (InterfaceC1530b) obj;
        Intrinsics.d(interfaceC1530b, "<this>");
        InterfaceC1186e d7 = Gk.e.d(interfaceC1530b);
        return (d7 == null || (annotations = d7.getAnnotations()) == null) ? CollectionsKt.emptyList() : annotations;
    }

    public static boolean g(Object obj, C5432c c5432c) {
        Iterable f6 = f(obj);
        if ((f6 instanceof Collection) && ((Collection) f6).isEmpty()) {
            return false;
        }
        Iterator it = f6.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(e(it.next()), c5432c)) {
                return true;
            }
        }
        return false;
    }

    public static List k(Ek.g gVar) {
        if (!(gVar instanceof Ek.b)) {
            return gVar instanceof Ek.i ? kotlin.collections.o.h(((Ek.i) gVar).f4300c.c()) : CollectionsKt.emptyList();
        }
        Iterable iterable = (Iterable) ((Ek.b) gVar).f4298a;
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, k((Ek.g) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x012e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0016 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00fa  */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Object, java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final jk.y b(jk.y r14, bk.InterfaceC1536h r15) {
        /*
            Method dump skipped, instructions count: 379
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: jk.C3975d.b(jk.y, bk.h):jk.y");
    }

    public final C4736h c(Function1 function1, Object obj) {
        C4736h h6;
        C4736h h10 = h(obj, ((Boolean) function1.invoke(obj)).booleanValue());
        if (h10 != null) {
            return h10;
        }
        Object j10 = j(obj);
        if (j10 != null) {
            EnumC3964F i10 = i(obj);
            if (i10 == null) {
                i10 = this.f50232a.f50265a.f50268a;
            }
            if (i10 != EnumC3964F.IGNORE && (h6 = h(j10, ((Boolean) function1.invoke(j10)).booleanValue())) != null) {
                return C4736h.a(h6, null, i10 == EnumC3964F.WARN, 1);
            }
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0086, code lost:
    
        if (r10.equals("ALWAYS") != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008f, code lost:
    
        if (r10.equals(com.huawei.hms.framework.network.grs.GrsBaseInfo.CountryCodeSource.UNKNOWN) == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0098, code lost:
    
        if (r10.equals("NEVER") == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a1, code lost:
    
        if (r10.equals("MAYBE") == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00c6, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r0, jk.AbstractC3961C.m) != false) goto L57;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final rk.C4736h h(java.lang.Object r10, boolean r11) {
        /*
            r9 = this;
            zk.c r0 = e(r10)
            r1 = 0
            if (r0 != 0) goto L9
            goto Lda
        L9:
            jk.x r2 = r9.f50232a
            r2.getClass()
            jk.w r2 = jk.C3994w.f50263a
            java.lang.Object r2 = r2.invoke(r0)
            jk.F r2 = (jk.EnumC3964F) r2
            r2.getClass()
            jk.F r3 = jk.EnumC3964F.IGNORE
            if (r2 != r3) goto L1e
            return r1
        L1e:
            java.util.List r3 = jk.AbstractC3961C.f50178g
            boolean r3 = r3.contains(r0)
            r4 = 0
            r5 = 1
            rk.g r6 = rk.EnumC4735g.f54655b
            if (r3 == 0) goto L2c
            goto Lc8
        L2c:
            java.util.List r3 = jk.AbstractC3961C.f50181j
            boolean r3 = r3.contains(r0)
            rk.g r7 = rk.EnumC4735g.f54656c
            if (r3 == 0) goto L39
        L36:
            r6 = r7
            goto Lc8
        L39:
            zk.c r3 = jk.AbstractC3961C.f50172a
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r3 == 0) goto L43
            r3 = r5
            goto L49
        L43:
            zk.c r3 = jk.AbstractC3961C.f50175d
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
        L49:
            if (r3 == 0) goto L4d
            goto Lc8
        L4d:
            zk.c r3 = jk.AbstractC3961C.f50173b
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r3 == 0) goto L57
            r3 = r5
            goto L5d
        L57:
            zk.c r3 = jk.AbstractC3961C.f50176e
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
        L5d:
            rk.g r8 = rk.EnumC4735g.f54654a
            if (r3 == 0) goto L64
        L61:
            r6 = r8
            goto Lc8
        L64:
            zk.c r3 = jk.AbstractC3961C.f50179h
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r3 == 0) goto La4
            java.util.ArrayList r10 = a(r10, r4)
            java.lang.Object r10 = kotlin.collections.CollectionsKt.K(r10)
            java.lang.String r10 = (java.lang.String) r10
            if (r10 == 0) goto L36
            int r0 = r10.hashCode()
            switch(r0) {
                case 73135176: goto L9b;
                case 74175084: goto L92;
                case 433141802: goto L89;
                case 1933739535: goto L80;
                default: goto L7f;
            }
        L7f:
            goto Lda
        L80:
            java.lang.String r0 = "ALWAYS"
            boolean r10 = r10.equals(r0)
            if (r10 == 0) goto Lda
            goto L36
        L89:
            java.lang.String r0 = "UNKNOWN"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L61
            goto Lda
        L92:
            java.lang.String r0 = "NEVER"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto Lc8
            goto Lda
        L9b:
            java.lang.String r0 = "MAYBE"
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto Lc8
            goto Lda
        La4:
            zk.c r10 = jk.AbstractC3961C.f50182k
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r10)
            if (r10 == 0) goto Lad
            goto Lc8
        Lad:
            zk.c r10 = jk.AbstractC3961C.f50183l
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r10)
            if (r10 == 0) goto Lb6
            goto L36
        Lb6:
            zk.c r10 = jk.AbstractC3961C.n
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r10)
            if (r10 == 0) goto Lc0
            goto L36
        Lc0:
            zk.c r10 = jk.AbstractC3961C.m
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r10)
            if (r10 == 0) goto Lda
        Lc8:
            rk.h r10 = new rk.h
            jk.F r0 = jk.EnumC3964F.WARN
            if (r2 != r0) goto Ld0
            r0 = r5
            goto Ld1
        Ld0:
            r0 = r4
        Ld1:
            if (r0 != 0) goto Ld5
            if (r11 == 0) goto Ld6
        Ld5:
            r4 = r5
        Ld6:
            r10.<init>(r6, r4)
            return r10
        Lda:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: jk.C3975d.h(java.lang.Object, boolean):rk.h");
    }

    public final EnumC3964F i(Object obj) {
        String str;
        x xVar = this.f50232a;
        EnumC3964F enumC3964F = (EnumC3964F) xVar.f50265a.f50270c.get(e(obj));
        if (enumC3964F != null) {
            return enumC3964F;
        }
        Object d7 = d(obj, AbstractC3974c.f50227d);
        if (d7 == null || (str = (String) CollectionsKt.K(a(d7, false))) == null) {
            return null;
        }
        EnumC3964F enumC3964F2 = xVar.f50265a.f50269b;
        if (enumC3964F2 != null) {
            return enumC3964F2;
        }
        int hashCode = str.hashCode();
        if (hashCode == -2137067054) {
            if (str.equals("IGNORE")) {
                return EnumC3964F.IGNORE;
            }
            return null;
        }
        if (hashCode == -1838656823) {
            if (str.equals("STRICT")) {
                return EnumC3964F.STRICT;
            }
            return null;
        }
        if (hashCode == 2656902 && str.equals("WARN")) {
            return EnumC3964F.WARN;
        }
        return null;
    }

    public final Object j(Object annotation) {
        Object obj;
        Intrinsics.d(annotation, "annotation");
        if (!this.f50232a.f50265a.f50272e) {
            if (CollectionsKt.D(AbstractC3974c.f50230g, e(annotation)) || g(annotation, AbstractC3974c.f50225b)) {
                return annotation;
            }
            if (g(annotation, AbstractC3974c.f50224a)) {
                InterfaceC1186e d7 = Gk.e.d((InterfaceC1530b) annotation);
                Intrinsics.checkNotNull(d7);
                ConcurrentHashMap concurrentHashMap = this.f50233b;
                Object obj2 = concurrentHashMap.get(d7);
                if (obj2 != null) {
                    return obj2;
                }
                Iterator it = f(annotation).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = j(it.next());
                    if (obj != null) {
                        break;
                    }
                }
                if (obj != null) {
                    Object putIfAbsent = concurrentHashMap.putIfAbsent(d7, obj);
                    return putIfAbsent == null ? obj : putIfAbsent;
                }
            }
        }
        return null;
    }
}
