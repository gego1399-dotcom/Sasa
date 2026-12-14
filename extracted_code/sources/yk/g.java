package yk;

import Ak.AbstractC0108e;
import al.t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.u;
import kotlin.collections.v;
import kotlin.collections.w;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.p;
import wk.InterfaceC5126e;
import xk.i;
import xk.j;

/* loaded from: classes4.dex */
public final class g implements InterfaceC5126e {

    /* renamed from: d, reason: collision with root package name */
    public static final List f58558d;

    /* renamed from: a, reason: collision with root package name */
    public final String[] f58559a;

    /* renamed from: b, reason: collision with root package name */
    public final Set f58560b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f58561c;

    static {
        int collectionSizeOrDefault;
        String T7 = CollectionsKt.T(CollectionsKt.listOf('k', 'o', 't', 'l', 'i', 'n'), "", null, null, null, 62);
        List listOf = CollectionsKt.listOf(j0.f.h(T7, "/Any"), j0.f.h(T7, "/Nothing"), j0.f.h(T7, "/Unit"), j0.f.h(T7, "/Throwable"), j0.f.h(T7, "/Number"), j0.f.h(T7, "/Byte"), j0.f.h(T7, "/Double"), j0.f.h(T7, "/Float"), j0.f.h(T7, "/Int"), j0.f.h(T7, "/Long"), j0.f.h(T7, "/Short"), j0.f.h(T7, "/Boolean"), j0.f.h(T7, "/Char"), j0.f.h(T7, "/CharSequence"), j0.f.h(T7, "/String"), j0.f.h(T7, "/Comparable"), j0.f.h(T7, "/Enum"), j0.f.h(T7, "/Array"), j0.f.h(T7, "/ByteArray"), j0.f.h(T7, "/DoubleArray"), j0.f.h(T7, "/FloatArray"), j0.f.h(T7, "/IntArray"), j0.f.h(T7, "/LongArray"), j0.f.h(T7, "/ShortArray"), j0.f.h(T7, "/BooleanArray"), j0.f.h(T7, "/CharArray"), j0.f.h(T7, "/Cloneable"), j0.f.h(T7, "/Annotation"), j0.f.h(T7, "/collections/Iterable"), j0.f.h(T7, "/collections/MutableIterable"), j0.f.h(T7, "/collections/Collection"), j0.f.h(T7, "/collections/MutableCollection"), j0.f.h(T7, "/collections/List"), j0.f.h(T7, "/collections/MutableList"), j0.f.h(T7, "/collections/Set"), j0.f.h(T7, "/collections/MutableSet"), j0.f.h(T7, "/collections/Map"), j0.f.h(T7, "/collections/MutableMap"), j0.f.h(T7, "/collections/Map.Entry"), j0.f.h(T7, "/collections/MutableMap.MutableEntry"), j0.f.h(T7, "/collections/Iterator"), j0.f.h(T7, "/collections/MutableIterator"), j0.f.h(T7, "/collections/ListIterator"), j0.f.h(T7, "/collections/MutableListIterator"));
        f58558d = listOf;
        t N02 = CollectionsKt.N0(listOf);
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(N02, 10);
        int l10 = z.l(collectionSizeOrDefault);
        if (l10 < 16) {
            l10 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(l10);
        Iterator it = N02.iterator();
        while (true) {
            w wVar = (w) it;
            if (!wVar.f50857a.hasNext()) {
                return;
            }
            v vVar = (v) wVar.next();
            linkedHashMap.put((String) vVar.f50856b, Integer.valueOf(vVar.f50855a));
        }
    }

    public g(j jVar, String[] strings) {
        Intrinsics.d(strings, "strings");
        List list = jVar.f57755c;
        Set K02 = list.isEmpty() ? u.f50854a : CollectionsKt.K0(list);
        List<i> list2 = jVar.f57754b;
        Intrinsics.c(list2, "types.recordList");
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(list2.size());
        for (i iVar : list2) {
            int i10 = iVar.f57741c;
            for (int i11 = 0; i11 < i10; i11++) {
                arrayList.add(iVar);
            }
        }
        arrayList.trimToSize();
        this.f58559a = strings;
        this.f58560b = K02;
        this.f58561c = arrayList;
    }

    @Override // wk.InterfaceC5126e
    public final boolean g(int i10) {
        return this.f58560b.contains(Integer.valueOf(i10));
    }

    @Override // wk.InterfaceC5126e
    public final String getString(int i10) {
        String string;
        i iVar = (i) this.f58561c.get(i10);
        int i11 = iVar.f57740b;
        if ((i11 & 4) == 4) {
            Object obj = iVar.f57743e;
            if (obj instanceof String) {
                string = (String) obj;
            } else {
                AbstractC0108e abstractC0108e = (AbstractC0108e) obj;
                String E10 = abstractC0108e.E();
                if (abstractC0108e.x()) {
                    iVar.f57743e = E10;
                }
                string = E10;
            }
        } else {
            if ((i11 & 2) == 2) {
                List list = f58558d;
                int size = list.size();
                int i12 = iVar.f57742d;
                if (i12 >= 0 && i12 < size) {
                    string = (String) list.get(i12);
                }
            }
            string = this.f58559a[i10];
        }
        if (iVar.f57745g.size() >= 2) {
            List substringIndexList = iVar.f57745g;
            Intrinsics.c(substringIndexList, "substringIndexList");
            Integer begin = (Integer) substringIndexList.get(0);
            Integer end = (Integer) substringIndexList.get(1);
            Intrinsics.c(begin, "begin");
            if (begin.intValue() >= 0) {
                int intValue = begin.intValue();
                Intrinsics.c(end, "end");
                if (intValue <= end.intValue() && end.intValue() <= string.length()) {
                    string = string.substring(begin.intValue(), end.intValue());
                    Intrinsics.c(string, "this as java.lang.String…ing(startIndex, endIndex)");
                }
            }
        }
        if (iVar.f57747i.size() >= 2) {
            List replaceCharList = iVar.f57747i;
            Intrinsics.c(replaceCharList, "replaceCharList");
            Integer num = (Integer) replaceCharList.get(0);
            Integer num2 = (Integer) replaceCharList.get(1);
            Intrinsics.c(string, "string");
            string = p.j1(string, (char) num.intValue(), (char) num2.intValue());
        }
        xk.h hVar = iVar.f57744f;
        if (hVar == null) {
            hVar = xk.h.NONE;
        }
        int ordinal = hVar.ordinal();
        if (ordinal == 1) {
            Intrinsics.c(string, "string");
            string = p.j1(string, '$', '.');
        } else if (ordinal == 2) {
            if (string.length() >= 2) {
                string = string.substring(1, string.length() - 1);
                Intrinsics.c(string, "this as java.lang.String…ing(startIndex, endIndex)");
            }
            string = p.j1(string, '$', '.');
        }
        Intrinsics.c(string, "string");
        return string;
    }

    @Override // wk.InterfaceC5126e
    public final String j(int i10) {
        return getString(i10);
    }
}
