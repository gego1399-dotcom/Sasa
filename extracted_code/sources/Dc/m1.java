package dc;

import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public final class m1 extends j1 {

    /* renamed from: c, reason: collision with root package name */
    public static final Map f42178c;

    /* renamed from: b, reason: collision with root package name */
    public final Double f42179b;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("hasOwnProperty", D0.f41904b);
        hashMap.put("toString", new E0(3));
        f42178c = Collections.unmodifiableMap(hashMap);
    }

    public m1(Double d7) {
        Preconditions.checkNotNull(d7);
        this.f42179b = d7;
    }

    @Override // dc.j1
    public final /* synthetic */ Object a() {
        return this.f42179b;
    }

    @Override // dc.j1
    public final boolean d(String str) {
        return f42178c.containsKey(str);
    }

    @Override // dc.j1
    public final InterfaceC2945y0 e(String str) {
        Map map = f42178c;
        if (map.containsKey(str)) {
            return (InterfaceC2945y0) map.get(str);
        }
        throw new IllegalStateException(AbstractC1704b.g("Native Method ", Rh.C.f(53, str), str, " is not defined for type DoubleWrapper."));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m1)) {
            return false;
        }
        return this.f42179b.equals(((m1) obj).f42179b);
    }

    @Override // dc.j1
    /* renamed from: toString */
    public final String a() {
        return this.f42179b.toString();
    }
}
