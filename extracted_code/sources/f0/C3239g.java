package f0;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: f0.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3239g extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public C3245m f44344j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f44345k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C3245m f44346l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3239g(C3245m c3245m, Cj.c cVar) {
        super(cVar);
        this.f44346l = c3245m;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f44345k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f44346l.a(null, null, this);
    }
}
