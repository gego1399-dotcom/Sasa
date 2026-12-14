package V7;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.checkout.components.card.CardComponent;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class I extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public CardComponent f16802j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f16803k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Km.f f16804l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(Km.f fVar, Continuation continuation) {
        super(continuation);
        this.f16804l = fVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f16803k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f16804l.showNewCardFormErrors(this);
    }
}
