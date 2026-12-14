package gl;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* renamed from: gl.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3464z extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f45676j;

    /* renamed from: k, reason: collision with root package name */
    public int f45677k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ gi.u f45678l;
    public gi.u m;
    public InterfaceC3448j n;

    /* renamed from: o, reason: collision with root package name */
    public Throwable f45679o;

    /* renamed from: p, reason: collision with root package name */
    public long f45680p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3464z(gi.u uVar, Continuation continuation) {
        super(continuation);
        this.f45678l = uVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f45676j = obj;
        this.f45677k |= LinearLayoutManager.INVALID_OFFSET;
        return this.f45678l.collect(null, this);
    }
}
