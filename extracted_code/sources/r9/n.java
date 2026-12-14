package R9;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class n extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f13888j;

    /* renamed from: k, reason: collision with root package name */
    public int f13889k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ o f13890l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o oVar, Continuation continuation) {
        super(continuation);
        this.f13890l = oVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f13888j = obj;
        this.f13889k |= LinearLayoutManager.INVALID_OFFSET;
        return this.f13890l.emit(null, this);
    }
}
