package gi;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class x extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f45452j;

    /* renamed from: k, reason: collision with root package name */
    public int f45453k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ N7.b f45454l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(N7.b bVar, Continuation continuation) {
        super(continuation);
        this.f45454l = bVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f45452j = obj;
        this.f45453k |= LinearLayoutManager.INVALID_OFFSET;
        return this.f45454l.emit(null, this);
    }
}
