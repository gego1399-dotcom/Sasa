package Uj;

import ak.InterfaceC1166J;
import ak.InterfaceC1186e;
import ak.InterfaceC1191j;
import java.lang.reflect.Type;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class U extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f16278c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ V f16279d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ U(V v10, int i10) {
        super(0);
        this.f16278c = i10;
        this.f16279d = v10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f16278c) {
            case 0:
                return A0.d(this.f16279d.d());
            default:
                V v10 = this.f16279d;
                InterfaceC1166J d7 = v10.d();
                AbstractC0961s abstractC0961s = v10.f16281a;
                if (!(d7 instanceof dk.u) || !Intrinsics.areEqual(A0.h(abstractC0961s.n()), d7) || abstractC0961s.n().l() != 2) {
                    return (Type) abstractC0961s.j().a().get(v10.f16282b);
                }
                InterfaceC1191j j10 = abstractC0961s.n().j();
                Intrinsics.b(j10, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                Class l10 = A0.l((InterfaceC1186e) j10);
                if (l10 != null) {
                    return l10;
                }
                throw new r0("Cannot determine receiver Java type of inherited declaration: " + d7);
        }
    }
}
