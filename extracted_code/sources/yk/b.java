package yk;

import A.B;
import Rd.A0;
import Rh.C;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.p;

/* loaded from: classes4.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final String f58548a = CollectionsKt.T(CollectionsKt.listOf('k', 'o', 't', 'l', 'i', 'n'), "", null, null, null, 62);

    /* renamed from: b, reason: collision with root package name */
    public static final LinkedHashMap f58549b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List listOf = CollectionsKt.listOf("Boolean", "Z", "Char", "C", "Byte", "B", "Short", "S", "Int", "I", "Float", "F", "Long", "J", "Double", "D");
        int x10 = A0.x(0, listOf.size() - 1, 2);
        if (x10 >= 0) {
            int i10 = 0;
            while (true) {
                StringBuilder sb2 = new StringBuilder();
                String str = f58548a;
                sb2.append(str);
                sb2.append('/');
                sb2.append((String) listOf.get(i10));
                int i11 = i10 + 1;
                linkedHashMap.put(sb2.toString(), listOf.get(i11));
                StringBuilder sb3 = new StringBuilder();
                sb3.append(str);
                sb3.append('/');
                linkedHashMap.put(B.q(sb3, (String) listOf.get(i10), "Array"), "[" + ((String) listOf.get(i11)));
                if (i10 == x10) {
                    break;
                } else {
                    i10 += 2;
                }
            }
        }
        linkedHashMap.put(f58548a + "/Unit", "V");
        a("Any", "java/lang/Object", linkedHashMap);
        a("Nothing", "java/lang/Void", linkedHashMap);
        a("Annotation", "java/lang/annotation/Annotation", linkedHashMap);
        for (String str2 : CollectionsKt.listOf("String", "CharSequence", "Throwable", "Cloneable", "Number", "Comparable", "Enum")) {
            a(str2, "java/lang/" + str2, linkedHashMap);
        }
        for (String str3 : CollectionsKt.listOf("Iterator", "Collection", "List", "Set", "Map", "ListIterator")) {
            a(C.p("collections/", str3), "java/util/" + str3, linkedHashMap);
            a("collections/Mutable" + str3, "java/util/" + str3, linkedHashMap);
        }
        a("collections/Iterable", "java/lang/Iterable", linkedHashMap);
        a("collections/MutableIterable", "java/lang/Iterable", linkedHashMap);
        a("collections/Map.Entry", "java/util/Map$Entry", linkedHashMap);
        a("collections/MutableMap.MutableEntry", "java/util/Map$Entry", linkedHashMap);
        for (int i12 = 0; i12 < 23; i12++) {
            String f6 = j0.f.f(i12, "Function");
            StringBuilder sb4 = new StringBuilder();
            String str4 = f58548a;
            sb4.append(str4);
            sb4.append("/jvm/functions/Function");
            sb4.append(i12);
            a(f6, sb4.toString(), linkedHashMap);
            a("reflect/KFunction" + i12, str4 + "/reflect/KFunction", linkedHashMap);
        }
        for (String str5 : CollectionsKt.listOf("Char", "Byte", "Short", "Int", "Float", "Long", "Double", "String", "Enum")) {
            a(j0.f.h(str5, ".Companion"), B.r(new StringBuilder(), f58548a, "/jvm/internal/", str5, "CompanionObject"), linkedHashMap);
        }
        f58549b = linkedHashMap;
    }

    public static final void a(String str, String str2, LinkedHashMap linkedHashMap) {
        linkedHashMap.put(f58548a + '/' + str, "L" + str2 + ';');
    }

    public static final String b(String classId) {
        Intrinsics.d(classId, "classId");
        String str = (String) f58549b.get(classId);
        if (str != null) {
            return str;
        }
        return "L" + p.j1(classId, '.', '$') + ';';
    }
}
