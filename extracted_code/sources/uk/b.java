package Uk;

import Ok.t;
import Qk.e0;
import ak.InterfaceC1173Q;
import ak.InterfaceC1188g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class b extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public static final b f16409c = new b(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        e0 it = (e0) obj;
        Intrinsics.d(it, "it");
        InterfaceC1188g j10 = it.x().j();
        boolean z5 = false;
        if (j10 != null && ((j10 instanceof t) || (j10 instanceof InterfaceC1173Q))) {
            z5 = true;
        }
        return Boolean.valueOf(z5);
    }
}
