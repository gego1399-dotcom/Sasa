package gl;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.Continuation;

/* renamed from: gl.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3458t extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f45658j;

    /* renamed from: k, reason: collision with root package name */
    public int f45659k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ gi.u f45660l;
    public gi.u m;
    public InterfaceC3448j n;

    /* renamed from: o, reason: collision with root package name */
    public hl.w f45661o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3458t(gi.u uVar, Continuation continuation) {
        super(continuation);
        this.f45660l = uVar;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f45658j = obj;
        this.f45659k |= LinearLayoutManager.INVALID_OFFSET;
        return this.f45660l.collect(null, this);
    }
}
