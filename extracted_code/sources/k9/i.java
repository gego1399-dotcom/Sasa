package k9;

import com.checkout.components.interfaces.model.paymentsession.StoredCardInstrument;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p9.C4575i;

/* loaded from: classes3.dex */
public final /* synthetic */ class i implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50581a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f50582b;

    public /* synthetic */ i(j jVar, int i10) {
        this.f50581a = i10;
        this.f50582b = jVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        StoredCardInstrument it = (StoredCardInstrument) obj;
        switch (this.f50581a) {
            case 0:
                Intrinsics.d(it, "it");
                j jVar = this.f50582b;
                Intrinsics.d(jVar, "<this>");
                return Boolean.valueOf(jVar.f50604y.b(it.getScheme(), it.getSchemeLocal()));
            default:
                Intrinsics.d(it, "instrument");
                String instrumentReference = it.getInstrumentReference();
                if (instrumentReference != null) {
                    C4575i c4575i = new C4575i(instrumentReference);
                    j jVar2 = this.f50582b;
                    if (jVar2.c(c4575i)) {
                        jVar2.b(true, instrumentReference);
                    }
                }
                return Unit.INSTANCE;
        }
    }
}
