package v9;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Result;

/* loaded from: classes3.dex */
public final class l extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f56746j;

    /* renamed from: k, reason: collision with root package name */
    public int f56747k;

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f56746j = obj;
        this.f56747k |= LinearLayoutManager.INVALID_OFFSET;
        Object A9 = Cm.l.A(null, this);
        return A9 == Bj.h.getCOROUTINE_SUSPENDED() ? A9 : Result.m65boximpl(A9);
    }
}
