package v9;

import T0.j1;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class v extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public Object f56777j;

    /* renamed from: k, reason: collision with root package name */
    public I9.i f56778k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f56779l;
    public final /* synthetic */ j1 m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(j1 j1Var, Continuation continuation) {
        super(continuation);
        this.m = j1Var;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f56779l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.emit(Result.m65boximpl(null), this);
    }
}
