package com.fingerprintjs.android.fpjs_pro_internal;

import android.os.SystemClock;
import com.fingerprintjs.android.fpjs_pro.tools.threading.SafeWithTimeoutProContext;
import com.fingerprintjs.android.fpjs_pro_internal.AbstractC1998s0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import xj.C5218b;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro/tools/threading/SafeWithTimeoutProContext;", "", "Lcom/fingerprintjs/android/fpjs_pro_internal/s0;", "a", "(Lcom/fingerprintjs/android/fpjs_pro/tools/threading/SafeWithTimeoutProContext;)Ljava/util/List;"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes3.dex */
final class z3 extends Lambda implements Function1<SafeWithTimeoutProContext, List<? extends AbstractC1998s0>> {

    /* renamed from: d, reason: collision with root package name */
    public static int f28561d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f28562e = 1;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ A3 f28563c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z3(A3 a32) {
        super(1);
        this.f28563c = a32;
    }

    public final List<AbstractC1998s0> a(SafeWithTimeoutProContext safeWithTimeoutProContext) {
        int i10 = f28561d;
        int i11 = (i10 ^ 123) + ((i10 & 123) << 1);
        f28562e = i11 % 128;
        int i12 = i11 % 2;
        A3 a32 = this.f28563c;
        if (i12 == 0) {
            kotlin.collections.o.g();
            A3.a(a32, "android.permission.ACCESS_FINE_LOCATION");
            throw null;
        }
        C5218b g8 = kotlin.collections.o.g();
        if (A3.a(a32, "android.permission.ACCESS_FINE_LOCATION")) {
            System.identityHashCode(this);
            int i13 = W.f27822a;
            int i14 = i13 % 8260338;
            W.f27822a = i13 + 1;
            if (i14 == 0) {
                SystemClock.uptimeMillis();
            }
            g8.add(AbstractC1998s0.b.f28416a);
        }
        if (A3.a(a32, "android.permission.ACCESS_COARSE_LOCATION")) {
            int i15 = f28561d + 97;
            f28562e = i15 % 128;
            if (i15 % 2 == 0) {
                g8.add(AbstractC1998s0.a.f28415a);
                throw null;
            }
            g8.add(AbstractC1998s0.a.f28415a);
        }
        return kotlin.collections.o.a(g8);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ List<? extends AbstractC1998s0> invoke(SafeWithTimeoutProContext safeWithTimeoutProContext) {
        f28561d = (f28562e + 91) % 128;
        List<AbstractC1998s0> a2 = a(safeWithTimeoutProContext);
        f28561d = (f28562e + 103) % 128;
        return a2;
    }
}
