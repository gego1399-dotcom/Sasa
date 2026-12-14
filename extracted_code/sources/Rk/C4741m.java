package rk;

import ak.InterfaceC1184c;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* renamed from: rk.m, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4741m extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public static final C4741m f54670c = new C4741m(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC1184c it = (InterfaceC1184c) obj;
        Intrinsics.d(it, "it");
        dk.u A02 = it.A0();
        Intrinsics.checkNotNull(A02);
        return A02.getType();
    }
}
