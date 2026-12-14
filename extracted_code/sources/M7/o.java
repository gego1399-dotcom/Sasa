package m7;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.checkout.components.card.CardComponent;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class o extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f51683j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ CardComponent f51684k;

    /* renamed from: l, reason: collision with root package name */
    public int f51685l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(CardComponent cardComponent, Continuation continuation) {
        super(continuation);
        this.f51684k = cardComponent;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f51683j = obj;
        this.f51685l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f51684k.isAvailable(this);
    }
}
