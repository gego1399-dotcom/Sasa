package S0;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class V extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ X f14715c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f14716d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V(X x10, long j10) {
        super(0);
        this.f14715c = x10;
        this.f14716d = j10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        T N02 = this.f14715c.f14720f.a().N0();
        Intrinsics.checkNotNull(N02);
        N02.L(this.f14716d);
        return Unit.INSTANCE;
    }
}
