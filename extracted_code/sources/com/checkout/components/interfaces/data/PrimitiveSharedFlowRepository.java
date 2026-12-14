package com.checkout.components.interfaces.data;

import Bj.h;
import H8.a;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import gl.C3433U;
import gl.C3438Z;
import gl.InterfaceC3431S;
import gl.InterfaceC3435W;
import gl.a0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u0000 \u0017*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0018B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000H\u0086@¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/checkout/components/interfaces/data/PrimitiveSharedFlowRepository;", "T", "", "", "replay", "extraBufferCapacity", "<init>", "(II)V", AppMeasurementSdk.ConditionalUserProperty.VALUE, "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "tryEmit", "(Ljava/lang/Object;)Z", "Lgl/S;", "_flow", "Lgl/S;", "Lgl/W;", "flow", "Lgl/W;", "getFlow", "()Lgl/W;", "Companion", "H8/a", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public abstract class PrimitiveSharedFlowRepository<T> {
    public static final int $stable = 8;
    public static final a Companion = new a();
    private final InterfaceC3431S _flow;
    private final InterfaceC3435W flow;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PrimitiveSharedFlowRepository() {
        /*
            r3 = this;
            r0 = 3
            r1 = 0
            r2 = 0
            r3.<init>(r2, r2, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.checkout.components.interfaces.data.PrimitiveSharedFlowRepository.<init>():void");
    }

    public final Object emit(T t9, Continuation<? super Unit> continuation) {
        Object emit = this._flow.emit(t9, continuation);
        return emit == h.getCOROUTINE_SUSPENDED() ? emit : Unit.INSTANCE;
    }

    public final InterfaceC3435W getFlow() {
        return this.flow;
    }

    public final boolean tryEmit(T value) {
        return this._flow.b(value);
    }

    public PrimitiveSharedFlowRepository(int i10, int i11) {
        C3438Z b7 = a0.b(i10, i11, null, 4);
        this._flow = b7;
        this.flow = new C3433U(b7);
    }

    public /* synthetic */ PrimitiveSharedFlowRepository(int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? 1 : i11);
    }
}
