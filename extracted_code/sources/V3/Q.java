package V3;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class Q extends AbstractC0975e {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f16620q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Q(boolean z5, int i10) {
        super(z5);
        this.f16620q = i10;
    }

    public static float[] i(String str) {
        return new float[]{Float.valueOf(Float.parseFloat(str)).floatValue()};
    }

    public static int[] j(String str) {
        return new int[]{((Number) W.f16625b.d(str)).intValue()};
    }

    public static long[] k(String str) {
        return new long[]{((Number) W.f16628e.d(str)).longValue()};
    }

    public static boolean[] l(String str) {
        return new boolean[]{((Boolean) W.f16634k.d(str)).booleanValue()};
    }

    @Override // V3.W
    public final Object a(Bundle bundle, String str) {
        switch (this.f16620q) {
            case 0:
                return (boolean[]) Re.j.n(bundle, "bundle", str, "key", str);
            case 1:
                boolean[] zArr = (boolean[]) Re.j.n(bundle, "bundle", str, "key", str);
                if (zArr != null) {
                    return ArraysKt.m0(zArr);
                }
                return null;
            case 2:
                return (float[]) Re.j.n(bundle, "bundle", str, "key", str);
            case 3:
                float[] fArr = (float[]) Re.j.n(bundle, "bundle", str, "key", str);
                if (fArr != null) {
                    return ArraysKt.h0(fArr);
                }
                return null;
            case 4:
                return (int[]) Re.j.n(bundle, "bundle", str, "key", str);
            case 5:
                int[] iArr = (int[]) Re.j.n(bundle, "bundle", str, "key", str);
                if (iArr != null) {
                    return ArraysKt.i0(iArr);
                }
                return null;
            case 6:
                return (long[]) Re.j.n(bundle, "bundle", str, "key", str);
            case 7:
                long[] jArr = (long[]) Re.j.n(bundle, "bundle", str, "key", str);
                if (jArr != null) {
                    return ArraysKt.j0(jArr);
                }
                return null;
            case 8:
                return (String[]) Re.j.n(bundle, "bundle", str, "key", str);
            default:
                String[] strArr = (String[]) Re.j.n(bundle, "bundle", str, "key", str);
                if (strArr != null) {
                    return ArraysKt.k0(strArr);
                }
                return null;
        }
    }

    @Override // V3.W
    public final String b() {
        switch (this.f16620q) {
            case 0:
                return "boolean[]";
            case 1:
                return "List<Boolean>";
            case 2:
                return "float[]";
            case 3:
                return "List<Float>";
            case 4:
                return "integer[]";
            case 5:
                return "List<Int>";
            case 6:
                return "long[]";
            case 7:
                return "List<Long>";
            case 8:
                return "string[]";
            default:
                return "List<String>";
        }
    }

    @Override // V3.W
    public final Object c(Object obj, String str) {
        switch (this.f16620q) {
            case 0:
                boolean[] zArr = (boolean[]) obj;
                if (zArr != null) {
                    boolean[] l10 = l(str);
                    int length = zArr.length;
                    boolean[] copyOf = Arrays.copyOf(zArr, length + 1);
                    System.arraycopy(l10, 0, copyOf, length, 1);
                    Intrinsics.checkNotNull(copyOf);
                    if (copyOf != null) {
                        return copyOf;
                    }
                }
                return l(str);
            case 1:
                List list = (List) obj;
                S s6 = W.f16634k;
                return list != null ? CollectionsKt.h0(list, kotlin.collections.o.h(s6.d(str))) : kotlin.collections.o.h(s6.d(str));
            case 2:
                float[] fArr = (float[]) obj;
                if (fArr != null) {
                    float[] i10 = i(str);
                    int length2 = fArr.length;
                    float[] copyOf2 = Arrays.copyOf(fArr, length2 + 1);
                    System.arraycopy(i10, 0, copyOf2, length2, 1);
                    Intrinsics.checkNotNull(copyOf2);
                    if (copyOf2 != null) {
                        return copyOf2;
                    }
                }
                return i(str);
            case 3:
                List list2 = (List) obj;
                return list2 != null ? CollectionsKt.h0(list2, kotlin.collections.o.h(Float.valueOf(Float.parseFloat(str)))) : kotlin.collections.o.h(Float.valueOf(Float.parseFloat(str)));
            case 4:
                int[] iArr = (int[]) obj;
                if (iArr != null) {
                    int[] j10 = j(str);
                    int length3 = iArr.length;
                    int[] copyOf3 = Arrays.copyOf(iArr, length3 + 1);
                    System.arraycopy(j10, 0, copyOf3, length3, 1);
                    Intrinsics.checkNotNull(copyOf3);
                    if (copyOf3 != null) {
                        return copyOf3;
                    }
                }
                return j(str);
            case 5:
                List list3 = (List) obj;
                S s10 = W.f16625b;
                return list3 != null ? CollectionsKt.h0(list3, kotlin.collections.o.h(s10.d(str))) : kotlin.collections.o.h(s10.d(str));
            case 6:
                long[] jArr = (long[]) obj;
                if (jArr != null) {
                    long[] k10 = k(str);
                    int length4 = jArr.length;
                    long[] copyOf4 = Arrays.copyOf(jArr, length4 + 1);
                    System.arraycopy(k10, 0, copyOf4, length4, 1);
                    Intrinsics.checkNotNull(copyOf4);
                    if (copyOf4 != null) {
                        return copyOf4;
                    }
                }
                return k(str);
            case 7:
                List list4 = (List) obj;
                S s11 = W.f16628e;
                return list4 != null ? CollectionsKt.h0(list4, kotlin.collections.o.h(s11.d(str))) : kotlin.collections.o.h(s11.d(str));
            case 8:
                String[] strArr = (String[]) obj;
                if (strArr != null) {
                    int length5 = strArr.length;
                    Object[] copyOf5 = Arrays.copyOf(strArr, length5 + 1);
                    System.arraycopy(new String[]{str}, 0, copyOf5, length5, 1);
                    Intrinsics.checkNotNull(copyOf5);
                    String[] strArr2 = (String[]) copyOf5;
                    if (strArr2 != null) {
                        return strArr2;
                    }
                }
                return new String[]{str};
            default:
                List list5 = (List) obj;
                return list5 != null ? CollectionsKt.h0(list5, kotlin.collections.o.h(str)) : kotlin.collections.o.h(str);
        }
    }

    @Override // V3.W
    public final Object d(String str) {
        switch (this.f16620q) {
            case 0:
                return l(str);
            case 1:
                return kotlin.collections.o.h(W.f16634k.d(str));
            case 2:
                return i(str);
            case 3:
                return kotlin.collections.o.h(Float.valueOf(Float.parseFloat(str)));
            case 4:
                return j(str);
            case 5:
                return kotlin.collections.o.h(W.f16625b.d(str));
            case 6:
                return k(str);
            case 7:
                return kotlin.collections.o.h(W.f16628e.d(str));
            case 8:
                return new String[]{str};
            default:
                return kotlin.collections.o.h(str);
        }
    }

    @Override // V3.W
    public final void e(String key, Bundle bundle, Object obj) {
        switch (this.f16620q) {
            case 0:
                Intrinsics.d(key, "key");
                bundle.putBooleanArray(key, (boolean[]) obj);
                break;
            case 1:
                List list = (List) obj;
                Intrinsics.d(key, "key");
                bundle.putBooleanArray(key, list != null ? CollectionsKt.C0(list) : null);
                break;
            case 2:
                Intrinsics.d(key, "key");
                bundle.putFloatArray(key, (float[]) obj);
                break;
            case 3:
                List list2 = (List) obj;
                Intrinsics.d(key, "key");
                bundle.putFloatArray(key, list2 != null ? CollectionsKt.D0(list2) : null);
                break;
            case 4:
                Intrinsics.d(key, "key");
                bundle.putIntArray(key, (int[]) obj);
                break;
            case 5:
                List list3 = (List) obj;
                Intrinsics.d(key, "key");
                bundle.putIntArray(key, list3 != null ? CollectionsKt.F0(list3) : null);
                break;
            case 6:
                Intrinsics.d(key, "key");
                bundle.putLongArray(key, (long[]) obj);
                break;
            case 7:
                List list4 = (List) obj;
                Intrinsics.d(key, "key");
                bundle.putLongArray(key, list4 != null ? CollectionsKt.H0(list4) : null);
                break;
            case 8:
                Intrinsics.d(key, "key");
                bundle.putStringArray(key, (String[]) obj);
                break;
            default:
                List list5 = (List) obj;
                Intrinsics.d(key, "key");
                bundle.putStringArray(key, list5 != null ? (String[]) list5.toArray(new String[0]) : null);
                break;
        }
    }

    @Override // V3.AbstractC0975e
    public final Object g() {
        switch (this.f16620q) {
            case 0:
                return new boolean[0];
            case 1:
                return CollectionsKt.emptyList();
            case 2:
                return new float[0];
            case 3:
                return CollectionsKt.emptyList();
            case 4:
                return new int[0];
            case 5:
                return CollectionsKt.emptyList();
            case 6:
                return new long[0];
            case 7:
                return CollectionsKt.emptyList();
            case 8:
                return new String[0];
            default:
                return CollectionsKt.emptyList();
        }
    }

    @Override // V3.AbstractC0975e
    public final List h(Object obj) {
        List m02;
        int collectionSizeOrDefault;
        int collectionSizeOrDefault2;
        List h02;
        int collectionSizeOrDefault3;
        int collectionSizeOrDefault4;
        List i02;
        int collectionSizeOrDefault5;
        int collectionSizeOrDefault6;
        List j02;
        int collectionSizeOrDefault7;
        int collectionSizeOrDefault8;
        int collectionSizeOrDefault9;
        switch (this.f16620q) {
            case 0:
                boolean[] zArr = (boolean[]) obj;
                if (zArr != null && (m02 = ArraysKt.m0(zArr)) != null) {
                    List list = m02;
                    collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
                    ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(String.valueOf(((Boolean) it.next()).booleanValue()));
                    }
                    break;
                } else {
                    break;
                }
                break;
            case 1:
                List list2 = (List) obj;
                if (list2 != null) {
                    List list3 = list2;
                    collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10);
                    ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault2);
                    Iterator it2 = list3.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(String.valueOf(((Boolean) it2.next()).booleanValue()));
                    }
                    break;
                } else {
                    break;
                }
            case 2:
                float[] fArr = (float[]) obj;
                if (fArr != null && (h02 = ArraysKt.h0(fArr)) != null) {
                    List list4 = h02;
                    collectionSizeOrDefault3 = CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10);
                    ArrayList arrayList3 = new ArrayList(collectionSizeOrDefault3);
                    Iterator it3 = list4.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(String.valueOf(((Number) it3.next()).floatValue()));
                    }
                    break;
                } else {
                    break;
                }
            case 3:
                List list5 = (List) obj;
                if (list5 != null) {
                    List list6 = list5;
                    collectionSizeOrDefault4 = CollectionsKt__IterablesKt.collectionSizeOrDefault(list6, 10);
                    ArrayList arrayList4 = new ArrayList(collectionSizeOrDefault4);
                    Iterator it4 = list6.iterator();
                    while (it4.hasNext()) {
                        arrayList4.add(String.valueOf(((Number) it4.next()).floatValue()));
                    }
                    break;
                } else {
                    break;
                }
            case 4:
                int[] iArr = (int[]) obj;
                if (iArr != null && (i02 = ArraysKt.i0(iArr)) != null) {
                    List list7 = i02;
                    collectionSizeOrDefault5 = CollectionsKt__IterablesKt.collectionSizeOrDefault(list7, 10);
                    ArrayList arrayList5 = new ArrayList(collectionSizeOrDefault5);
                    Iterator it5 = list7.iterator();
                    while (it5.hasNext()) {
                        arrayList5.add(String.valueOf(((Number) it5.next()).intValue()));
                    }
                    break;
                } else {
                    break;
                }
                break;
            case 5:
                List list8 = (List) obj;
                if (list8 != null) {
                    List list9 = list8;
                    collectionSizeOrDefault6 = CollectionsKt__IterablesKt.collectionSizeOrDefault(list9, 10);
                    ArrayList arrayList6 = new ArrayList(collectionSizeOrDefault6);
                    Iterator it6 = list9.iterator();
                    while (it6.hasNext()) {
                        arrayList6.add(String.valueOf(((Number) it6.next()).intValue()));
                    }
                    break;
                } else {
                    break;
                }
            case 6:
                long[] jArr = (long[]) obj;
                if (jArr != null && (j02 = ArraysKt.j0(jArr)) != null) {
                    List list10 = j02;
                    collectionSizeOrDefault7 = CollectionsKt__IterablesKt.collectionSizeOrDefault(list10, 10);
                    ArrayList arrayList7 = new ArrayList(collectionSizeOrDefault7);
                    Iterator it7 = list10.iterator();
                    while (it7.hasNext()) {
                        arrayList7.add(String.valueOf(((Number) it7.next()).longValue()));
                    }
                    break;
                } else {
                    break;
                }
                break;
            case 7:
                List list11 = (List) obj;
                if (list11 != null) {
                    List list12 = list11;
                    collectionSizeOrDefault8 = CollectionsKt__IterablesKt.collectionSizeOrDefault(list12, 10);
                    ArrayList arrayList8 = new ArrayList(collectionSizeOrDefault8);
                    Iterator it8 = list12.iterator();
                    while (it8.hasNext()) {
                        arrayList8.add(String.valueOf(((Number) it8.next()).longValue()));
                    }
                    break;
                } else {
                    break;
                }
            case 8:
                String[] strArr = (String[]) obj;
                if (strArr != null) {
                    ArrayList arrayList9 = new ArrayList(strArr.length);
                    for (String str : strArr) {
                        arrayList9.add(Uri.encode(str));
                    }
                    break;
                } else {
                    break;
                }
            default:
                List list13 = (List) obj;
                if (list13 != null) {
                    List list14 = list13;
                    collectionSizeOrDefault9 = CollectionsKt__IterablesKt.collectionSizeOrDefault(list14, 10);
                    ArrayList arrayList10 = new ArrayList(collectionSizeOrDefault9);
                    Iterator it9 = list14.iterator();
                    while (it9.hasNext()) {
                        arrayList10.add(Uri.encode((String) it9.next()));
                    }
                    break;
                } else {
                    break;
                }
        }
        return CollectionsKt.emptyList();
    }
}
