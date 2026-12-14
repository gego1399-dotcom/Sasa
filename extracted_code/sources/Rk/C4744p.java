package rk;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.v;
import kotlin.collections.w;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: rk.p, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4744p {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f54673a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public Pair f54674b = new Pair("V", null);

    public C4744p(C4745q c4745q, String str) {
    }

    public final void a(String type, C4732d... c4732dArr) {
        int collectionSizeOrDefault;
        C4747s c4747s;
        Intrinsics.d(type, "type");
        if (c4732dArr.length == 0) {
            c4747s = null;
        } else {
            al.t tVar = new al.t(2, new com.deliveryhero.perseus.e(15, c4732dArr));
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(tVar, 10);
            int l10 = z.l(collectionSizeOrDefault);
            if (l10 < 16) {
                l10 = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(l10);
            Iterator it = tVar.iterator();
            while (true) {
                w wVar = (w) it;
                if (!wVar.f50857a.hasNext()) {
                    break;
                }
                v vVar = (v) wVar.next();
                linkedHashMap.put(Integer.valueOf(vVar.f50855a), (C4732d) vVar.f50856b);
            }
            c4747s = new C4747s(linkedHashMap);
        }
        this.f54673a.add(new Pair(type, c4747s));
    }

    public final void b(Hk.c type) {
        Intrinsics.d(type, "type");
        String c2 = type.c();
        Intrinsics.c(c2, "type.desc");
        this.f54674b = new Pair(c2, null);
    }

    public final void c(String type, C4732d... c4732dArr) {
        int collectionSizeOrDefault;
        Intrinsics.d(type, "type");
        al.t tVar = new al.t(2, new com.deliveryhero.perseus.e(15, c4732dArr));
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(tVar, 10);
        int l10 = z.l(collectionSizeOrDefault);
        if (l10 < 16) {
            l10 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(l10);
        Iterator it = tVar.iterator();
        while (true) {
            w wVar = (w) it;
            if (!wVar.f50857a.hasNext()) {
                this.f54674b = new Pair(type, new C4747s(linkedHashMap));
                return;
            } else {
                v vVar = (v) wVar.next();
                linkedHashMap.put(Integer.valueOf(vVar.f50855a), (C4732d) vVar.f50856b);
            }
        }
    }
}
