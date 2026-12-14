package v9;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Result;

/* loaded from: classes3.dex */
public final class s extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f56768j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ yl.k f56769k;

    /* renamed from: l, reason: collision with root package name */
    public int f56770l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(yl.k kVar, Cj.c cVar) {
        super(cVar);
        this.f56769k = kVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f56768j = obj;
        this.f56770l |= LinearLayoutManager.INVALID_OFFSET;
        Object b7 = this.f56769k.b(null, this);
        return b7 == Bj.h.getCOROUTINE_SUSPENDED() ? b7 : Result.m65boximpl(b7);
    }
}
