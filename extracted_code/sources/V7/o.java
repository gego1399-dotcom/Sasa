package V7;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class o extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public String f16862j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f16863k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.auth.api.signin.internal.i f16864l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(com.google.android.gms.auth.api.signin.internal.i iVar, Continuation continuation) {
        super(continuation);
        this.f16864l = iVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f16863k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f16864l.handleSubmissionCallbacks(null, this);
    }
}
