package m7;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.checkout.components.interfaces.component.PaymentButtonAction;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final class k extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public PaymentButtonAction f51668j;

    /* renamed from: k, reason: collision with root package name */
    public Boolean f51669k;

    /* renamed from: l, reason: collision with root package name */
    public Function0 f51670l;
    public boolean m;
    public /* synthetic */ Object n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ t7.d f51671o;

    /* renamed from: p, reason: collision with root package name */
    public int f51672p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(t7.d dVar, Continuation continuation) {
        super(continuation);
        this.f51671o = dVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.f51672p |= LinearLayoutManager.INVALID_OFFSET;
        return this.f51671o.a(null, null, null, false, this);
    }
}
