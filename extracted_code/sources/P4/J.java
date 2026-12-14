package P4;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes.dex */
public final class J extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f12243j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ K f12244k;

    /* renamed from: l, reason: collision with root package name */
    public int f12245l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(K k10, Cj.c cVar) {
        super(cVar);
        this.f12244k = k10;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f12243j = obj;
        this.f12245l |= LinearLayoutManager.INVALID_OFFSET;
        return K.a(this.f12244k, this);
    }
}
