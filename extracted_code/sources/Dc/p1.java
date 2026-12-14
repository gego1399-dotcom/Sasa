package dc;

import com.adjust.sdk.Constants;
import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import com.google.android.gms.common.internal.Preconditions;
import com.huawei.hms.flutter.map.constants.Param;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public final class p1 extends j1 {

    /* renamed from: c, reason: collision with root package name */
    public static final Map f42208c;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f42209b;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("concat", new D0(1));
        hashMap.put("every", new D0(2));
        hashMap.put("filter", new D0(3));
        hashMap.put("forEach", new D0(4));
        hashMap.put("indexOf", new D0(5));
        hashMap.put("hasOwnProperty", D0.f41904b);
        hashMap.put("join", new D0(6));
        hashMap.put("lastIndexOf", new D0(7));
        hashMap.put(Param.MAP, new D0(8));
        hashMap.put("pop", new D0(9));
        hashMap.put(Constants.PUSH, new D0(10));
        hashMap.put("reduce", new D0(11));
        hashMap.put("reduceRight", new D0(12));
        hashMap.put("reverse", new D0(13));
        hashMap.put("shift", new D0(14));
        hashMap.put("slice", new D0(15));
        hashMap.put("some", new D0(16));
        hashMap.put("sort", new D0(17));
        hashMap.put("splice", new D0(18));
        hashMap.put("toString", new E0(3));
        hashMap.put("unshift", new D0(19));
        f42208c = Collections.unmodifiableMap(hashMap);
    }

    public p1(List list) {
        Preconditions.checkNotNull(list);
        this.f42209b = new ArrayList(list);
    }

    @Override // dc.j1
    public final /* synthetic */ Object a() {
        return this.f42209b;
    }

    @Override // dc.j1
    public final boolean d(String str) {
        return f42208c.containsKey(str);
    }

    @Override // dc.j1
    public final InterfaceC2945y0 e(String str) {
        Map map = f42208c;
        if (map.containsKey(str)) {
            return (InterfaceC2945y0) map.get(str);
        }
        throw new IllegalStateException(AbstractC1704b.g("Native Method ", Rh.C.f(51, str), str, " is not defined for type ListWrapper."));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof p1) {
            ArrayList arrayList = ((p1) obj).f42209b;
            ArrayList arrayList2 = this.f42209b;
            if (arrayList2.size() == arrayList.size()) {
                boolean z5 = true;
                for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                    z5 = arrayList2.get(i10) == null ? arrayList.get(i10) == null : ((j1) arrayList2.get(i10)).equals(arrayList.get(i10));
                    if (!z5) {
                        break;
                    }
                }
                return z5;
            }
        }
        return false;
    }

    @Override // dc.j1
    public final Iterator f() {
        return new Ak.A(new ae.j(3, this), g());
    }

    public final void h(int i10) {
        Preconditions.checkArgument(i10 >= 0, "Invalid array length");
        ArrayList arrayList = this.f42209b;
        if (arrayList.size() == i10) {
            return;
        }
        if (arrayList.size() >= i10) {
            arrayList.subList(i10, arrayList.size()).clear();
            return;
        }
        arrayList.ensureCapacity(i10);
        for (int size = arrayList.size(); size < i10; size++) {
            arrayList.add(null);
        }
    }

    public final j1 i(int i10) {
        j1 j1Var;
        o1 o1Var = o1.f42197h;
        if (i10 >= 0) {
            ArrayList arrayList = this.f42209b;
            return (i10 < arrayList.size() && (j1Var = (j1) arrayList.get(i10)) != null) ? j1Var : o1Var;
        }
        return o1Var;
    }

    public final boolean j(int i10) {
        if (i10 < 0) {
            return false;
        }
        ArrayList arrayList = this.f42209b;
        return i10 < arrayList.size() && arrayList.get(i10) != null;
    }

    @Override // dc.j1
    /* renamed from: toString */
    public final String a() {
        return this.f42209b.toString();
    }
}
