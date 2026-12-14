package dc;

import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public final class s1 extends j1 {

    /* renamed from: c, reason: collision with root package name */
    public static final Map f42258c;

    /* renamed from: b, reason: collision with root package name */
    public final String f42259b;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("charAt", new C0(20));
        hashMap.put("concat", new C0(21));
        hashMap.put("hasOwnProperty", D0.f41904b);
        hashMap.put("indexOf", new C0(22));
        hashMap.put("lastIndexOf", new C0(23));
        hashMap.put("match", new C0(24));
        hashMap.put("replace", new C0(25));
        hashMap.put("search", new C0(26));
        hashMap.put("slice", new C0(27));
        hashMap.put("split", new C0(28));
        hashMap.put("substring", new C0(29));
        hashMap.put("toLocaleLowerCase", new E0(0));
        hashMap.put("toLocaleUpperCase", new E0(1));
        hashMap.put("toLowerCase", new E0(2));
        hashMap.put("toUpperCase", new E0(4));
        hashMap.put("toString", new E0(3));
        hashMap.put("trim", new E0(5));
        f42258c = Collections.unmodifiableMap(hashMap);
    }

    public s1(String str) {
        Preconditions.checkNotNull(str);
        this.f42259b = str;
    }

    @Override // dc.j1
    public final /* synthetic */ Object a() {
        return this.f42259b;
    }

    @Override // dc.j1
    public final boolean d(String str) {
        return f42258c.containsKey(str);
    }

    @Override // dc.j1
    public final InterfaceC2945y0 e(String str) {
        Map map = f42258c;
        if (map.containsKey(str)) {
            return (InterfaceC2945y0) map.get(str);
        }
        throw new IllegalStateException(AbstractC1704b.g("Native Method ", Rh.C.f(51, str), str, " is not defined for type ListWrapper."));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s1)) {
            return false;
        }
        return this.f42259b.equals(((s1) obj).f42259b);
    }

    @Override // dc.j1
    public final Iterator f() {
        return new ae.j(4, this);
    }

    @Override // dc.j1
    /* renamed from: toString */
    public final String a() {
        return this.f42259b.toString();
    }
}
