package R9;

import com.checkout.components.interfaces.data.PrimitiveStateFlowRepository;
import com.checkout.components.interfaces.model.CardMetadata;
import gl.l0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final /* synthetic */ class c implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13822a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f13823b;

    public /* synthetic */ c(q qVar, int i10) {
        this.f13822a = i10;
        this.f13823b = qVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object value;
        CardMetadata cardMetadata;
        Function1 function1;
        switch (this.f13822a) {
            case 0:
                F9.b bVar = this.f13823b.f13907K;
                if (bVar != null) {
                    bVar.f4999a.invoke();
                }
                break;
            default:
                q qVar = this.f13823b;
                N9.a aVar = qVar.f13908L;
                F9.b bVar2 = qVar.f13907K;
                l0 l0Var = ((N9.b) aVar).f10595a;
                do {
                    value = l0Var.getValue();
                } while (!l0Var.h(value, ""));
                F9.i iVar = (F9.i) qVar.f13913Q.getValue();
                if (!Intrinsics.areEqual(iVar != null ? iVar.f5044a : null, "ADD_CARD_ITEM_ID") && (cardMetadata = (CardMetadata) qVar.f13911O.invoke()) != null && bVar2 != null && (function1 = bVar2.f5003e) != null) {
                }
                PrimitiveStateFlowRepository primitiveStateFlowRepository = qVar.f13905I;
                F9.i iVar2 = (F9.i) primitiveStateFlowRepository.getFlow().getValue();
                primitiveStateFlowRepository.update((PrimitiveStateFlowRepository) (iVar2 != null ? F9.i.a(iVar2, "ADD_CARD_ITEM_ID", null, false, null, 2046) : null));
                if (bVar2 != null) {
                    bVar2.f4999a.invoke();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
