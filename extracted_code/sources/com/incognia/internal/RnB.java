package com.incognia.internal;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes.dex */
public abstract class RnB {
    public static final ArrayList b(String str) {
        if (str.length() == 0) {
            return null;
        }
        List Q12 = StringsKt.Q1(str, new String[]{","}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : Q12) {
            String str2 = (String) obj;
            if (str2.length() > 0 && !Intrinsics.areEqual(str2, "null")) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
