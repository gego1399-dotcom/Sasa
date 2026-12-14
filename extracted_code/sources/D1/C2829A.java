package d1;

import A0.C0076u;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: d1.A, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2829A implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public static final C2829A f41580a = new C2829A();

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
            return new C0076u(C0076u.f326h);
        }
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Int");
        return new C0076u(A0.M.c(((Integer) obj).intValue()));
    }
}
