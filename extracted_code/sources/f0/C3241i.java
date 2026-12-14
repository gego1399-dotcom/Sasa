package f0;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: f0.i, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3241i extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public C3245m f44349j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f44350k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C3245m f44351l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3241i(C3245m c3245m, Cj.c cVar) {
        super(cVar);
        this.f44351l = c3245m;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f44350k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f44351l.b(null, null, null, this);
    }
}
