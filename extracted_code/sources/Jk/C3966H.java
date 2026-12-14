package jk;

import ak.InterfaceC1184c;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* renamed from: jk.H, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3966H extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public static final C3966H f50195c = new C3966H(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC1184c it = (InterfaceC1184c) obj;
        Intrinsics.d(it, "it");
        int i10 = AbstractC3976e.f50234l;
        dk.L l10 = (dk.L) it;
        return Boolean.valueOf(Xj.h.y(l10) && Gk.e.b(l10, new com.shakebugs.shake.internal.D(25, l10)) != null);
    }
}
