package gl;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* renamed from: gl.K, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3424K extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public C3421H f45548j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f45549k;

    /* renamed from: l, reason: collision with root package name */
    public int f45550l;
    public final /* synthetic */ C3421H m;
    public Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3424K(C3421H c3421h, Continuation continuation) {
        super(continuation);
        this.m = c3421h;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f45549k = obj;
        this.f45550l |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.emit(null, this);
    }
}
