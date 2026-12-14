package a9;

import Bj.h;
import Cj.c;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.checkout.components.kmp.rememberme.shared.CheckoutKMPRememberMe;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class b extends c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f19858j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ CheckoutKMPRememberMe f19859k;

    /* renamed from: l, reason: collision with root package name */
    public int f19860l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(CheckoutKMPRememberMe checkoutKMPRememberMe, Continuation continuation) {
        super(continuation);
        this.f19859k = checkoutKMPRememberMe;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f19858j = obj;
        this.f19860l |= LinearLayoutManager.INVALID_OFFSET;
        Object m14isAccountAvailablegIAlus = this.f19859k.m14isAccountAvailablegIAlus(null, this);
        return m14isAccountAvailablegIAlus == h.getCOROUTINE_SUSPENDED() ? m14isAccountAvailablegIAlus : Result.m65boximpl(m14isAccountAvailablegIAlus);
    }
}
