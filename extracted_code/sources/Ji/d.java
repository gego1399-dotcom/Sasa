package Ji;

import Bj.h;
import S4.j;
import gl.InterfaceC3447i;
import gl.InterfaceC3448j;
import io.ktor.utils.io.InterfaceC3796t;
import java.nio.charset.Charset;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class d implements InterfaceC3447i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8539a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f8540b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Charset f8541c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Qi.a f8542d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3796t f8543e;

    public /* synthetic */ d(j jVar, Charset charset, Qi.a aVar, InterfaceC3796t interfaceC3796t, int i10) {
        this.f8539a = i10;
        this.f8540b = jVar;
        this.f8541c = charset;
        this.f8542d = aVar;
        this.f8543e = interfaceC3796t;
    }

    @Override // gl.InterfaceC3447i
    public final Object collect(InterfaceC3448j interfaceC3448j, Continuation continuation) {
        switch (this.f8539a) {
            case 0:
                Object collect = this.f8540b.collect(new c(interfaceC3448j, this.f8541c, this.f8542d, this.f8543e, 0), continuation);
                if (collect != h.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                Object collect2 = this.f8540b.collect(new c(interfaceC3448j, this.f8541c, this.f8542d, this.f8543e, 1), continuation);
                if (collect2 != h.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
