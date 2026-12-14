package h0;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: h0.k0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3493k0 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public U.l f45833j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f45834k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C3495l0 f45835l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3493k0(C3495l0 c3495l0, Cj.c cVar) {
        super(cVar);
        this.f45835l = c3495l0;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f45834k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f45835l.c(null, this);
    }
}
