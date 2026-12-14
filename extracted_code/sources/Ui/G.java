package ui;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes4.dex */
public final class G extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f55859j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ H f55860k;

    /* renamed from: l, reason: collision with root package name */
    public int f55861l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(H h6, Cj.c cVar) {
        super(cVar);
        this.f55860k = h6;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f55859j = obj;
        this.f55861l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f55860k.a(null, this);
    }
}
