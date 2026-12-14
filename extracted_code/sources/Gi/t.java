package gi;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class t extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f45440j;

    /* renamed from: k, reason: collision with root package name */
    public int f45441k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ S4.k f45442l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(S4.k kVar, Continuation continuation) {
        super(continuation);
        this.f45442l = kVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f45440j = obj;
        this.f45441k |= LinearLayoutManager.INVALID_OFFSET;
        return this.f45442l.emit(null, this);
    }
}
