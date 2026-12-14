package gl;

import androidx.recyclerview.widget.LinearLayoutManager;
import dl.InterfaceC3061p0;
import kotlin.coroutines.Continuation;

/* renamed from: gl.Y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3437Y extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public C3438Z f45571j;

    /* renamed from: k, reason: collision with root package name */
    public InterfaceC3448j f45572k;

    /* renamed from: l, reason: collision with root package name */
    public b0 f45573l;
    public InterfaceC3061p0 m;
    public /* synthetic */ Object n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C3438Z f45574o;

    /* renamed from: p, reason: collision with root package name */
    public int f45575p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3437Y(C3438Z c3438z, Continuation continuation) {
        super(continuation);
        this.f45574o = c3438z;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.f45575p |= LinearLayoutManager.INVALID_OFFSET;
        return C3438Z.j(this.f45574o, null, this);
    }
}
