package Rk;

import Qk.e0;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class r extends s {
    public r() {
        super(GrsBaseInfo.CountryCodeSource.UNKNOWN, 2);
    }

    @Override // Rk.s
    public final s a(e0 nextType) {
        Intrinsics.d(nextType, "nextType");
        s b7 = s.b(nextType);
        return b7 == s.f14610b ? this : b7;
    }
}
