package com.checkout.components.interfaces.data;

import H8.b;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import gl.C3434V;
import gl.InterfaceC3432T;
import gl.a0;
import gl.j0;
import gl.l0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u0000 \u0014*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0015B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\u0005J!\u0010\b\u001a\u00020\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0004\b\b\u0010\u000bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/checkout/components/interfaces/data/PrimitiveStateFlowRepository;", "T", "", "default", "<init>", "(Ljava/lang/Object;)V", AppMeasurementSdk.ConditionalUserProperty.VALUE, "", "update", "Lkotlin/Function1;", "function", "(Lkotlin/jvm/functions/Function1;)V", "Lgl/T;", "_flow", "Lgl/T;", "Lgl/j0;", "flow", "Lgl/j0;", "getFlow", "()Lgl/j0;", "Companion", "H8/b", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public abstract class PrimitiveStateFlowRepository<T> {
    public static final int $stable = 8;
    public static final b Companion = new b();
    private final InterfaceC3432T _flow;
    private final j0 flow;

    public PrimitiveStateFlowRepository(T t9) {
        l0 c2 = a0.c(t9);
        this._flow = c2;
        this.flow = new C3434V(c2);
    }

    public final j0 getFlow() {
        return this.flow;
    }

    public final void update(T value) {
        l0 l0Var;
        InterfaceC3432T interfaceC3432T = this._flow;
        do {
            l0Var = (l0) interfaceC3432T;
        } while (!l0Var.h(l0Var.getValue(), value));
    }

    public final void update(Function1<? super T, ? extends T> function) {
        l0 l0Var;
        Object value;
        Intrinsics.d(function, "function");
        InterfaceC3432T interfaceC3432T = this._flow;
        do {
            l0Var = (l0) interfaceC3432T;
            value = l0Var.getValue();
        } while (!l0Var.h(value, function.invoke(value)));
    }
}
