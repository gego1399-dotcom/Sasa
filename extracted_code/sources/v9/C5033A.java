package v9;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* renamed from: v9.A, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5033A extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f56688j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ O9.q f56689k;

    /* renamed from: l, reason: collision with root package name */
    public int f56690l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5033A(O9.q qVar, Continuation continuation) {
        super(continuation);
        this.f56689k = qVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f56688j = obj;
        this.f56690l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f56689k.a(null, this);
    }
}
