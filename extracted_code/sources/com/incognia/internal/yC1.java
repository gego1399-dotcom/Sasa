package com.incognia.internal;

import Va.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;

/* loaded from: classes.dex */
public final class yC1 {

    /* renamed from: W, reason: collision with root package name */
    public static final String f38671W = (String) wGk.Yq.getValue();

    /* renamed from: b, reason: collision with root package name */
    public final MDG f38672b;

    public yC1(MDG mdg) {
        this.f38672b = mdg;
    }

    public static final void b(y6 y6Var, boolean z5, List list) {
        if (y6Var != null) {
            y6Var.b(z5);
        }
    }

    public final void b(List list, rCM rcm, y6 y6Var) {
        int collectionSizeOrDefault;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PIe pIe = (PIe) it.next();
            arrayList.add(new XD(f38671W, vkA.b(pIe), pIe.f36205b, pIe.f36203W));
        }
        this.f38672b.b(arrayList, rcm, new j(19, y6Var));
    }
}
