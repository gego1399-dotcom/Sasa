package B;

import com.checkout.components.card.CardComponent;
import com.checkout.components.interfaces.model.CallbackResult;
import com.checkout.components.interfaces.model.CardMetadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import r0.AbstractC4681f;

/* renamed from: B.u0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0164u0 implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1293a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1 f1294b;

    public /* synthetic */ C0164u0(int i10, Function1 function1) {
        this.f1293a = i10;
        this.f1294b = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CallbackResult a2;
        switch (this.f1293a) {
            case 0:
                Function1 function1 = this.f1294b;
                Long l10 = (Long) obj;
                l10.longValue();
                return function1.invoke(l10);
            case 1:
                Function1 function12 = this.f1294b;
                CardMetadata cardMetadata = (CardMetadata) obj;
                Intrinsics.d(cardMetadata, "cardMetadata");
                return (CallbackResult) function12.invoke(cardMetadata);
            case 2:
                return this.f1294b.invoke(obj);
            case 3:
                Function1 function13 = this.f1294b;
                y0.t it = (y0.t) obj;
                Intrinsics.d(it, "it");
                if (function13 != null) {
                    function13.invoke(Boolean.valueOf(((y0.u) it).a()));
                }
                return Unit.INSTANCE;
            case 4:
                a2 = CardComponent.a(this.f1294b, (CardMetadata) obj);
                return a2;
            case 5:
                this.f1294b.invoke(new mi.A0(((Result) obj).getValue()));
                return Unit.INSTANCE;
            case 6:
                Function1 function14 = this.f1294b;
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                function14.invoke(bool);
                return Unit.INSTANCE;
            default:
                AbstractC4681f abstractC4681f = (AbstractC4681f) this.f1294b.invoke((r0.l) obj);
                synchronized (r0.n.f54460c) {
                    r0.n.f54461d = r0.n.f54461d.t(abstractC4681f.g());
                    Unit unit = Unit.INSTANCE;
                }
                return abstractC4681f;
        }
    }
}
