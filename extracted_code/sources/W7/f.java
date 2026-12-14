package W7;

import com.checkout.components.card.CardComponent;
import com.checkout.components.interfaces.model.PaymentMethodName;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final /* synthetic */ class f implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17636a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f17637b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ G8.o f17638c;

    public /* synthetic */ f(k kVar, G8.o oVar, int i10) {
        this.f17636a = i10;
        this.f17637b = kVar;
        this.f17638c = oVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Function1 function1;
        Function1 function12;
        Function1 function13;
        switch (this.f17636a) {
            case 0:
                k9.b l10 = this.f17637b.l();
                if (l10 != null && (function1 = this.f17638c.f5626a) != null) {
                    function1.invoke(l10);
                }
                break;
            case 1:
                Object obj = this.f17637b.f17649B.get(PaymentMethodName.INSTANCE.getCard());
                CardComponent cardComponent = obj instanceof CardComponent ? (CardComponent) obj : null;
                if (cardComponent != null && (function12 = this.f17638c.f5627b) != null) {
                    function12.invoke(cardComponent);
                }
                break;
            default:
                Object obj2 = this.f17637b.f17649B.get(PaymentMethodName.INSTANCE.getCard());
                CardComponent cardComponent2 = obj2 instanceof CardComponent ? (CardComponent) obj2 : null;
                if (cardComponent2 != null && (function13 = this.f17638c.f5628c) != null) {
                    function13.invoke(cardComponent2);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
