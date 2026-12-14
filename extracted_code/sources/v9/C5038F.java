package v9;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.checkout.components.rememberme.CheckoutRememberMe;
import kotlin.coroutines.Continuation;

/* renamed from: v9.F, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5038F extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f56717j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ CheckoutRememberMe f56718k;

    /* renamed from: l, reason: collision with root package name */
    public int f56719l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5038F(CheckoutRememberMe checkoutRememberMe, Continuation continuation) {
        super(continuation);
        this.f56718k = checkoutRememberMe;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f56717j = obj;
        this.f56719l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f56718k.checkPrefilledData(this);
    }
}
