package m7;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.checkout.components.card.CardComponent;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class q extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f51689j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ CardComponent f51690k;

    /* renamed from: l, reason: collision with root package name */
    public int f51691l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(CardComponent cardComponent, Continuation continuation) {
        super(continuation);
        this.f51690k = cardComponent;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f51689j = obj;
        this.f51691l |= LinearLayoutManager.INVALID_OFFSET;
        Object m13onSendCardMetaDataRequestgIAlus = this.f51690k.m13onSendCardMetaDataRequestgIAlus(null, this);
        return m13onSendCardMetaDataRequestgIAlus == Bj.h.getCOROUTINE_SUSPENDED() ? m13onSendCardMetaDataRequestgIAlus : Result.m65boximpl(m13onSendCardMetaDataRequestgIAlus);
    }
}
