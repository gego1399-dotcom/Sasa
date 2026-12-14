package gi;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* renamed from: gi.j, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3394j extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f45406j;

    /* renamed from: k, reason: collision with root package name */
    public int f45407k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C3395k f45408l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3394j(C3395k c3395k, Continuation continuation) {
        super(continuation);
        this.f45408l = c3395k;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f45406j = obj;
        this.f45407k |= LinearLayoutManager.INVALID_OFFSET;
        return this.f45408l.emit(null, this);
    }
}
