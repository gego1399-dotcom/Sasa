package h0;

import gl.InterfaceC3448j;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class L0 implements InterfaceC3448j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45738a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3495l0 f45739b;

    public /* synthetic */ L0(C3495l0 c3495l0, int i10) {
        this.f45738a = i10;
        this.f45739b = c3495l0;
    }

    @Override // gl.InterfaceC3448j
    public final Object emit(Object obj, Continuation continuation) {
        switch (this.f45738a) {
            case 0:
                this.f45739b.setValue(obj);
                break;
            case 1:
                this.f45739b.setValue(obj);
                break;
            case 2:
                this.f45739b.setValue(obj);
                break;
            default:
                this.f45739b.setValue(obj);
                break;
        }
        return Unit.INSTANCE;
    }
}
