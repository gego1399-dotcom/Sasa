package Tj;

import Mk.s;
import Rj.InterfaceC0850f;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.w;
import uk.C5005y;

/* loaded from: classes4.dex */
public final /* synthetic */ class a extends h implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public static final a f15837a = new a(2);

    @Override // kotlin.jvm.internal.AbstractC4081c, Rj.InterfaceC0847c
    public final String getName() {
        return "loadFunction";
    }

    @Override // kotlin.jvm.internal.AbstractC4081c
    public final InterfaceC0850f getOwner() {
        return w.f50902a.b(s.class);
    }

    @Override // kotlin.jvm.internal.AbstractC4081c
    public final String getSignature() {
        return "loadFunction(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Function;)Lorg/jetbrains/kotlin/descriptors/SimpleFunctionDescriptor;";
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        s p02 = (s) obj;
        C5005y p1 = (C5005y) obj2;
        Intrinsics.d(p02, "p0");
        Intrinsics.d(p1, "p1");
        return p02.e(p1);
    }
}
