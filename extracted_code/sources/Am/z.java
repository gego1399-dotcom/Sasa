package am;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes4.dex */
public final class z extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f20164j;

    /* renamed from: k, reason: collision with root package name */
    public int f20165k;

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f20164j = obj;
        this.f20165k |= LinearLayoutManager.INVALID_OFFSET;
        return Mj.a.I(null, null, null, this);
    }
}
