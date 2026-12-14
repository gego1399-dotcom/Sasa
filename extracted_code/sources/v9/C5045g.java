package v9;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Result;

/* renamed from: v9.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5045g extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f56733j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ O9.c f56734k;

    /* renamed from: l, reason: collision with root package name */
    public int f56735l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5045g(O9.c cVar, Cj.c cVar2) {
        super(cVar2);
        this.f56734k = cVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f56733j = obj;
        this.f56735l |= LinearLayoutManager.INVALID_OFFSET;
        Object a2 = this.f56734k.a(0, null, this);
        return a2 == Bj.h.getCOROUTINE_SUSPENDED() ? a2 : Result.m65boximpl(a2);
    }
}
