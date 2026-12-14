package k9;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class n extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f50619j;

    /* renamed from: k, reason: collision with root package name */
    public int f50620k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ N7.b f50621l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(N7.b bVar, Continuation continuation) {
        super(continuation);
        this.f50621l = bVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f50619j = obj;
        this.f50620k |= LinearLayoutManager.INVALID_OFFSET;
        return this.f50621l.emit(null, this);
    }
}
