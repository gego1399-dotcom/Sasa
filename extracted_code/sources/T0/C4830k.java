package t0;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* renamed from: t0.k, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4830k extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public static final C4830k f54991c = new C4830k(2);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str = (String) obj;
        InterfaceC4835p interfaceC4835p = (InterfaceC4835p) obj2;
        if (str.length() == 0) {
            return interfaceC4835p.toString();
        }
        return str + ", " + interfaceC4835p;
    }
}
