package B;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: B.i0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0141i0 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public Object f1194j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f1195k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0143j0 f1196l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0141i0(C0143j0 c0143j0, Cj.c cVar) {
        super(cVar);
        this.f1196l = c0143j0;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f1195k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return C0143j0.e3(this.f1196l, this);
    }
}
