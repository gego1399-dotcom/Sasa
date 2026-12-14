package Uj;

import Rj.InterfaceC0850f;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final /* synthetic */ class S extends kotlin.jvm.internal.h implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public static final S f16275a = new S(2);

    @Override // kotlin.jvm.internal.AbstractC4081c, Rj.InterfaceC0847c
    public final String getName() {
        return "loadProperty";
    }

    @Override // kotlin.jvm.internal.AbstractC4081c
    public final InterfaceC0850f getOwner() {
        return kotlin.jvm.internal.w.f50902a.b(Mk.s.class);
    }

    @Override // kotlin.jvm.internal.AbstractC4081c
    public final String getSignature() {
        return "loadProperty(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Property;)Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;";
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Mk.s p02 = (Mk.s) obj;
        uk.G p1 = (uk.G) obj2;
        Intrinsics.d(p02, "p0");
        Intrinsics.d(p1, "p1");
        return p02.f(p1);
    }
}
