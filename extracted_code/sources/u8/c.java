package U8;

import Bj.h;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Result;

/* loaded from: classes3.dex */
public final class c extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public String f16173j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f16174k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ d f16175l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, Cj.c cVar) {
        super(cVar);
        this.f16175l = dVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f16174k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        Object a2 = this.f16175l.a(null, this);
        return a2 == h.getCOROUTINE_SUSPENDED() ? a2 : Result.m65boximpl(a2);
    }
}
