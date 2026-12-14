package a0;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: a0.T, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1065T extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f19474j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C1067V f19475k;

    /* renamed from: l, reason: collision with root package name */
    public int f19476l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1065T(C1067V c1067v, Cj.c cVar) {
        super(cVar);
        this.f19475k = c1067v;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f19474j = obj;
        this.f19476l |= LinearLayoutManager.INVALID_OFFSET;
        return C1067V.b(this.f19475k, this);
    }
}
