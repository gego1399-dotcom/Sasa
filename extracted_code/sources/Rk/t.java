package Rk;

import Qk.AbstractC0744z;
import Rj.InterfaceC0850f;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.w;

/* loaded from: classes4.dex */
public final /* synthetic */ class t extends kotlin.jvm.internal.h implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14614a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t(int i10, int i11, Object obj) {
        super(i10, obj);
        this.f14614a = i11;
    }

    @Override // kotlin.jvm.internal.AbstractC4081c, Rj.InterfaceC0847c
    public final String getName() {
        switch (this.f14614a) {
            case 0:
                return "isStrictSupertype";
            default:
                return "equalTypes";
        }
    }

    @Override // kotlin.jvm.internal.AbstractC4081c
    public final InterfaceC0850f getOwner() {
        switch (this.f14614a) {
            case 0:
                return w.f50902a.b(u.class);
            default:
                return w.f50902a.b(l.class);
        }
    }

    @Override // kotlin.jvm.internal.AbstractC4081c
    public final String getSignature() {
        switch (this.f14614a) {
            case 0:
                return "isStrictSupertype(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z";
            default:
                return "equalTypes(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z";
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f14614a) {
            case 0:
                AbstractC0744z p02 = (AbstractC0744z) obj;
                AbstractC0744z p1 = (AbstractC0744z) obj2;
                Intrinsics.d(p02, "p0");
                Intrinsics.d(p1, "p1");
                ((u) this.receiver).getClass();
                k.f14603b.getClass();
                l lVar = j.f14602b;
                return Boolean.valueOf(lVar.b(p02, p1) && !lVar.b(p1, p02));
            default:
                AbstractC0744z p03 = (AbstractC0744z) obj;
                AbstractC0744z p12 = (AbstractC0744z) obj2;
                Intrinsics.d(p03, "p0");
                Intrinsics.d(p12, "p1");
                return Boolean.valueOf(((l) this.receiver).a(p03, p12));
        }
    }
}
