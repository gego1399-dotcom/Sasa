package gi;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* renamed from: gi.n, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3398n extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f45418j;

    /* renamed from: k, reason: collision with root package name */
    public int f45419k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ A.E f45420l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3398n(A.E e10, Continuation continuation) {
        super(continuation);
        this.f45420l = e10;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f45418j = obj;
        this.f45419k |= LinearLayoutManager.INVALID_OFFSET;
        return this.f45420l.emit(null, this);
    }
}
