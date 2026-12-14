package R9;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class l extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f13882j;

    /* renamed from: k, reason: collision with root package name */
    public int f13883k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ N7.b f13884l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(N7.b bVar, Continuation continuation) {
        super(continuation);
        this.f13884l = bVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f13882j = obj;
        this.f13883k |= LinearLayoutManager.INVALID_OFFSET;
        return this.f13884l.emit(null, this);
    }
}
