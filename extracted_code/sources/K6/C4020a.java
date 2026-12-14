package k6;

import com.braze.ui.actions.brazeactions.BrazeActionParser;
import com.braze.ui.actions.brazeactions.steps.StepData;
import kotlin.jvm.functions.Function0;

/* renamed from: k6.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4020a implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50538a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BrazeActionParser.ActionType f50539b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ StepData f50540c;

    public /* synthetic */ C4020a(BrazeActionParser.ActionType actionType, StepData stepData, int i10) {
        this.f50538a = i10;
        this.f50539b = actionType;
        this.f50540c = stepData;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String actionType$lambda$9;
        String parse$lambda$5;
        switch (this.f50538a) {
            case 0:
                actionType$lambda$9 = BrazeActionParser.getActionType$lambda$9(this.f50539b, this.f50540c);
                return actionType$lambda$9;
            default:
                parse$lambda$5 = BrazeActionParser.parse$lambda$5(this.f50539b, this.f50540c);
                return parse$lambda$5;
        }
    }
}
