package O9;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class h extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f11233j;

    /* renamed from: k, reason: collision with root package name */
    public int f11234k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ i f11235l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, Continuation continuation) {
        super(continuation);
        this.f11235l = iVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f11233j = obj;
        this.f11234k |= LinearLayoutManager.INVALID_OFFSET;
        return this.f11235l.emit(null, this);
    }
}
