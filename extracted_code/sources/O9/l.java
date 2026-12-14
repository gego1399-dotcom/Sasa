package O9;

import androidx.recyclerview.widget.LinearLayoutManager;
import gl.InterfaceC3448j;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class l extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f11245j;

    /* renamed from: k, reason: collision with root package name */
    public int f11246k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ i f11247l;
    public InterfaceC3448j m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(i iVar, Continuation continuation) {
        super(continuation);
        this.f11247l = iVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f11245j = obj;
        this.f11246k |= LinearLayoutManager.INVALID_OFFSET;
        return this.f11247l.emit(null, this);
    }
}
