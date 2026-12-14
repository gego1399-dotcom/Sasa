package com.shakebugs.shake.internal;

import com.shakebugs.shake.internal.domain.models.Ticket;
import gl.InterfaceC3448j;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class H0 implements InterfaceC3448j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40099a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2749i0 f40100b;

    public /* synthetic */ H0(C2749i0 c2749i0, int i10) {
        this.f40099a = i10;
        this.f40100b = c2749i0;
    }

    @Override // gl.InterfaceC3448j
    public final Object emit(Object obj, Continuation continuation) {
        switch (this.f40099a) {
            case 0:
                C2749i0 c2749i0 = this.f40100b;
                c2749i0.f40647q = (List) obj;
                c2749i0.b();
                c2749i0.i();
                break;
            case 1:
                C2749i0 c2749i02 = this.f40100b;
                c2749i02.f40648r = (List) obj;
                c2749i02.b();
                break;
            case 2:
                this.f40100b.h().setValue((Ticket) obj);
                break;
            default:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                this.f40100b.g().setValue(bool);
                break;
        }
        return Unit.INSTANCE;
    }
}
