package Ki;

import Fi.C0382g;
import S4.j;
import gl.InterfaceC3447i;
import gl.InterfaceC3448j;
import java.nio.charset.Charset;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class f implements InterfaceC3447i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f9256a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0382g f9257b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Charset f9258c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Qi.a f9259d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f9260e;

    public f(j jVar, C0382g c0382g, Charset charset, Qi.a aVar, Object obj) {
        this.f9256a = jVar;
        this.f9257b = c0382g;
        this.f9258c = charset;
        this.f9259d = aVar;
        this.f9260e = obj;
    }

    @Override // gl.InterfaceC3447i
    public final Object collect(InterfaceC3448j interfaceC3448j, Continuation continuation) {
        Object collect = this.f9256a.collect(new e(interfaceC3448j, this.f9257b, this.f9258c, this.f9259d, this.f9260e), continuation);
        return collect == Bj.h.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
    }
}
