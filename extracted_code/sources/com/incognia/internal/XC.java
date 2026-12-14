package com.incognia.internal;

import j0.f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.NoSuchElementException;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.text.StringsKt;

/* loaded from: classes.dex */
public abstract class XC {
    public static String b(String str, String[][] strArr) {
        int collectionSizeOrDefault;
        int i10;
        Integer num;
        int i11;
        Qj.g K5 = ArraysKt.K(strArr[0]);
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(K5, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        int i12 = K5.f12958b;
        int i13 = K5.f12959c;
        boolean z5 = i13 <= 0 ? i12 <= 0 : i12 >= 0;
        int i14 = z5 ? 0 : i12;
        while (z5) {
            if (i14 != i12) {
                i10 = i14 + i13;
            } else {
                if (!z5) {
                    throw new NoSuchElementException();
                }
                z5 = false;
                i10 = i14;
            }
            if (strArr.length == 0) {
                num = null;
            } else {
                Integer valueOf = Integer.valueOf(strArr[0][i14].length());
                Qj.g gVar = new Qj.g(1, strArr.length - 1, 1);
                int i15 = gVar.f12958b;
                int i16 = gVar.f12959c;
                boolean z6 = i16 <= 0 ? 1 >= i15 : 1 <= i15;
                int i17 = z6 ? 1 : i15;
                while (z6) {
                    if (i17 != i15) {
                        i11 = i17 + i16;
                    } else {
                        if (!z6) {
                            throw new NoSuchElementException();
                        }
                        z6 = false;
                        i11 = i17;
                    }
                    Integer valueOf2 = Integer.valueOf(strArr[i17][i14].length());
                    if (valueOf.compareTo(valueOf2) < 0) {
                        valueOf = valueOf2;
                    }
                    i17 = i11;
                }
                num = valueOf;
            }
            arrayList.add(Integer.valueOf(num != null ? num.intValue() : 0));
            i14 = i10;
        }
        int c2 = f.c(strArr[0].length, 2, 2, CollectionsKt.y0(arrayList));
        String i18 = kotlin.text.p.i1(c2, "═");
        StringBuilder sb2 = new StringBuilder(" \n");
        sb2.append(String.format("╔%s╗\n", Arrays.copyOf(new Object[]{i18}, 1)));
        sb2.append("║ ");
        int length = (c2 - 2) - str.length();
        int i19 = length / 2;
        sb2.append(kotlin.text.p.i1(i19, " ") + str + kotlin.text.p.i1(length - i19, " "));
        sb2.append(" ║\n");
        sb2.append(String.format("╠%s╣\n", Arrays.copyOf(new Object[]{i18}, 1)));
        int length2 = strArr.length;
        for (int i20 = 0; i20 < length2; i20++) {
            sb2.append("║ ");
            int length3 = strArr[i20].length;
            for (int i21 = 0; i21 < length3; i21++) {
                sb2.append(StringsKt.L1(((Number) arrayList.get(i21)).intValue(), strArr[i20][i21]));
                sb2.append(" ║ ");
            }
            sb2.delete(sb2.length() - 3, sb2.length());
            sb2.append(" ║\n");
        }
        sb2.append(String.format("╚%s╝\n", Arrays.copyOf(new Object[]{i18}, 1)));
        return sb2.toString();
    }
}
