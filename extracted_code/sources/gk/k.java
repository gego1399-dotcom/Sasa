package gk;

import Rj.InterfaceC0850f;
import java.lang.reflect.Member;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final /* synthetic */ class k extends kotlin.jvm.internal.h implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public static final k f45506a = new k(1);

    @Override // kotlin.jvm.internal.AbstractC4081c, Rj.InterfaceC0847c
    public final String getName() {
        return "isSynthetic";
    }

    @Override // kotlin.jvm.internal.AbstractC4081c
    public final InterfaceC0850f getOwner() {
        return kotlin.jvm.internal.w.f50902a.b(Member.class);
    }

    @Override // kotlin.jvm.internal.AbstractC4081c
    public final String getSignature() {
        return "isSynthetic()Z";
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Member p02 = (Member) obj;
        Intrinsics.d(p02, "p0");
        return Boolean.valueOf(p02.isSynthetic());
    }
}
