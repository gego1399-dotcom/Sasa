package V7;

import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes3.dex */
public final class r extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f16873j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.auth.api.signin.internal.i f16874k;

    /* renamed from: l, reason: collision with root package name */
    public int f16875l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(com.google.android.gms.auth.api.signin.internal.i iVar, Cj.c cVar) {
        super(cVar);
        this.f16874k = iVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f16873j = obj;
        this.f16875l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f16874k.r(null, this);
    }
}
