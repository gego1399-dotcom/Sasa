package b2;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* renamed from: b2.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1453p extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f22782j;

    /* renamed from: k, reason: collision with root package name */
    public int f22783k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ G4.a f22784l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1453p(G4.a aVar, Continuation continuation) {
        super(continuation);
        this.f22784l = aVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f22782j = obj;
        this.f22783k |= LinearLayoutManager.INVALID_OFFSET;
        return this.f22784l.emit(null, this);
    }
}
