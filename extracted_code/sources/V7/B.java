package V7;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;
import n8.C4345a;

/* loaded from: classes3.dex */
public final class B extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f16774j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C4345a f16775k;

    /* renamed from: l, reason: collision with root package name */
    public int f16776l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(C4345a c4345a, Continuation continuation) {
        super(continuation);
        this.f16775k = c4345a;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f16774j = obj;
        this.f16776l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f16775k.isValid(this);
    }
}
