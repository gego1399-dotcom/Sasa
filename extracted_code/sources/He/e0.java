package He;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class e0 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public String f6421j;

    /* renamed from: k, reason: collision with root package name */
    public c0 f6422k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f6423l;
    public final /* synthetic */ f0 m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(f0 f0Var, Continuation continuation) {
        super(continuation);
        this.m = f0Var;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f6423l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return f0.a(this.m, null, null, this);
    }
}
