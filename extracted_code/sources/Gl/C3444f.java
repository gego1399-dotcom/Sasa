package gl;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* renamed from: gl.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3444f extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f45606j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C3445g f45607k;

    /* renamed from: l, reason: collision with root package name */
    public int f45608l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3444f(C3445g c3445g, Continuation continuation) {
        super(continuation);
        this.f45607k = c3445g;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f45606j = obj;
        this.f45608l |= LinearLayoutManager.INVALID_OFFSET;
        return this.f45607k.emit(null, this);
    }
}
