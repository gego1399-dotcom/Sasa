package f0;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* renamed from: f0.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3237e extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public androidx.compose.material3.internal.c f44338j;

    /* renamed from: k, reason: collision with root package name */
    public Object f44339k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f44340l;
    public final /* synthetic */ androidx.compose.material3.internal.c m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3237e(androidx.compose.material3.internal.c cVar, Continuation continuation) {
        super(continuation);
        this.m = cVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f44340l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.emit(null, this);
    }
}
