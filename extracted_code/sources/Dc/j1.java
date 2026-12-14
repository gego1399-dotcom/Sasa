package dc;

import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public abstract class j1 {

    /* renamed from: a, reason: collision with root package name */
    public Map f42138a;

    public abstract Object a();

    public final void b(String str, j1 j1Var) {
        if (this.f42138a == null) {
            this.f42138a = new HashMap();
        }
        this.f42138a.put(str, j1Var);
    }

    public j1 c(String str) {
        Map map = this.f42138a;
        return map != null ? (j1) map.get(str) : o1.f42197h;
    }

    public boolean d(String str) {
        return false;
    }

    public InterfaceC2945y0 e(String str) {
        throw new IllegalStateException(AbstractC1704b.g("Attempting to access Native Method ", Rh.C.f(56, str), str, " on unsupported type."));
    }

    public Iterator f() {
        return new k1();
    }

    public final Iterator g() {
        Map map = this.f42138a;
        if (map == null) {
            return new k1();
        }
        return new Ak.M(4, map.keySet().iterator());
    }

    public abstract String toString();
}
