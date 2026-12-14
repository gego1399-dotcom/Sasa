package nm;

import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: e, reason: collision with root package name */
    public static final mm.a f53311e = new mm.a("_root_");

    /* renamed from: a, reason: collision with root package name */
    public final A8.a f53312a;

    /* renamed from: b, reason: collision with root package name */
    public final Set f53313b;

    /* renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f53314c;

    /* renamed from: d, reason: collision with root package name */
    public final pm.a f53315d;

    public a(A8.a aVar) {
        this.f53312a = aVar;
        Set newSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        Intrinsics.c(newSetFromMap, "newSetFromMap(...)");
        this.f53313b = newSetFromMap;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.f53314c = concurrentHashMap;
        mm.a aVar2 = f53311e;
        pm.a aVar3 = new pm.a(aVar2, aVar);
        this.f53315d = aVar3;
        newSetFromMap.add(aVar2);
        concurrentHashMap.put("_root_", aVar3);
    }
}
