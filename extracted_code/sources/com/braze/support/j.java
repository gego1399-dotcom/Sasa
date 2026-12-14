package com.braze.support;

import B5.C0182h;
import Rh.C;
import com.braze.support.BrazeLogger;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public static final j f25341a = new j();

    public static final EnumSet a(Class targetEnumClass, Set sourceStringSet) {
        Intrinsics.d(targetEnumClass, "targetEnumClass");
        Intrinsics.d(sourceStringSet, "sourceStringSet");
        EnumSet noneOf = EnumSet.noneOf(targetEnumClass);
        Iterator it = sourceStringSet.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            try {
                Locale US = Locale.US;
                Intrinsics.c(US, "US");
                String upperCase = str.toUpperCase(US);
                Intrinsics.c(upperCase, "toUpperCase(...)");
                noneOf.add(Enum.valueOf(targetEnumClass, upperCase));
            } catch (Exception e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) f25341a, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new C0182h(str, 29), 4, (Object) null);
            }
        }
        Intrinsics.checkNotNull(noneOf);
        return noneOf;
    }

    public static final String a(String str) {
        return C.p("Failed to create valid enum from string: ", str);
    }

    public static final Set a(EnumSet sourceEnumSet) {
        int collectionSizeOrDefault;
        Intrinsics.d(sourceEnumSet, "sourceEnumSet");
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(sourceEnumSet, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = sourceEnumSet.iterator();
        while (it.hasNext()) {
            arrayList.add(((Enum) it.next()).name());
        }
        return CollectionsKt.K0(arrayList);
    }
}
