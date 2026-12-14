package v9;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Result;

/* renamed from: v9.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5041c extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f56726j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ yl.k f56727k;

    /* renamed from: l, reason: collision with root package name */
    public int f56728l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5041c(yl.k kVar, Cj.c cVar) {
        super(cVar);
        this.f56727k = kVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f56726j = obj;
        this.f56728l |= LinearLayoutManager.INVALID_OFFSET;
        Object c2 = this.f56727k.c(null, null, null, null, this);
        return c2 == Bj.h.getCOROUTINE_SUSPENDED() ? c2 : Result.m65boximpl(c2);
    }
}
