package R9;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class k extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f13879j;

    /* renamed from: k, reason: collision with root package name */
    public int f13880k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ N7.b f13881l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(N7.b bVar, Continuation continuation) {
        super(continuation);
        this.f13881l = bVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f13879j = obj;
        this.f13880k |= LinearLayoutManager.INVALID_OFFSET;
        return this.f13881l.emit(null, this);
    }
}
