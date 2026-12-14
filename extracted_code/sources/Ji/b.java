package Ji;

import androidx.recyclerview.widget.LinearLayoutManager;
import gl.InterfaceC3448j;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class b extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f8531j;

    /* renamed from: k, reason: collision with root package name */
    public int f8532k;

    /* renamed from: l, reason: collision with root package name */
    public InterfaceC3448j f8533l;
    public final /* synthetic */ c m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, Continuation continuation) {
        super(continuation);
        this.m = cVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f8531j = obj;
        this.f8532k |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.emit(null, this);
    }
}
