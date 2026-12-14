package b2;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* renamed from: b2.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1457u extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public C1432E f22798j;

    /* renamed from: k, reason: collision with root package name */
    public k0 f22799k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f22800l;
    public /* synthetic */ Object m;
    public final /* synthetic */ C1432E n;

    /* renamed from: o, reason: collision with root package name */
    public int f22801o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1457u(C1432E c1432e, Continuation continuation) {
        super(continuation);
        this.n = c1432e;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.f22801o |= LinearLayoutManager.INVALID_OFFSET;
        return C1432E.e(this.n, false, this);
    }
}
