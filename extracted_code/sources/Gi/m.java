package Gi;

import androidx.recyclerview.widget.LinearLayoutManager;
import ql.C4673a;

/* loaded from: classes4.dex */
public final class m extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public C4673a f5776j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f5777k;

    /* renamed from: l, reason: collision with root package name */
    public int f5778l;

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f5777k = obj;
        this.f5778l |= LinearLayoutManager.INVALID_OFFSET;
        return n.d(null, null, this);
    }
}
