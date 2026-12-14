package gl;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* renamed from: gl.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3417D extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public S4.k f45531j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f45532k;

    /* renamed from: l, reason: collision with root package name */
    public int f45533l;
    public final /* synthetic */ S4.k m;
    public Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3417D(S4.k kVar, Continuation continuation) {
        super(continuation);
        this.m = kVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f45532k = obj;
        this.f45533l |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.emit(null, this);
    }
}
