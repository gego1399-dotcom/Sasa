package gl;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* renamed from: gl.G, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3420G extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public C3421H f45536j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f45537k;

    /* renamed from: l, reason: collision with root package name */
    public int f45538l;
    public final /* synthetic */ C3421H m;
    public Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3420G(C3421H c3421h, Continuation continuation) {
        super(continuation);
        this.m = c3421h;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f45537k = obj;
        this.f45538l |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.emit(null, this);
    }
}
