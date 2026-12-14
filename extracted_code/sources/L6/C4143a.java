package l6;

import com.braze.ui.actions.brazeactions.steps.StepData;
import kotlin.jvm.functions.Function0;

/* renamed from: l6.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4143a implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51283a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f51284b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ StepData f51285c;

    public /* synthetic */ C4143a(int i10, StepData stepData, int i11) {
        this.f51283a = i11;
        this.f51284b = i10;
        this.f51285c = stepData;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String isArgString$lambda$5;
        String isArgOptionalJsonObject$lambda$6;
        String isArgCountInBounds$lambda$3;
        switch (this.f51283a) {
            case 0:
                isArgString$lambda$5 = StepData.isArgString$lambda$5(this.f51284b, this.f51285c);
                return isArgString$lambda$5;
            case 1:
                isArgOptionalJsonObject$lambda$6 = StepData.isArgOptionalJsonObject$lambda$6(this.f51284b, this.f51285c);
                return isArgOptionalJsonObject$lambda$6;
            default:
                isArgCountInBounds$lambda$3 = StepData.isArgCountInBounds$lambda$3(this.f51284b, this.f51285c);
                return isArgCountInBounds$lambda$3;
        }
    }
}
