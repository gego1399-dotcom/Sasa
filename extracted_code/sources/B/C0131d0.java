package B;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: B.d0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0131d0 extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f1162j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C0143j0 f1163k;

    /* renamed from: l, reason: collision with root package name */
    public int f1164l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0131d0(C0143j0 c0143j0, Cj.c cVar) {
        super(cVar);
        this.f1163k = c0143j0;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f1162j = obj;
        this.f1164l |= LinearLayoutManager.INVALID_OFFSET;
        return C0143j0.c3(this.f1163k, this);
    }
}
