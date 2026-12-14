package A;

import Qk.AbstractC0744z;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class Y extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f87c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f88d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Y(int i10, Function1 function1) {
        super(1);
        this.f87c = i10;
        this.f88d = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f87c) {
            case 0:
                long j10 = ((q1.r) obj).f54258a;
                return new q1.r((((int) (j10 >> 32)) << 32) | (4294967295L & ((Number) this.f88d.invoke(Integer.valueOf((int) (j10 & 4294967295L)))).intValue()));
            case 1:
                long j11 = ((q1.r) obj).f54258a;
                return new q1.r((((int) (j11 >> 32)) << 32) | (4294967295L & ((Number) this.f88d.invoke(Integer.valueOf((int) (j11 & 4294967295L)))).intValue()));
            case 2:
                AbstractC0744z it = (AbstractC0744z) obj;
                Intrinsics.c(it, "it");
                return this.f88d.invoke(it).toString();
            default:
                View it2 = (View) obj;
                Intrinsics.d(it2, "it");
                this.f88d.invoke(it2);
                return Unit.INSTANCE;
        }
    }
}
