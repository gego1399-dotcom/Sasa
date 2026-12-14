package Uj;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Uj.d, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0947d extends v0 {

    /* renamed from: b, reason: collision with root package name */
    public final Function1 f16304b;

    /* renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f16305c;

    public C0947d(Function1 compute) {
        Intrinsics.d(compute, "compute");
        this.f16304b = compute;
        this.f16305c = new ConcurrentHashMap();
    }

    public final Object b(Class key) {
        Intrinsics.d(key, "key");
        ConcurrentHashMap concurrentHashMap = this.f16305c;
        Object obj = concurrentHashMap.get(key);
        if (obj != null) {
            return obj;
        }
        Object invoke = this.f16304b.invoke(key);
        Object putIfAbsent = concurrentHashMap.putIfAbsent(key, invoke);
        return putIfAbsent == null ? invoke : putIfAbsent;
    }
}
