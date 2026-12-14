package gk;

import Rj.InterfaceC0850f;
import java.lang.reflect.Method;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final /* synthetic */ class q extends kotlin.jvm.internal.h implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public static final q f45512a = new q(1);

    @Override // kotlin.jvm.internal.AbstractC4081c, Rj.InterfaceC0847c
    public final String getName() {
        return "<init>";
    }

    @Override // kotlin.jvm.internal.AbstractC4081c
    public final InterfaceC0850f getOwner() {
        return kotlin.jvm.internal.w.f50902a.b(C3401A.class);
    }

    @Override // kotlin.jvm.internal.AbstractC4081c
    public final String getSignature() {
        return "<init>(Ljava/lang/reflect/Method;)V";
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Method p02 = (Method) obj;
        Intrinsics.d(p02, "p0");
        return new C3401A(p02);
    }
}
