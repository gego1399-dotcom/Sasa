package Gk;

import Rj.InterfaceC0850f;
import dk.S;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.w;

/* loaded from: classes4.dex */
public final /* synthetic */ class b extends h implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public static final b f5784a = new b(1);

    @Override // kotlin.jvm.internal.AbstractC4081c, Rj.InterfaceC0847c
    public final String getName() {
        return "declaresDefaultValue";
    }

    @Override // kotlin.jvm.internal.AbstractC4081c
    public final InterfaceC0850f getOwner() {
        return w.f50902a.b(S.class);
    }

    @Override // kotlin.jvm.internal.AbstractC4081c
    public final String getSignature() {
        return "declaresDefaultValue()Z";
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        S p02 = (S) obj;
        Intrinsics.d(p02, "p0");
        return Boolean.valueOf(p02.e3());
    }
}
