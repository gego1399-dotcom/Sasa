package Gi;

import androidx.recyclerview.widget.LinearLayoutManager;
import io.ktor.utils.io.C3790m;
import io.ktor.utils.io.S;

/* loaded from: classes4.dex */
public final class k extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public Object f5769j;

    /* renamed from: k, reason: collision with root package name */
    public S f5770k;

    /* renamed from: l, reason: collision with root package name */
    public C3790m f5771l;
    public long m;
    public /* synthetic */ Object n;

    /* renamed from: o, reason: collision with root package name */
    public int f5772o;

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.f5772o |= LinearLayoutManager.INVALID_OFFSET;
        return n.a(null, null, null, null, 0L, this);
    }
}
