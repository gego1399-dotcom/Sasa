package dc;

import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public final class n1 extends j1 {

    /* renamed from: c, reason: collision with root package name */
    public static final Map f42187c;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC2945y0 f42188b;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("hasOwnProperty", D0.f41904b);
        f42187c = Collections.unmodifiableMap(hashMap);
    }

    public n1(InterfaceC2945y0 interfaceC2945y0) {
        this.f42188b = interfaceC2945y0;
    }

    @Override // dc.j1
    public final /* synthetic */ Object a() {
        return this.f42188b;
    }

    @Override // dc.j1
    public final boolean d(String str) {
        return f42187c.containsKey(str);
    }

    @Override // dc.j1
    public final InterfaceC2945y0 e(String str) {
        Map map = f42187c;
        if (map.containsKey(str)) {
            return (InterfaceC2945y0) map.get(str);
        }
        throw new IllegalStateException(AbstractC1704b.g("Native Method ", Rh.C.f(60, str), str, " is not defined for type InstructionReference."));
    }

    @Override // dc.j1
    public final Iterator f() {
        return g();
    }

    @Override // dc.j1
    /* renamed from: toString */
    public final String a() {
        return this.f42188b.toString();
    }
}
