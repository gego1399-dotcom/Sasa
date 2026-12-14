package Y;

import A0.F;
import Q0.InterfaceC0716w;
import h0.H0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final /* synthetic */ class a extends kotlin.jvm.internal.i implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f18512a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(j jVar) {
        super(1, kotlin.jvm.internal.k.class, "localToScreen", "startInput$localToScreen(Landroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode;[F)V", 0);
        this.f18512a = jVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float[] fArr = ((F) obj).f232a;
        InterfaceC0716w interfaceC0716w = (InterfaceC0716w) ((H0) this.f18512a.f18539r).getValue();
        if (interfaceC0716w != null) {
            if (!interfaceC0716w.f()) {
                interfaceC0716w = null;
            }
            if (interfaceC0716w != null) {
                interfaceC0716w.D(fArr);
            }
        }
        return Unit.INSTANCE;
    }
}
