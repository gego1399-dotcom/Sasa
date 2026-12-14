package R9;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class p extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f13894j;

    /* renamed from: k, reason: collision with root package name */
    public int f13895k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ o f13896l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(o oVar, Continuation continuation) {
        super(continuation);
        this.f13896l = oVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f13894j = obj;
        this.f13895k |= LinearLayoutManager.INVALID_OFFSET;
        return this.f13896l.emit(null, this);
    }
}
