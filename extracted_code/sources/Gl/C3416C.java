package gl;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* renamed from: gl.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3416C extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f45528j;

    /* renamed from: k, reason: collision with root package name */
    public int f45529k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ gi.u f45530l;
    public S4.k m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3416C(gi.u uVar, Continuation continuation) {
        super(continuation);
        this.f45530l = uVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f45528j = obj;
        this.f45529k |= LinearLayoutManager.INVALID_OFFSET;
        return this.f45530l.collect(null, this);
    }
}
