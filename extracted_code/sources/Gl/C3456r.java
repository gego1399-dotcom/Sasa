package gl;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* renamed from: gl.r, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3456r extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f45653j;

    /* renamed from: k, reason: collision with root package name */
    public int f45654k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C3457s f45655l;
    public Object m;
    public InterfaceC3448j n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3456r(C3457s c3457s, Continuation continuation) {
        super(continuation);
        this.f45655l = c3457s;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f45653j = obj;
        this.f45654k |= LinearLayoutManager.INVALID_OFFSET;
        return this.f45655l.collect(null, this);
    }
}
