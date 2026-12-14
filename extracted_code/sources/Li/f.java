package Li;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class f extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f9864j;

    /* renamed from: k, reason: collision with root package name */
    public int f9865k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ g f9866l;
    public Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, Continuation continuation) {
        super(continuation);
        this.f9866l = gVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f9864j = obj;
        this.f9865k |= LinearLayoutManager.INVALID_OFFSET;
        return this.f9866l.emit(null, this);
    }
}
