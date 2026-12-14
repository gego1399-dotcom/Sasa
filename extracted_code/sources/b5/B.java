package B5;

import com.braze.Braze;
import com.braze.configuration.BrazeConfig;
import com.braze.configuration.RuntimeAppConfigurationProvider;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class B implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1487a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BrazeConfig f1488b;

    public /* synthetic */ B(BrazeConfig brazeConfig, int i10) {
        this.f1487a = i10;
        this.f1488b = brazeConfig;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String applyPendingRuntimeConfiguration$lambda$187$lambda$186;
        String configure$lambda$15;
        String configuration$lambda$0;
        switch (this.f1487a) {
            case 0:
                applyPendingRuntimeConfiguration$lambda$187$lambda$186 = Braze.applyPendingRuntimeConfiguration$lambda$187$lambda$186(this.f1488b);
                return applyPendingRuntimeConfiguration$lambda$187$lambda$186;
            case 1:
                configure$lambda$15 = Braze.Companion.configure$lambda$15(this.f1488b);
                return configure$lambda$15;
            default:
                configuration$lambda$0 = RuntimeAppConfigurationProvider.setConfiguration$lambda$0(this.f1488b);
                return configuration$lambda$0;
        }
    }
}
