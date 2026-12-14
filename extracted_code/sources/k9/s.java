package k9;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class s extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f50632j;

    /* renamed from: k, reason: collision with root package name */
    public int f50633k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ G.f f50634l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(G.f fVar, Continuation continuation) {
        super(continuation);
        this.f50634l = fVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f50632j = obj;
        this.f50633k |= LinearLayoutManager.INVALID_OFFSET;
        return this.f50634l.emit(null, this);
    }
}
