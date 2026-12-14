package com.incognia.internal;

import java.util.ArrayList;

/* loaded from: classes4.dex */
public abstract class wNN {
    public static final void b(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, int i10) {
        if (i10 == arrayList2.size()) {
            arrayList.add(arrayList3);
            return;
        }
        int i11 = i10 + 1;
        b(arrayList, arrayList2, new ArrayList(arrayList3), i11);
        arrayList3.add(arrayList2.get(i10));
        b(arrayList, arrayList2, new ArrayList(arrayList3), i11);
    }
}
