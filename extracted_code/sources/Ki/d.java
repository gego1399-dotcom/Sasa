package Ki;

import androidx.recyclerview.widget.LinearLayoutManager;
import gl.InterfaceC3448j;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class d extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f9248j;

    /* renamed from: k, reason: collision with root package name */
    public int f9249k;

    /* renamed from: l, reason: collision with root package name */
    public InterfaceC3448j f9250l;
    public final /* synthetic */ e m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, Continuation continuation) {
        super(continuation);
        this.m = eVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f9248j = obj;
        this.f9249k |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.emit(null, this);
    }
}
