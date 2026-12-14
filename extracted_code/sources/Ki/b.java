package Ki;

import androidx.recyclerview.widget.LinearLayoutManager;
import gl.InterfaceC3448j;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class b extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f9241j;

    /* renamed from: k, reason: collision with root package name */
    public int f9242k;

    /* renamed from: l, reason: collision with root package name */
    public InterfaceC3448j f9243l;
    public final /* synthetic */ Ji.c m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Ji.c cVar, Continuation continuation) {
        super(continuation);
        this.m = cVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f9241j = obj;
        this.f9242k |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.emit(null, this);
    }
}
