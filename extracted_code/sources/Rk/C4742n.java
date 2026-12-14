package rk;

import Qk.AbstractC0744z;
import ak.InterfaceC1184c;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* renamed from: rk.n, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4742n extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public static final C4742n f54671c = new C4742n(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC1184c it = (InterfaceC1184c) obj;
        Intrinsics.d(it, "it");
        AbstractC0744z returnType = it.getReturnType();
        Intrinsics.checkNotNull(returnType);
        return returnType;
    }
}
