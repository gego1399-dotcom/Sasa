package com.fingerprintjs.android.fpjs_pro_internal;

import android.hardware.Sensor;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

@Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0002\u001a\u0006*\u00028\u00008\u0000\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T1", "T2", "call", "()Ljava/lang/Object;"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class F2<V> implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ H2 f27147a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Sensor f27148b;

    @Override // java.util.concurrent.Callable
    public final List<? extends List<? extends Float>> call() {
        H2 h22 = this.f27147a;
        if (!H2.b(h22).f28025a) {
            return CollectionsKt.emptyList();
        }
        H2 h23 = this.f27147a;
        return H2.c(h23, this.f27148b, H2.b(h23).f28027c, H2.b(h22).f28026b, H2.b(h22).f28028d);
    }
}
