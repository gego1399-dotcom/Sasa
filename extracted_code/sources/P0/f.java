package p0;

import h0.InterfaceC3489i0;
import h0.R0;
import m0.C4181b;
import m0.C4189j;

/* loaded from: classes3.dex */
public final class f extends C4181b implements InterfaceC3489i0 {

    /* renamed from: d, reason: collision with root package name */
    public static final f f53791d = new f(C4189j.f51585e, 0);

    public final f b(androidx.compose.runtime.e eVar, R0 r02) {
        C3.h u = this.f51570a.u(eVar, eVar.hashCode(), r02, 0);
        return u == null ? this : new f((C4189j) u.f2541c, this.f51571b + u.f2540b);
    }

    @Override // m0.C4181b, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof androidx.compose.runtime.e) {
            return super.containsKey((androidx.compose.runtime.e) obj);
        }
        return false;
    }

    @Override // kotlin.collections.AbstractC4077g, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof R0) {
            return super.containsValue((R0) obj);
        }
        return false;
    }

    @Override // m0.C4181b, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof androidx.compose.runtime.e) {
            return (R0) super.get((androidx.compose.runtime.e) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof androidx.compose.runtime.e) ? obj2 : (R0) super.getOrDefault((androidx.compose.runtime.e) obj, (R0) obj2);
    }
}
