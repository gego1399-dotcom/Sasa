package Mk;

import Rj.InterfaceC0850f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import zk.C5431b;

/* loaded from: classes4.dex */
public final /* synthetic */ class A extends kotlin.jvm.internal.h implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public static final A f10351a = new A(1);

    @Override // kotlin.jvm.internal.AbstractC4081c, Rj.InterfaceC0847c
    public final String getName() {
        return "getOuterClassId";
    }

    @Override // kotlin.jvm.internal.AbstractC4081c
    public final InterfaceC0850f getOwner() {
        return kotlin.jvm.internal.w.f50902a.b(C5431b.class);
    }

    @Override // kotlin.jvm.internal.AbstractC4081c
    public final String getSignature() {
        return "getOuterClassId()Lorg/jetbrains/kotlin/name/ClassId;";
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C5431b p02 = (C5431b) obj;
        Intrinsics.d(p02, "p0");
        return p02.f();
    }
}
