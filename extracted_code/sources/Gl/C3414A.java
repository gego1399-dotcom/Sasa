package gl;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* renamed from: gl.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3414A extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public C3415B f45521j;

    /* renamed from: k, reason: collision with root package name */
    public Object f45522k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f45523l;
    public final /* synthetic */ C3415B m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3414A(C3415B c3415b, Continuation continuation) {
        super(continuation);
        this.m = c3415b;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f45523l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.emit(null, this);
    }
}
