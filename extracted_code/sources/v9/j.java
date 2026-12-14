package v9;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes3.dex */
public final class j extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f56742j;

    /* renamed from: k, reason: collision with root package name */
    public int f56743k;

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f56742j = obj;
        this.f56743k |= LinearLayoutManager.INVALID_OFFSET;
        return com.bumptech.glide.d.k(null, null, this);
    }
}
