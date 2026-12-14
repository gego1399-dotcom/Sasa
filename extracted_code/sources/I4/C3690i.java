package i4;

import androidx.recyclerview.widget.LinearLayoutManager;
import gl.C3415B;
import gl.InterfaceC3448j;
import kotlin.coroutines.Continuation;

/* renamed from: i4.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3690i extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f46888j;

    /* renamed from: k, reason: collision with root package name */
    public int f46889k;

    /* renamed from: l, reason: collision with root package name */
    public InterfaceC3448j f46890l;
    public final /* synthetic */ C3415B m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3690i(C3415B c3415b, Continuation continuation) {
        super(continuation);
        this.m = c3415b;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.f46888j = obj;
        this.f46889k |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.emit(null, this);
    }
}
