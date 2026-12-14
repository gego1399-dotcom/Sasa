package B;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: B.h0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0139h0 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public Object f1191j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f1192k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0143j0 f1193l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0139h0(C0143j0 c0143j0, Cj.c cVar) {
        super(cVar);
        this.f1193l = c0143j0;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f1192k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return C0143j0.d3(this.f1193l, this);
    }
}
