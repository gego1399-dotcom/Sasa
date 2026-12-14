package Mi;

import com.shakebugs.shake.internal.O2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import mi.K0;

/* loaded from: classes4.dex */
public final class k extends LinkedHashMap {

    /* renamed from: a, reason: collision with root package name */
    public final O2 f10342a;

    /* renamed from: b, reason: collision with root package name */
    public final K0 f10343b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10344c;

    public k(O2 o22, K0 k02, int i10) {
        super(10, 0.75f, true);
        this.f10342a = o22;
        this.f10343b = k02;
        this.f10344c = i10;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        if (this.f10344c == 0) {
            return this.f10342a.invoke(obj);
        }
        synchronized (this) {
            Object obj2 = super.get(obj);
            if (obj2 != null) {
                return obj2;
            }
            Object invoke = this.f10342a.invoke(obj);
            put(obj, invoke);
            return invoke;
        }
    }

    @Override // java.util.LinkedHashMap
    public final boolean removeEldestEntry(Map.Entry eldest) {
        Intrinsics.d(eldest, "eldest");
        boolean z5 = super.size() > this.f10344c;
        if (z5) {
            this.f10343b.invoke(eldest.getValue());
        }
        return z5;
    }
}
