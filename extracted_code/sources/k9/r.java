package k9;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class r extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f50629j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ j f50630k;

    /* renamed from: l, reason: collision with root package name */
    public int f50631l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(j jVar, Continuation continuation) {
        super(continuation);
        this.f50630k = jVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f50629j = obj;
        this.f50631l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f50630k.h(this);
    }
}
