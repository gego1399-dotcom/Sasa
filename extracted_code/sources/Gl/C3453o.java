package gl;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* renamed from: gl.o, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3453o extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f45642j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ G4.a f45643k;

    /* renamed from: l, reason: collision with root package name */
    public int f45644l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3453o(G4.a aVar, Continuation continuation) {
        super(continuation);
        this.f45643k = aVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f45642j = obj;
        this.f45644l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f45643k.emit(null, this);
    }
}
