package S0;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import t0.InterfaceC4835p;

/* renamed from: S0.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0860c extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f14780c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0862d f14781d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0860c(C0862d c0862d, int i10) {
        super(0);
        this.f14780c = i10;
        this.f14781d = c0862d;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f14780c) {
            case 0:
                this.f14781d.M0();
                break;
            default:
                C0862d c0862d = this.f14781d;
                InterfaceC4835p interfaceC4835p = c0862d.f14782o;
                Intrinsics.b(interfaceC4835p, "null cannot be cast to non-null type androidx.compose.ui.modifier.ModifierLocalConsumer");
                ((R0.c) interfaceC4835p).e(c0862d);
                break;
        }
        return Unit.INSTANCE;
    }
}
