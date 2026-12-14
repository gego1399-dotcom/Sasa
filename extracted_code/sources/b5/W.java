package B5;

import com.braze.BrazeUser;
import com.braze.managers.y0;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class W implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1533a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f1534b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f1535c;

    public /* synthetic */ W(int i10, long j10, String str) {
        this.f1533a = i10;
        this.f1534b = str;
        this.f1535c = j10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String customUserAttributeToSecondsFromEpoch$lambda$57;
        switch (this.f1533a) {
            case 0:
                customUserAttributeToSecondsFromEpoch$lambda$57 = BrazeUser.setCustomUserAttributeToSecondsFromEpoch$lambda$57(this.f1534b, this.f1535c);
                return customUserAttributeToSecondsFromEpoch$lambda$57;
            default:
                return y0.b(this.f1534b, this.f1535c);
        }
    }
}
