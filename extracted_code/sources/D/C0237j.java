package D;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: D.j, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0237j extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public long f2945j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f2946k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0240m f2947l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0237j(C0240m c0240m, Cj.c cVar) {
        super(cVar);
        this.f2947l = c0240m;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f2946k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f2947l.b(0L, null, this);
    }
}
