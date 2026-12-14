package com.fingerprintjs.android.fpjs_pro_internal;

import android.hardware.Sensor;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

@Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0002\u001a\u0006*\u00028\u00018\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T1", "T2", "call", "()Ljava/lang/Object;"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class E2<V> implements Callable {

    /* renamed from: c, reason: collision with root package name */
    public static int f27107c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static int f27108d = 1;

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ H2 f27109a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Sensor f27110b;

    @Override // java.util.concurrent.Callable
    public final List<? extends List<? extends Float>> call() {
        int i10 = f27108d;
        f27107c = (((i10 | 1) << 1) - (i10 ^ 1)) % 128;
        H2 h22 = this.f27109a;
        if (!H2.b(h22).f28029e) {
            List<? extends List<? extends Float>> emptyList = CollectionsKt.emptyList();
            int i11 = f27107c;
            int i12 = ((i11 | 15) << 1) - (i11 ^ 15);
            f27108d = i12 % 128;
            if (i12 % 2 != 0) {
                return emptyList;
            }
            throw null;
        }
        int i13 = f27107c + 123;
        f27108d = i13 % 128;
        if (i13 % 2 != 0) {
            H2 h23 = this.f27109a;
            return H2.c(h23, this.f27110b, H2.b(h23).f28031g, H2.b(h22).f28030f, H2.b(h22).f28032h);
        }
        H2 h24 = this.f27109a;
        int i14 = 73 / 0;
        return H2.c(h24, this.f27110b, H2.b(h24).f28031g, H2.b(h22).f28030f, H2.b(h22).f28032h);
    }
}
