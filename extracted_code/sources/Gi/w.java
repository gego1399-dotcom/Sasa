package gi;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class w extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f45449j;

    /* renamed from: k, reason: collision with root package name */
    public int f45450k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C3395k f45451l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(C3395k c3395k, Continuation continuation) {
        super(continuation);
        this.f45451l = c3395k;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f45449j = obj;
        this.f45450k |= LinearLayoutManager.INVALID_OFFSET;
        return this.f45451l.emit(null, this);
    }
}
