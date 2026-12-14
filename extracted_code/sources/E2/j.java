package e2;

import Kj.n;
import d2.C2849e;
import f2.AbstractC3257g;
import f2.C3252b;
import f2.C3255e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.y;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class j extends Cj.i implements n {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ C2849e f43912j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ AbstractC3257g f43913k;

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        j jVar = new j(3, (Continuation) obj3);
        jVar.f43912j = (C2849e) obj;
        jVar.f43913k = (AbstractC3257g) obj2;
        return jVar.invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        int collectionSizeOrDefault;
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        C2849e c2849e = this.f43912j;
        AbstractC3257g abstractC3257g = this.f43913k;
        Set keySet = abstractC3257g.a().keySet();
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(keySet, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = keySet.iterator();
        while (it.hasNext()) {
            arrayList.add(((C3255e) it.next()).f44413a);
        }
        LinkedHashMap b7 = c2849e.b();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : b7.entrySet()) {
            if (!arrayList.contains((String) entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        C3252b c2 = abstractC3257g.c();
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            String str = (String) entry2.getKey();
            Object value = entry2.getValue();
            if (value instanceof Boolean) {
                c2.g(za.f.w(str), value);
            } else if (value instanceof Float) {
                c2.g(za.f.R(str), value);
            } else if (value instanceof Integer) {
                c2.g(za.f.j0(str), value);
            } else if (value instanceof Long) {
                c2.g(za.f.m0(str), value);
            } else if (value instanceof String) {
                c2.g(za.f.y0(str), value);
            } else if (value instanceof Set) {
                c2.g(za.f.z0(str), (Set) value);
            }
        }
        return new C3252b(y.A(c2.a()), true);
    }
}
