package dc;

import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public final class q1 extends j1 {

    /* renamed from: c, reason: collision with root package name */
    public static final Map f42216c;

    /* renamed from: b, reason: collision with root package name */
    public boolean f42217b = false;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("hasOwnProperty", D0.f41904b);
        f42216c = Collections.unmodifiableMap(hashMap);
    }

    public q1(HashMap hashMap) {
        this.f42138a = (Map) Preconditions.checkNotNull(hashMap);
    }

    @Override // dc.j1
    public final /* synthetic */ Object a() {
        return this.f42138a;
    }

    @Override // dc.j1
    public final j1 c(String str) {
        j1 c2 = super.c(str);
        return c2 == null ? o1.f42197h : c2;
    }

    @Override // dc.j1
    public final boolean d(String str) {
        return f42216c.containsKey(str);
    }

    @Override // dc.j1
    public final InterfaceC2945y0 e(String str) {
        Map map = f42216c;
        if (map.containsKey(str)) {
            return (InterfaceC2945y0) map.get(str);
        }
        throw new IllegalStateException(AbstractC1704b.g("Native Method ", Rh.C.f(51, str), str, " is not defined for type ListWrapper."));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof q1) {
            return this.f42138a.entrySet().equals(((q1) obj).f42138a.entrySet());
        }
        return false;
    }

    @Override // dc.j1
    public final Iterator f() {
        return g();
    }

    @Override // dc.j1
    /* renamed from: toString */
    public final String a() {
        return this.f42138a.toString();
    }
}
