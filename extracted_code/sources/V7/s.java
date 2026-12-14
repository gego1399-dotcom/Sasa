package V7;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class s extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f16876j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ P2.u f16877k;

    /* renamed from: l, reason: collision with root package name */
    public int f16878l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(P2.u uVar, Continuation continuation) {
        super(continuation);
        this.f16877k = uVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f16876j = obj;
        this.f16878l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f16877k.invoke(null, this);
    }
}
