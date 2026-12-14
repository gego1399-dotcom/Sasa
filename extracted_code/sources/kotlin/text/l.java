package kotlin.text;

import androidx.room.I;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import d1.y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class l extends za.f {
    public static String X0(String str) {
        Intrinsics.d(str, "<this>");
        return al.m.l2(al.m.n2(new al.n(str), new g(1, "    ")), "\n");
    }

    public static String Y0(String str) {
        int collectionSizeOrDefault;
        int i10;
        Intrinsics.d(str, "<this>");
        List<String> lines = StringsKt__StringsKt.lines(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : lines) {
            if (!StringsKt.G1((String) obj)) {
                arrayList.add(obj);
            }
        }
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10);
        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
        Iterator it = arrayList.iterator();
        while (true) {
            i10 = 0;
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            int length = str2.length();
            while (true) {
                if (i10 >= length) {
                    i10 = -1;
                    break;
                }
                if (!I.o1(str2.charAt(i10))) {
                    break;
                }
                i10++;
            }
            if (i10 == -1) {
                i10 = str2.length();
            }
            arrayList2.add(Integer.valueOf(i10));
        }
        Integer num = (Integer) CollectionsKt.c0(arrayList2);
        int intValue = num != null ? num.intValue() : 0;
        int length2 = str.length();
        lines.size();
        y yVar = new y(24);
        int O6 = CollectionsKt.O(lines);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : lines) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str3 = (String) obj2;
            if ((i10 == 0 || i10 == O6) && StringsKt.G1(str3)) {
                str3 = null;
            } else {
                String str4 = (String) yVar.invoke(StringsKt.y1(intValue, str3));
                if (str4 != null) {
                    str3 = str4;
                }
            }
            if (str3 != null) {
                arrayList3.add(str3);
            }
            i10 = i11;
        }
        StringBuilder sb2 = new StringBuilder(length2);
        CollectionsKt.S(arrayList3, sb2, "\n", null, null, null, 124);
        return sb2.toString();
    }

    public static String Z0(String str) {
        String str2;
        Intrinsics.d(str, "<this>");
        if (StringsKt.G1(HiAnalyticsConstant.REPORT_VAL_SEPARATOR)) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.");
        }
        List<String> lines = StringsKt__StringsKt.lines(str);
        int length = str.length();
        lines.size();
        y yVar = new y(24);
        int O6 = CollectionsKt.O(lines);
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        for (Object obj : lines) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str3 = (String) obj;
            String str4 = null;
            if ((i10 == 0 || i10 == O6) && StringsKt.G1(str3)) {
                str3 = null;
            } else {
                int length2 = str3.length();
                int i12 = 0;
                while (true) {
                    if (i12 >= length2) {
                        i12 = -1;
                        break;
                    }
                    if (!I.o1(str3.charAt(i12))) {
                        break;
                    }
                    i12++;
                }
                if (i12 != -1 && p.l1(str3, i12, HiAnalyticsConstant.REPORT_VAL_SEPARATOR, false)) {
                    str4 = str3.substring(HiAnalyticsConstant.REPORT_VAL_SEPARATOR.length() + i12);
                    Intrinsics.c(str4, "substring(...)");
                }
                if (str4 != null && (str2 = (String) yVar.invoke(str4)) != null) {
                    str3 = str2;
                }
            }
            if (str3 != null) {
                arrayList.add(str3);
            }
            i10 = i11;
        }
        StringBuilder sb2 = new StringBuilder(length);
        CollectionsKt.S(arrayList, sb2, "\n", null, null, null, 124);
        return sb2.toString();
    }
}
