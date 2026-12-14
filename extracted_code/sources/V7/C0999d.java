package V7;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.checkout.components.interfaces.api.PaymentMethodComponent;

/* renamed from: V7.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0999d extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public PaymentMethodComponent f16835j;

    /* renamed from: k, reason: collision with root package name */
    public G8.o f16836k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f16837l;
    public final /* synthetic */ W7.k m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0999d(W7.k kVar, Cj.c cVar) {
        super(cVar);
        this.m = kVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f16837l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return W7.k.i(this.m, null, null, null, null, this);
    }
}
