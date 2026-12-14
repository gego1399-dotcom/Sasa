package w9;

import com.checkout.components.rememberme.di.DiComponent;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t2.AbstractC4845c;
import z9.InterfaceC5404a;

/* renamed from: w9.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C5093d implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56954a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC5404a f56955b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ DiComponent f56956c;

    public /* synthetic */ C5093d(DiComponent diComponent, InterfaceC5404a interfaceC5404a) {
        this.f56956c = diComponent;
        this.f56955b = interfaceC5404a;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AbstractC4845c viewModel = (AbstractC4845c) obj;
        switch (this.f56954a) {
            case 0:
                Intrinsics.d(viewModel, "$this$viewModel");
                DiComponent diComponent = this.f56956c;
                return new C5092c(diComponent.challengeRepository(), this.f56955b, K0.c.Q(diComponent.styleProvider()));
            default:
                Intrinsics.d(viewModel, "$this$viewModel");
                DiComponent diComponent2 = this.f56956c;
                return new x9.e(this.f56955b, diComponent2.createHintChallengeUseCase(), diComponent2.challengeRepository(), K0.c.Q(diComponent2.styleProvider()));
        }
    }

    public /* synthetic */ C5093d(InterfaceC5404a interfaceC5404a, DiComponent diComponent) {
        this.f56955b = interfaceC5404a;
        this.f56956c = diComponent;
    }
}
