package V7;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.checkout.components.card.CardComponent;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final class G extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public CardComponent f16794j;

    /* renamed from: k, reason: collision with root package name */
    public Cj.i f16795k;

    /* renamed from: l, reason: collision with root package name */
    public Function1 f16796l;
    public boolean m;
    public /* synthetic */ Object n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Km.f f16797o;

    /* renamed from: p, reason: collision with root package name */
    public int f16798p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(Km.f fVar, Continuation continuation) {
        super(continuation);
        this.f16797o = fVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.f16798p |= LinearLayoutManager.INVALID_OFFSET;
        return this.f16797o.j(null, false, null, null, this);
    }
}
