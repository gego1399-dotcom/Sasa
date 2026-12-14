package k6;

import com.braze.ui.actions.brazeactions.BrazeActionParser;
import com.braze.ui.actions.brazeactions.steps.SetEmailSubscriptionStep;
import com.braze.ui.actions.brazeactions.steps.SetPushNotificationSubscriptionStep;
import com.braze.ui.actions.brazeactions.steps.StepData;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: k6.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4021b implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50541a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ StepData f50542b;

    public /* synthetic */ C4021b(int i10, StepData stepData) {
        this.f50541a = i10;
        this.f50542b = stepData;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String parse$lambda$6;
        String run$lambda$1;
        String run$lambda$12;
        List args_delegate$lambda$0;
        Object firstArg_delegate$lambda$1;
        Object secondArg_delegate$lambda$2;
        switch (this.f50541a) {
            case 0:
                parse$lambda$6 = BrazeActionParser.parse$lambda$6(this.f50542b);
                return parse$lambda$6;
            case 1:
                run$lambda$1 = SetEmailSubscriptionStep.run$lambda$1(this.f50542b);
                return run$lambda$1;
            case 2:
                run$lambda$12 = SetPushNotificationSubscriptionStep.run$lambda$1(this.f50542b);
                return run$lambda$12;
            case 3:
                args_delegate$lambda$0 = StepData.args_delegate$lambda$0(this.f50542b);
                return args_delegate$lambda$0;
            case 4:
                firstArg_delegate$lambda$1 = StepData.firstArg_delegate$lambda$1(this.f50542b);
                return firstArg_delegate$lambda$1;
            default:
                secondArg_delegate$lambda$2 = StepData.secondArg_delegate$lambda$2(this.f50542b);
                return secondArg_delegate$lambda$2;
        }
    }
}
