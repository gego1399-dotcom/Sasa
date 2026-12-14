package v9;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Result;

/* renamed from: v9.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5044f extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f56730j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ yl.k f56731k;

    /* renamed from: l, reason: collision with root package name */
    public int f56732l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5044f(yl.k kVar, Cj.c cVar) {
        super(cVar);
        this.f56731k = kVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f56730j = obj;
        this.f56732l |= LinearLayoutManager.INVALID_OFFSET;
        Object d7 = this.f56731k.d(null, null, this);
        return d7 == Bj.h.getCOROUTINE_SUSPENDED() ? d7 : Result.m65boximpl(d7);
    }
}
