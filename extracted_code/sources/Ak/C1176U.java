package ak;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* renamed from: ak.U, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1176U extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public static final C1176U f20020c = new C1176U(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC1191j it = (InterfaceC1191j) obj;
        Intrinsics.d(it, "it");
        List typeParameters = ((InterfaceC1183b) it).getTypeParameters();
        Intrinsics.c(typeParameters, "it as CallableDescriptor).typeParameters");
        return CollectionsKt.A(typeParameters);
    }
}
