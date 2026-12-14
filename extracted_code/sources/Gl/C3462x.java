package gl;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* renamed from: gl.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3462x extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public C3463y f45671j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f45672k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C3463y f45673l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3462x(C3463y c3463y, Continuation continuation) {
        super(continuation);
        this.f45673l = c3463y;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f45672k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.f45673l.emit(null, this);
    }
}
