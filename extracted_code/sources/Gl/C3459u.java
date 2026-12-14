package gl;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* renamed from: gl.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3459u extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f45662j;

    /* renamed from: k, reason: collision with root package name */
    public int f45663k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C3460v f45664l;
    public C3460v m;
    public InterfaceC3448j n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3459u(C3460v c3460v, Continuation continuation) {
        super(continuation);
        this.f45664l = c3460v;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f45662j = obj;
        this.f45663k |= LinearLayoutManager.INVALID_OFFSET;
        return this.f45664l.collect(null, this);
    }
}
