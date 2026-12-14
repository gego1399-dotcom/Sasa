package dc;

import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public final class l1 extends j1 {

    /* renamed from: c, reason: collision with root package name */
    public static final Map f42159c;

    /* renamed from: b, reason: collision with root package name */
    public final Boolean f42160b;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("hasOwnProperty", D0.f41904b);
        hashMap.put("toString", new E0(3));
        f42159c = Collections.unmodifiableMap(hashMap);
    }

    public l1(Boolean bool) {
        Preconditions.checkNotNull(bool);
        this.f42160b = bool;
    }

    @Override // dc.j1
    public final /* synthetic */ Object a() {
        return this.f42160b;
    }

    @Override // dc.j1
    public final boolean d(String str) {
        return f42159c.containsKey(str);
    }

    @Override // dc.j1
    public final InterfaceC2945y0 e(String str) {
        Map map = f42159c;
        if (map.containsKey(str)) {
            return (InterfaceC2945y0) map.get(str);
        }
        throw new IllegalStateException(AbstractC1704b.g("Native Method ", Rh.C.f(54, str), str, " is not defined for type BooleanWrapper."));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l1) && ((l1) obj).f42160b == this.f42160b;
    }

    @Override // dc.j1
    /* renamed from: toString */
    public final String a() {
        return this.f42160b.toString();
    }
}
