package jk;

import ak.InterfaceC1184c;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* renamed from: jk.G, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3965G extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public static final C3965G f50194c = new C3965G(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC1184c it = (InterfaceC1184c) obj;
        Intrinsics.d(it, "it");
        return Boolean.valueOf(Hf.c.I(Gk.e.k(it)));
    }
}
