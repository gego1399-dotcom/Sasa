package m7;

import com.checkout.components.interfaces.model.CardMetadata;
import com.checkout.components.ui.model.CardScheme;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* renamed from: m7.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4211a extends Cj.i implements Kj.n {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ CardScheme f51644j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ CardMetadata f51645k;

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        C4211a c4211a = new C4211a(3, (Continuation) obj3);
        c4211a.f51644j = (CardScheme) obj;
        c4211a.f51645k = (CardMetadata) obj2;
        return c4211a.invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        CardScheme cardScheme = this.f51644j;
        CardMetadata cardMetadata = this.f51645k;
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        return new Pair(cardScheme, cardMetadata);
    }
}
