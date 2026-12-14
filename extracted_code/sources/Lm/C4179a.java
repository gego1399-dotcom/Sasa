package lm;

import Rj.InterfaceC0848d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: lm.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4179a {

    /* renamed from: a, reason: collision with root package name */
    public final List f51565a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public int f51566b;

    public final Object a(InterfaceC0848d clazz) {
        Object obj;
        Intrinsics.d(clazz, "clazz");
        List list = this.f51565a;
        if (list.isEmpty()) {
            return null;
        }
        int i10 = this.f51566b;
        List list2 = this.f51565a;
        Object obj2 = list2.get(i10);
        if (!clazz.t(obj2)) {
            obj2 = null;
        }
        Object obj3 = obj2 != null ? obj2 : null;
        if (obj3 != null && this.f51566b < CollectionsKt.O(list2)) {
            this.f51566b++;
        }
        if (obj3 != null) {
            return obj3;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (clazz.t(obj)) {
                break;
            }
        }
        if (obj == null) {
            return null;
        }
        return obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C4179a) {
            return Intrinsics.areEqual(this.f51565a, ((C4179a) obj).f51565a) && Intrinsics.areEqual(null, null);
        }
        return false;
    }

    public final int hashCode() {
        return this.f51565a.hashCode() * 31;
    }

    public final String toString() {
        return "DefinitionParameters" + CollectionsKt.G0(this.f51565a);
    }
}
