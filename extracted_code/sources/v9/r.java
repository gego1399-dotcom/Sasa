package v9;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Result;

/* loaded from: classes3.dex */
public final class r extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f56765j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ yl.k f56766k;

    /* renamed from: l, reason: collision with root package name */
    public int f56767l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(yl.k kVar, Cj.c cVar) {
        super(cVar);
        this.f56766k = kVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f56765j = obj;
        this.f56767l |= LinearLayoutManager.INVALID_OFFSET;
        Object a2 = this.f56766k.a(null, this);
        return a2 == Bj.h.getCOROUTINE_SUSPENDED() ? a2 : Result.m65boximpl(a2);
    }
}
