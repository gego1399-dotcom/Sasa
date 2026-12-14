package com.incognia.internal;

import androidx.room.I;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class np {
    public static final byte[] b(String str) {
        int collectionSizeOrDefault;
        if (str.length() % 2 != 0) {
            throw new IllegalStateException("Must have an even length");
        }
        za.i.i(2, 2);
        int length = str.length();
        int i10 = 0;
        ArrayList arrayList = new ArrayList((length / 2) + (length % 2 == 0 ? 0 : 1));
        while (i10 >= 0 && i10 < length) {
            int i11 = i10 + 2;
            CharSequence it = str.subSequence(i10, (i11 < 0 || i11 > length) ? length : i11);
            Intrinsics.d(it, "it");
            arrayList.add(it.toString());
            i10 = i11;
        }
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10);
        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            I.P(16);
            arrayList2.add(Byte.valueOf((byte) Integer.parseInt(str2, 16)));
        }
        return CollectionsKt.toByteArray(arrayList2);
    }
}
