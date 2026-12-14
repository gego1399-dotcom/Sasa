package ak;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* renamed from: ak.S, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1174S extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public static final C1174S f20018c = new C1174S(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC1191j it = (InterfaceC1191j) obj;
        Intrinsics.d(it, "it");
        return Boolean.valueOf(it instanceof InterfaceC1183b);
    }
}
