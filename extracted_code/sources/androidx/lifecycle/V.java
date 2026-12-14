package androidx.lifecycle;

import T0.C0937x0;
import gl.InterfaceC3432T;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import s2.AbstractC4769a;
import xj.C5222f;

/* loaded from: classes3.dex */
public final class V {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f21691a;

    /* renamed from: b, reason: collision with root package name */
    public final Km.f f21692b;

    public V(C5222f c5222f) {
        this.f21691a = new LinkedHashMap();
        this.f21692b = new Km.f(c5222f);
    }

    public final Object a(String str) {
        Object value;
        Km.f fVar = this.f21692b;
        LinkedHashMap linkedHashMap = (LinkedHashMap) fVar.f9360b;
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) fVar.f9363e;
        try {
            InterfaceC3432T interfaceC3432T = (InterfaceC3432T) linkedHashMap2.get(str);
            if (interfaceC3432T != null && (value = ((gl.l0) interfaceC3432T).getValue()) != null) {
                return value;
            }
            return linkedHashMap.get(str);
        } catch (ClassCastException unused) {
            linkedHashMap.remove(str);
            ((LinkedHashMap) fVar.f9362d).remove(str);
            linkedHashMap2.remove(str);
            return null;
        }
    }

    public final U b(String str) {
        U u;
        Km.f fVar = this.f21692b;
        LinkedHashMap linkedHashMap = (LinkedHashMap) fVar.f9363e;
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) fVar.f9360b;
        if (linkedHashMap.containsKey(str)) {
            throw new IllegalArgumentException(A.B.m("StateFlow and LiveData are mutually exclusive for the same key. Please use either 'getMutableStateFlow' or 'getLiveData' for key '", str, "', but not both.").toString());
        }
        LinkedHashMap linkedHashMap3 = this.f21691a;
        Object obj = linkedHashMap3.get(str);
        Object obj2 = obj;
        if (obj == null) {
            if (linkedHashMap2.containsKey(str)) {
                U u6 = new U(linkedHashMap2.get(str));
                u6.f21689c = str;
                u6.f21690d = this;
                u = u6;
            } else {
                U u10 = new U();
                u10.f21689c = str;
                u10.f21690d = this;
                u = u10;
            }
            linkedHashMap3.put(str, u);
            obj2 = u;
        }
        return (U) obj2;
    }

    public final C0937x0 c() {
        return (C0937x0) this.f21692b.f9364f;
    }

    public final void d(String str, Object obj) {
        if (obj != null) {
            List list = AbstractC4769a.f54725a;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((Class) it.next()).isInstance(obj)) {
                    }
                }
            }
            StringBuilder sb2 = new StringBuilder("Can't put value with type ");
            Intrinsics.checkNotNull(obj);
            sb2.append(obj.getClass());
            sb2.append(" into saved state");
            throw new IllegalArgumentException(sb2.toString().toString());
        }
        List list2 = AbstractC4769a.f54725a;
        Object obj2 = this.f21691a.get(str);
        J j10 = obj2 instanceof J ? (J) obj2 : null;
        if (j10 != null) {
            j10.setValue(obj);
        }
        this.f21692b.K(str, obj);
    }

    public V() {
        this.f21691a = new LinkedHashMap();
        this.f21692b = new Km.f(kotlin.collections.t.f50853a);
    }
}
