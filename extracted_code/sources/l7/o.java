package l7;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class o extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f51330j;

    /* renamed from: k, reason: collision with root package name */
    public int f51331k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ N7.b f51332l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(N7.b bVar, Continuation continuation) {
        super(continuation);
        this.f51332l = bVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f51330j = obj;
        this.f51331k |= LinearLayoutManager.INVALID_OFFSET;
        return this.f51332l.emit(null, this);
    }
}
