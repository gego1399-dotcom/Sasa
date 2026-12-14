package O9;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class f extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f11228j;

    /* renamed from: k, reason: collision with root package name */
    public int f11229k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ N7.b f11230l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(N7.b bVar, Continuation continuation) {
        super(continuation);
        this.f11230l = bVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f11228j = obj;
        this.f11229k |= LinearLayoutManager.INVALID_OFFSET;
        return this.f11230l.emit(null, this);
    }
}
