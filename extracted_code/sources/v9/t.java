package v9;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Result;

/* loaded from: classes3.dex */
public final class t extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f56771j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ yl.k f56772k;

    /* renamed from: l, reason: collision with root package name */
    public int f56773l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(yl.k kVar, Cj.c cVar) {
        super(cVar);
        this.f56772k = kVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f56771j = obj;
        this.f56773l |= LinearLayoutManager.INVALID_OFFSET;
        Object e10 = this.f56772k.e(null, null, this);
        return e10 == Bj.h.getCOROUTINE_SUSPENDED() ? e10 : Result.m65boximpl(e10);
    }
}
