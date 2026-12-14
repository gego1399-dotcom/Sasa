package com.incognia.internal;

import bg.a;
import dg.C2968D;
import dg.M;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.s;

/* loaded from: classes.dex */
public final class gzW implements Gg {

    /* renamed from: W, reason: collision with root package name */
    public final MDG f37303W;

    /* renamed from: b, reason: collision with root package name */
    public final pl2 f37304b;

    /* renamed from: f9, reason: collision with root package name */
    public final AK f37305f9;
    public int gmP;
    public D5f sVU = aNe.f36890b;

    public gzW(pl2 pl2Var, MDG mdg, AK ak2) {
        this.f37304b = pl2Var;
        this.f37303W = mdg;
        this.f37305f9 = ak2;
    }

    @Override // com.incognia.internal.Gg
    public final void J() {
        this.sVU = tOI.f38169b;
    }

    @Override // com.incognia.internal.Gg
    public final pl2 b() {
        return this.f37304b;
    }

    @Override // com.incognia.internal.Gg
    public final void f9() {
        this.sVU = b66.f36939b;
        njO.b(this, new a(19, this));
    }

    @Override // com.incognia.internal.Gg
    public final D5f sVU() {
        return this.sVU;
    }

    public static final void b(gzW gzw) {
        int collectionSizeOrDefault;
        gzw.gmP = 0;
        AK ak2 = gzw.f37305f9;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f50892a = CollectionsKt.emptyList();
        ak2.f35138f9.W(new c0O(ak2, objectRef));
        List list = (List) objectRef.f50892a;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((xK) it.next()).sVU);
        }
        gzw.b(arrayList, jsl.f37516b, null, false);
    }

    @Override // com.incognia.internal.Gg
    public final void b(Cj0 cj0) {
        this.sVU = L4.f35829b;
        cj0.invoke();
    }

    public final void b(List list, rCM rcm, Function1 function1, boolean z5) {
        if (njO.b(this, new dg.N(list, function1, z5, this, rcm)) || function1 == null) {
            return;
        }
        function1.invoke(Boolean.FALSE);
    }

    public static final void b(List list, Function1 function1, boolean z5, gzW gzw, rCM rcm) {
        int collectionSizeOrDefault;
        try {
            if (list.isEmpty()) {
                if (function1 != null) {
                    function1.invoke(Boolean.TRUE);
                    return;
                }
                return;
            }
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
            ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                XD xd = (XD) it.next();
                arrayList.add(new xK(null, xd.gmP, xd.f36698f9, xd));
            }
            if (z5) {
                AK ak2 = gzw.f37305f9;
                s sVar = new s();
                ak2.f37752b.b(new VZP(sVar, ak2));
                if (sVar.f50898a) {
                    s sVar2 = new s();
                    ak2.f37752b.b(new VZP(sVar2, ak2));
                    if (sVar2.f50898a) {
                        ak2.f37752b.W(new bFl(ak2));
                        ak2.f37752b.b(nc.f37749b);
                    }
                }
                ak2.f35138f9.W(new tkE(arrayList, ak2));
            }
            gzw.f37303W.b(list, rcm, new M(gzw, function1, arrayList, list));
            gzw.gmP++;
        } catch (Throwable unused) {
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
            }
        }
    }

    public static final void b(gzW gzw, Function1 function1, List list, List list2, boolean z5, List list3) {
        njO.b(gzw, new C2968D(function1, z5, gzw, list, list3, list2));
    }

    public static final void b(Function1 function1, boolean z5, gzW gzw, List list, List list2, List list3) {
        int collectionSizeOrDefault;
        int collectionSizeOrDefault2;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z5));
        }
        gzw.gmP--;
        if (z5) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (list2.contains(((xK) obj).f38615W)) {
                    arrayList.add(obj);
                }
            }
            AK ak2 = gzw.f37305f9;
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10);
            ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj2 = arrayList.get(i10);
                i10++;
                arrayList2.add(((xK) obj2).f38615W);
            }
            if (!arrayList2.isEmpty()) {
                ak2.f37752b.b(new x(ak2, arrayList2));
            }
            if (list2.size() == list3.size() && gzw.gmP == 0) {
                AK ak3 = gzw.f37305f9;
                s sVar = new s();
                ak3.f35138f9.b(new Ko(sVar));
                if (sVar.f50898a) {
                    return;
                }
                AK ak4 = gzw.f37305f9;
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.f50892a = CollectionsKt.emptyList();
                ak4.f35138f9.W(new c0O(ak4, objectRef));
                List list4 = (List) objectRef.f50892a;
                collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10);
                ArrayList arrayList3 = new ArrayList(collectionSizeOrDefault2);
                Iterator it = list4.iterator();
                while (it.hasNext()) {
                    arrayList3.add(((xK) it.next()).sVU);
                }
                gzw.b(arrayList3, jsl.f37516b, null, false);
            }
        }
    }
}
