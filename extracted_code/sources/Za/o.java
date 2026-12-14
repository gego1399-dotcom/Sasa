package za;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class o implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f59129a;

    public o() {
        this.f59129a = new HashMap();
    }

    private final Object writeReplace() throws ObjectStreamException {
        return new n(this.f59129a);
    }

    public final void a(C5410b c5410b, List appEvents) {
        Intrinsics.d(appEvents, "appEvents");
        HashMap hashMap = this.f59129a;
        if (!hashMap.containsKey(c5410b)) {
            hashMap.put(c5410b, CollectionsKt.I0(appEvents));
            return;
        }
        List list = (List) hashMap.get(c5410b);
        if (list == null) {
            return;
        }
        list.addAll(appEvents);
    }

    public o(HashMap appEventMap) {
        Intrinsics.d(appEventMap, "appEventMap");
        HashMap hashMap = new HashMap();
        this.f59129a = hashMap;
        hashMap.putAll(appEventMap);
    }
}
