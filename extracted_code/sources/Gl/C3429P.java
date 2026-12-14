package gl;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* renamed from: gl.P, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3429P extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f45561j;

    /* renamed from: k, reason: collision with root package name */
    public int f45562k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ S4.k f45563l;
    public Object m;
    public InterfaceC3448j n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3429P(S4.k kVar, Continuation continuation) {
        super(continuation);
        this.f45563l = kVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f45561j = obj;
        this.f45562k |= LinearLayoutManager.INVALID_OFFSET;
        return this.f45563l.emit(null, this);
    }
}
