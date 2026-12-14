package W3;

import A.C0055y;
import V3.C0983m;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class y extends Lambda implements Function1 {

    /* renamed from: d, reason: collision with root package name */
    public static final y f17535d = new y(1, 0);

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f17536c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y(int i10, int i11) {
        super(i10);
        this.f17536c = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f17536c) {
            case 0:
                return ((C0983m) obj).f16674f;
            default:
                V3.E e10 = ((C0983m) ((C0055y) obj).a()).f16670b;
                Intrinsics.b(e10, "null cannot be cast to non-null type androidx.navigation.compose.ComposeNavigator.Destination");
                int i10 = V3.E.f16573i;
                for (V3.E e11 : V3.B.b((h) e10)) {
                }
                return null;
        }
    }
}
