package Pi;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class a extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f12455j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ b f12456k;

    /* renamed from: l, reason: collision with root package name */
    public int f12457l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, Continuation continuation) {
        super(continuation);
        this.f12456k = bVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f12455j = obj;
        this.f12457l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f12456k.e(this);
    }
}
