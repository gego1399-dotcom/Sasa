package O7;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class e extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f11180j;

    /* renamed from: k, reason: collision with root package name */
    public int f11181k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ N7.b f11182l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(N7.b bVar, Continuation continuation) {
        super(continuation);
        this.f11182l = bVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f11180j = obj;
        this.f11181k |= LinearLayoutManager.INVALID_OFFSET;
        return this.f11182l.emit(null, this);
    }
}
