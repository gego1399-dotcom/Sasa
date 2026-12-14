package V7;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.checkout.components.interfaces.api.PaymentMethodComponent;
import com.checkout.components.interfaces.api.TokenizableComponent;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class L extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public String f16811j;

    /* renamed from: k, reason: collision with root package name */
    public String f16812k;

    /* renamed from: l, reason: collision with root package name */
    public TokenizableComponent f16813l;
    public String m;
    public PaymentMethodComponent n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f16814o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Km.f f16815p;

    /* renamed from: q, reason: collision with root package name */
    public int f16816q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(Km.f fVar, Continuation continuation) {
        super(continuation);
        this.f16815p = fVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f16814o = obj;
        this.f16816q |= LinearLayoutManager.INVALID_OFFSET;
        return this.f16815p.submitPayment(null, null, null, null, this);
    }
}
