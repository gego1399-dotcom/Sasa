package V7;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.checkout.components.interfaces.api.PaymentMethodComponent;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class p extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public String f16865j;

    /* renamed from: k, reason: collision with root package name */
    public Map f16866k;

    /* renamed from: l, reason: collision with root package name */
    public PaymentMethodComponent f16867l;
    public boolean m;
    public /* synthetic */ Object n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.auth.api.signin.internal.i f16868o;

    /* renamed from: p, reason: collision with root package name */
    public int f16869p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(com.google.android.gms.auth.api.signin.internal.i iVar, Continuation continuation) {
        super(continuation);
        this.f16868o = iVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.f16869p |= LinearLayoutManager.INVALID_OFFSET;
        return this.f16868o.invoke(null, null, false, this);
    }
}
