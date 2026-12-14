package qm;

import A2.k;
import Rj.InterfaceC0848d;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f54416a = new ConcurrentHashMap();

    public static final String a(InterfaceC0848d interfaceC0848d) {
        Intrinsics.d(interfaceC0848d, "<this>");
        ConcurrentHashMap concurrentHashMap = f54416a;
        String str = (String) concurrentHashMap.get(interfaceC0848d);
        if (str != null) {
            return str;
        }
        String name = k.A(interfaceC0848d).getName();
        concurrentHashMap.put(interfaceC0848d, name);
        return name;
    }
}
