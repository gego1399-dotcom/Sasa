package v9;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Result;

/* loaded from: classes3.dex */
public final class w extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f56780j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ O9.p f56781k;

    /* renamed from: l, reason: collision with root package name */
    public int f56782l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(O9.p pVar, Cj.c cVar) {
        super(cVar);
        this.f56781k = pVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f56780j = obj;
        this.f56782l |= LinearLayoutManager.INVALID_OFFSET;
        Object b7 = this.f56781k.b(null, null, this);
        return b7 == Bj.h.getCOROUTINE_SUSPENDED() ? b7 : Result.m65boximpl(b7);
    }
}
