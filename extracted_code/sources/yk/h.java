package yk;

import A.B;
import Ak.AbstractC0105b;
import Ak.C0109f;
import Ak.C0113j;
import Ak.C0119p;
import Ak.C0122t;
import Ak.K;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import r2.AbstractC4687a;
import r3.AbstractC4694c;
import uk.C;
import uk.C4982a;
import uk.C4991j;
import uk.C4993l;
import uk.C5005y;
import uk.G;
import uk.Q;
import uk.Z;
import wk.C5123b;
import wk.InterfaceC5126e;
import xk.j;
import xk.k;

/* loaded from: classes4.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public static final C0113j f58562a;

    static {
        C0113j c0113j = new C0113j();
        c0113j.a(k.f57759a);
        c0113j.a(k.f57760b);
        c0113j.a(k.f57761c);
        c0113j.a(k.f57762d);
        c0113j.a(k.f57763e);
        c0113j.a(k.f57764f);
        c0113j.a(k.f57765g);
        c0113j.a(k.f57766h);
        c0113j.a(k.f57767i);
        c0113j.a(k.f57768j);
        c0113j.a(k.f57769k);
        c0113j.a(k.f57770l);
        c0113j.a(k.m);
        c0113j.a(k.n);
        f58562a = c0113j;
    }

    public static e a(C4993l proto, InterfaceC5126e nameResolver, I3.k typeTable) {
        int collectionSizeOrDefault;
        String T7;
        Intrinsics.d(proto, "proto");
        Intrinsics.d(nameResolver, "nameResolver");
        Intrinsics.d(typeTable, "typeTable");
        C0119p constructorSignature = k.f57759a;
        Intrinsics.c(constructorSignature, "constructorSignature");
        xk.c cVar = (xk.c) AbstractC4687a.f(proto, constructorSignature);
        String string = (cVar == null || !cVar.j()) ? "<init>" : nameResolver.getString(cVar.f57703c);
        if (cVar == null || !cVar.i()) {
            List list = proto.f56337e;
            Intrinsics.c(list, "proto.valueParameterList");
            List<Z> list2 = list;
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
            ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
            for (Z it : list2) {
                Intrinsics.c(it, "it");
                String f6 = f(AbstractC4694c.r(it, typeTable), nameResolver);
                if (f6 == null) {
                    return null;
                }
                arrayList.add(f6);
            }
            T7 = CollectionsKt.T(arrayList, "", "(", ")V", null, 56);
        } else {
            T7 = nameResolver.getString(cVar.f57704d);
        }
        return new e(string, T7);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v2 java.lang.String, still in use, count: 2, list:
          (r4v2 java.lang.String) from 0x0052: IF  (r4v2 java.lang.String) == (null java.lang.String)  -> B:23:0x0054 A[HIDDEN]
          (r4v2 java.lang.String) from 0x0055: PHI (r4v3 java.lang.String) = (r4v2 java.lang.String), (r4v5 java.lang.String) binds: [B:20:0x0052, B:15:0x0043] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:114)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:62)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:45)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:67)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:35)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:34)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    public static yk.d b(uk.G r4, wk.InterfaceC5126e r5, I3.k r6, boolean r7) {
        /*
            java.lang.String r0 = "proto"
            kotlin.jvm.internal.Intrinsics.d(r4, r0)
            java.lang.String r0 = "nameResolver"
            kotlin.jvm.internal.Intrinsics.d(r5, r0)
            java.lang.String r0 = "typeTable"
            kotlin.jvm.internal.Intrinsics.d(r6, r0)
            Ak.p r0 = xk.k.f57762d
            java.lang.String r1 = "propertySignature"
            kotlin.jvm.internal.Intrinsics.c(r0, r1)
            java.lang.Object r0 = r2.AbstractC4687a.f(r4, r0)
            xk.e r0 = (xk.e) r0
            r1 = 0
            if (r0 != 0) goto L20
            goto L54
        L20:
            int r2 = r0.f57716b
            r3 = 1
            r2 = r2 & r3
            if (r2 != r3) goto L29
            xk.b r0 = r0.f57717c
            goto L2a
        L29:
            r0 = r1
        L2a:
            if (r0 != 0) goto L2f
            if (r7 == 0) goto L2f
            goto L54
        L2f:
            if (r0 == 0) goto L39
            int r7 = r0.f57694b
            r7 = r7 & r3
            if (r7 != r3) goto L39
            int r7 = r0.f57695c
            goto L3b
        L39:
            int r7 = r4.f56006f
        L3b:
            if (r0 == 0) goto L4a
            int r2 = r0.f57694b
            r3 = 2
            r2 = r2 & r3
            if (r2 != r3) goto L4a
            int r4 = r0.f57696d
            java.lang.String r4 = r5.getString(r4)
            goto L55
        L4a:
            uk.Q r4 = r3.AbstractC4694c.m(r4, r6)
            java.lang.String r4 = f(r4, r5)
            if (r4 != 0) goto L55
        L54:
            return r1
        L55:
            yk.d r6 = new yk.d
            java.lang.String r5 = r5.getString(r7)
            r6.<init>(r5, r4)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: yk.h.b(uk.G, wk.e, I3.k, boolean):yk.d");
    }

    public static e d(C5005y proto, InterfaceC5126e nameResolver, I3.k typeTable) {
        int collectionSizeOrDefault;
        int collectionSizeOrDefault2;
        String q5;
        Intrinsics.d(proto, "proto");
        Intrinsics.d(nameResolver, "nameResolver");
        Intrinsics.d(typeTable, "typeTable");
        C0119p methodSignature = k.f57760b;
        Intrinsics.c(methodSignature, "methodSignature");
        xk.c cVar = (xk.c) AbstractC4687a.f(proto, methodSignature);
        int i10 = (cVar == null || !cVar.j()) ? proto.f56427f : cVar.f57703c;
        if (cVar == null || !cVar.i()) {
            List X10 = CollectionsKt.X(AbstractC4694c.k(proto, typeTable));
            List list = proto.f56434o;
            Intrinsics.c(list, "proto.valueParameterList");
            List<Z> list2 = list;
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
            ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
            for (Z it : list2) {
                Intrinsics.c(it, "it");
                arrayList.add(AbstractC4694c.r(it, typeTable));
            }
            ArrayList h02 = CollectionsKt.h0(X10, arrayList);
            collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(h02, 10);
            ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault2);
            Iterator it2 = h02.iterator();
            while (it2.hasNext()) {
                String f6 = f((Q) it2.next(), nameResolver);
                if (f6 == null) {
                    return null;
                }
                arrayList2.add(f6);
            }
            String f10 = f(AbstractC4694c.l(proto, typeTable), nameResolver);
            if (f10 == null) {
                return null;
            }
            q5 = B.q(new StringBuilder(), CollectionsKt.T(arrayList2, "", "(", ")", null, 56), f10);
        } else {
            q5 = nameResolver.getString(cVar.f57704d);
        }
        return new e(nameResolver.getString(i10), q5);
    }

    public static final boolean e(G proto) {
        Intrinsics.d(proto, "proto");
        C5123b c5123b = c.f58550a;
        Object i10 = proto.i(k.f57763e);
        Intrinsics.c(i10, "proto.getExtension(JvmProtoBuf.flags)");
        return c5123b.e(((Number) i10).intValue()).booleanValue();
    }

    public static String f(Q q5, InterfaceC5126e interfaceC5126e) {
        if (q5.n()) {
            return b.b(interfaceC5126e.j(q5.f56089i));
        }
        return null;
    }

    public static final Pair g(String[] strArr, String[] strings) {
        Intrinsics.d(strings, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(a.a(strArr));
        g h6 = h(byteArrayInputStream, strings);
        C4982a c4982a = C4991j.f56296K;
        c4982a.getClass();
        C0109f c0109f = new C0109f(byteArrayInputStream);
        AbstractC0105b abstractC0105b = (AbstractC0105b) c4982a.a(c0109f, f58562a);
        try {
            c0109f.a(0);
            if (abstractC0105b.isInitialized()) {
                return new Pair(h6, (C4991j) abstractC0105b);
            }
            C0122t c0122t = new C0122t(new K().getMessage());
            c0122t.f944a = abstractC0105b;
            throw c0122t;
        } catch (C0122t e10) {
            e10.f944a = abstractC0105b;
            throw e10;
        }
    }

    public static g h(ByteArrayInputStream byteArrayInputStream, String[] strArr) {
        j jVar = (j) j.f57752h.b(byteArrayInputStream, f58562a);
        Intrinsics.c(jVar, "parseDelimitedFrom(this, EXTENSION_REGISTRY)");
        return new g(jVar, strArr);
    }

    public static final Pair i(String[] data, String[] strings) {
        Intrinsics.d(data, "data");
        Intrinsics.d(strings, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(a.a(data));
        g h6 = h(byteArrayInputStream, strings);
        C4982a c4982a = C.f55963l;
        c4982a.getClass();
        C0109f c0109f = new C0109f(byteArrayInputStream);
        AbstractC0105b abstractC0105b = (AbstractC0105b) c4982a.a(c0109f, f58562a);
        try {
            c0109f.a(0);
            if (abstractC0105b.isInitialized()) {
                return new Pair(h6, (C) abstractC0105b);
            }
            C0122t c0122t = new C0122t(new K().getMessage());
            c0122t.f944a = abstractC0105b;
            throw c0122t;
        } catch (C0122t e10) {
            e10.f944a = abstractC0105b;
            throw e10;
        }
    }
}
