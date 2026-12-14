package X3;

import Re.j;
import V3.AbstractC0975e;
import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.o;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class a extends AbstractC0975e {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f18237q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(boolean z5, int i10) {
        super(z5);
        this.f18237q = i10;
    }

    public static double[] i(String str) {
        return new double[]{Double.valueOf(Double.parseDouble(str)).doubleValue()};
    }

    @Override // V3.W
    public final Object a(Bundle bundle, String str) {
        switch (this.f18237q) {
            case 0:
                return (double[]) j.n(bundle, "bundle", str, "key", str);
            default:
                String[] strArr = (String[]) j.n(bundle, "bundle", str, "key", str);
                if (strArr != null) {
                    return ArraysKt.k0(strArr);
                }
                return null;
        }
    }

    @Override // V3.W
    public final String b() {
        switch (this.f18237q) {
            case 0:
                return "double[]";
            default:
                return "List<String?>";
        }
    }

    @Override // V3.W
    public final Object c(Object obj, String str) {
        switch (this.f18237q) {
            case 0:
                double[] dArr = (double[]) obj;
                if (dArr != null) {
                    double[] i10 = i(str);
                    int length = dArr.length;
                    double[] copyOf = Arrays.copyOf(dArr, length + 1);
                    System.arraycopy(i10, 0, copyOf, length, 1);
                    Intrinsics.checkNotNull(copyOf);
                    if (copyOf != null) {
                        return copyOf;
                    }
                }
                return i(str);
            default:
                List list = (List) obj;
                if (list == null) {
                    if (Intrinsics.areEqual(str, "null")) {
                        str = null;
                    }
                    return o.h(str);
                }
                List list2 = list;
                if (Intrinsics.areEqual(str, "null")) {
                    str = null;
                }
                return CollectionsKt.h0(list2, o.h(str));
        }
    }

    @Override // V3.W
    public final Object d(String str) {
        switch (this.f18237q) {
            case 0:
                return i(str);
            default:
                if (Intrinsics.areEqual(str, "null")) {
                    str = null;
                }
                return o.h(str);
        }
    }

    @Override // V3.W
    public final void e(String key, Bundle bundle, Object obj) {
        switch (this.f18237q) {
            case 0:
                Intrinsics.d(key, "key");
                bundle.putDoubleArray(key, (double[]) obj);
                break;
            default:
                List list = (List) obj;
                Intrinsics.d(key, "key");
                bundle.putStringArray(key, list != null ? (String[]) list.toArray(new String[0]) : null);
                break;
        }
    }

    @Override // V3.AbstractC0975e
    public final Object g() {
        switch (this.f18237q) {
            case 0:
                return new double[0];
            default:
                return CollectionsKt.emptyList();
        }
    }

    @Override // V3.AbstractC0975e
    public final List h(Object obj) {
        List g02;
        int collectionSizeOrDefault;
        int collectionSizeOrDefault2;
        switch (this.f18237q) {
            case 0:
                double[] dArr = (double[]) obj;
                if (dArr != null && (g02 = ArraysKt.g0(dArr)) != null) {
                    List list = g02;
                    collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
                    ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(String.valueOf(((Number) it.next()).doubleValue()));
                    }
                    break;
                } else {
                    break;
                }
                break;
            default:
                List list2 = (List) obj;
                if (list2 == null) {
                    break;
                } else {
                    List list3 = list2;
                    collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10);
                    ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault2);
                    Iterator it2 = list3.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(Uri.encode((String) it2.next()));
                    }
                    break;
                }
        }
        return CollectionsKt.emptyList();
    }
}
