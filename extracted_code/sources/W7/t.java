package W7;

import com.checkout.components.interfaces.api.TokenizableComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import z0.C5364b;

/* loaded from: classes3.dex */
public final /* synthetic */ class t implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17720a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function0 f17721b;

    public /* synthetic */ t(int i10, Function0 function0) {
        this.f17720a = i10;
        this.f17721b = function0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f17720a) {
            case 0:
                TokenizableComponent it = (TokenizableComponent) obj;
                Intrinsics.d(it, "it");
                this.f17721b.invoke();
                return Unit.INSTANCE;
            default:
                return (C5364b) this.f17721b.invoke();
        }
    }
}
