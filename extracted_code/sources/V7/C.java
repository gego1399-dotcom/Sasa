package V7;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.checkout.components.interfaces.model.paymentsession.StoredCardInstrument;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final class C extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public Function1 f16777j;

    /* renamed from: k, reason: collision with root package name */
    public StoredCardInstrument f16778k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f16779l;
    public final /* synthetic */ W7.x m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(W7.x xVar, Cj.c cVar) {
        super(cVar);
        this.m = xVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f16779l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.b(null, this);
    }
}
