package gl;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* renamed from: gl.O, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3428O extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f45558j;

    /* renamed from: k, reason: collision with root package name */
    public int f45559k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ N7.b f45560l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3428O(N7.b bVar, Continuation continuation) {
        super(continuation);
        this.f45560l = bVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f45558j = obj;
        this.f45559k |= LinearLayoutManager.INVALID_OFFSET;
        return this.f45560l.emit(null, this);
    }
}
