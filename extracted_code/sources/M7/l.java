package m7;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class l extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f51673j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ t7.d f51674k;

    /* renamed from: l, reason: collision with root package name */
    public int f51675l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(t7.d dVar, Continuation continuation) {
        super(continuation);
        this.f51674k = dVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f51673j = obj;
        this.f51675l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f51674k.c(this);
    }
}
