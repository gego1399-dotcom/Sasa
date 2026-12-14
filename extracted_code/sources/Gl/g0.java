package gl;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class g0 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f45612j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ G.f f45613k;

    /* renamed from: l, reason: collision with root package name */
    public int f45614l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(G.f fVar, Continuation continuation) {
        super(continuation);
        this.f45613k = fVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f45612j = obj;
        this.f45614l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f45613k.a(0, this);
    }
}
