package V7;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;
import n8.C4345a;

/* loaded from: classes3.dex */
public final class D extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f16780j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C4345a f16781k;

    /* renamed from: l, reason: collision with root package name */
    public int f16782l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(C4345a c4345a, Continuation continuation) {
        super(continuation);
        this.f16781k = c4345a;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f16780j = obj;
        this.f16782l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f16781k.tokenize(this);
    }
}
