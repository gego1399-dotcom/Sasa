package i4;

import He.C0436q;
import androidx.room.H;
import gl.C3415B;
import gl.InterfaceC3447i;
import gl.InterfaceC3448j;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* renamed from: i4.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3691j implements InterfaceC3447i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3447i f46891a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H f46892b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0436q f46893c;

    public C3691j(InterfaceC3447i interfaceC3447i, H h6, C0436q c0436q) {
        this.f46891a = interfaceC3447i;
        this.f46892b = h6;
        this.f46893c = c0436q;
    }

    @Override // gl.InterfaceC3447i
    public final Object collect(InterfaceC3448j interfaceC3448j, Continuation continuation) {
        Object collect = this.f46891a.collect(new C3415B(interfaceC3448j, this.f46892b, this.f46893c), continuation);
        return collect == Bj.h.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
    }
}
