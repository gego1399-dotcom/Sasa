package N7;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class a extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f10571j;

    /* renamed from: k, reason: collision with root package name */
    public int f10572k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ b f10573l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, Continuation continuation) {
        super(continuation);
        this.f10573l = bVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f10571j = obj;
        this.f10572k |= LinearLayoutManager.INVALID_OFFSET;
        return this.f10573l.emit(null, this);
    }
}
