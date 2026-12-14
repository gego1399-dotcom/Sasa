package Ni;

import E6.v;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.collections.t;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class a {
    private volatile /* synthetic */ Object current = t.f50853a;

    static {
        AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "current");
    }

    public final Object a(v key) {
        Intrinsics.d(key, "key");
        return ((Map) this.current).get(key);
    }
}
