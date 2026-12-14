package k9;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class o extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f50622j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ b f50623k;

    /* renamed from: l, reason: collision with root package name */
    public int f50624l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(b bVar, Continuation continuation) {
        super(continuation);
        this.f50623k = bVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f50622j = obj;
        this.f50624l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f50623k.tokenize(this);
    }
}
