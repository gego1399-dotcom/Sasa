package m7;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.checkout.components.card.CardComponent;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class r extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f51692j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ CardComponent f51693k;

    /* renamed from: l, reason: collision with root package name */
    public int f51694l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(CardComponent cardComponent, Continuation continuation) {
        super(continuation);
        this.f51693k = cardComponent;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f51692j = obj;
        this.f51694l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f51693k.tokenize(this);
    }
}
