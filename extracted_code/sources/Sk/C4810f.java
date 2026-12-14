package sk;

import Qk.AbstractC0744z;
import Qk.F;
import Rh.C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ok.C4541f;
import uk.Q;

/* renamed from: sk.f, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4810f implements Mk.m {

    /* renamed from: b, reason: collision with root package name */
    public static final C4810f f54919b = new C4810f();

    /* renamed from: c, reason: collision with root package name */
    public static final C4810f f54920c = new C4810f();

    /* renamed from: d, reason: collision with root package name */
    public static final C4810f f54921d = new C4810f();

    public static String[] a(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add("<init>(" + str + ")V");
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static k b(String representation) {
        Hk.c cVar;
        Intrinsics.d(representation, "representation");
        char charAt = representation.charAt(0);
        Hk.c[] values = Hk.c.values();
        int length = values.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                cVar = null;
                break;
            }
            cVar = values[i10];
            if (cVar.c().charAt(0) == charAt) {
                break;
            }
            i10++;
        }
        if (cVar != null) {
            return new C4814j(cVar);
        }
        if (charAt == 'V') {
            return new C4814j(null);
        }
        if (charAt == '[') {
            String substring = representation.substring(1);
            Intrinsics.c(substring, "this as java.lang.String).substring(startIndex)");
            return new C4812h(b(substring));
        }
        if (charAt == 'L') {
            StringsKt.A1(representation, ';');
        }
        String substring2 = representation.substring(1, representation.length() - 1);
        Intrinsics.c(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
        return new C4813i(substring2);
    }

    public static C4813i d(String internalName) {
        Intrinsics.d(internalName, "internalName");
        return new C4813i(internalName);
    }

    public static LinkedHashSet e(String internalName, String... signatures) {
        Intrinsics.d(internalName, "internalName");
        Intrinsics.d(signatures, "signatures");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String str : signatures) {
            linkedHashSet.add(internalName + '.' + str);
        }
        return linkedHashSet;
    }

    public static LinkedHashSet f(String str, String... signatures) {
        Intrinsics.d(signatures, "signatures");
        return e("java/lang/".concat(str), (String[]) Arrays.copyOf(signatures, signatures.length));
    }

    public static LinkedHashSet g(String str, String... strArr) {
        return e("java/util/".concat(str), (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static String h(k type) {
        String c2;
        Intrinsics.d(type, "type");
        if (type instanceof C4812h) {
            return "[" + h(((C4812h) type).f54925i);
        }
        if (type instanceof C4814j) {
            Hk.c cVar = ((C4814j) type).f54927i;
            return (cVar == null || (c2 = cVar.c()) == null) ? "V" : c2;
        }
        if (type instanceof C4813i) {
            return C.s(new StringBuilder("L"), ((C4813i) type).f54926i, ';');
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // Mk.m
    public AbstractC0744z c(Q proto, String flexibleId, F lowerBound, F upperBound) {
        Intrinsics.d(proto, "proto");
        Intrinsics.d(flexibleId, "flexibleId");
        Intrinsics.d(lowerBound, "lowerBound");
        Intrinsics.d(upperBound, "upperBound");
        if (Intrinsics.areEqual(flexibleId, "kotlin.jvm.PlatformType")) {
            return proto.j(xk.k.f57765g) ? new C4541f(lowerBound, upperBound) : Qk.C.a(lowerBound, upperBound);
        }
        return Sk.i.c(Sk.h.ERROR_FLEXIBLE_TYPE, flexibleId, lowerBound.toString(), upperBound.toString());
    }
}
