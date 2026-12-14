package Q0;

import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* renamed from: Q0.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0702h extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public static final C0702h f12617c = new C0702h(2);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
        int intValue = ((Number) obj2).intValue();
        C3507s c3507s = (C3507s) interfaceC3500o;
        if (!c3507s.N(intValue & 1, (intValue & 3) != 2)) {
            c3507s.Q();
        }
        return Unit.INSTANCE;
    }
}
