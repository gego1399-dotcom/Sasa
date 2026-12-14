package R9;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class m extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f13885j;

    /* renamed from: k, reason: collision with root package name */
    public int f13886k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ N7.b f13887l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(N7.b bVar, Continuation continuation) {
        super(continuation);
        this.f13887l = bVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f13885j = obj;
        this.f13886k |= LinearLayoutManager.INVALID_OFFSET;
        return this.f13887l.emit(null, this);
    }
}
