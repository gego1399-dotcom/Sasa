package v9;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.checkout.components.rememberme.CheckoutRememberMe;
import kotlin.coroutines.Continuation;

/* renamed from: v9.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5040b extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f56723j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ CheckoutRememberMe f56724k;

    /* renamed from: l, reason: collision with root package name */
    public int f56725l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5040b(CheckoutRememberMe checkoutRememberMe, Continuation continuation) {
        super(continuation);
        this.f56724k = checkoutRememberMe;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object a2;
        this.f56723j = obj;
        this.f56725l |= LinearLayoutManager.INVALID_OFFSET;
        a2 = this.f56724k.a(this);
        return a2;
    }
}
