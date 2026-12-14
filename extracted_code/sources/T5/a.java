package T5;

import android.os.Bundle;
import com.braze.models.push.BrazeNotificationPayload;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class a implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15656a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f15657b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Bundle f15658c;

    public /* synthetic */ a(int i10, Bundle bundle, String str) {
        this.f15656a = i10;
        this.f15657b = str;
        this.f15658c = bundle;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String parseObjectAsInteger$lambda$5;
        String parseStringAsLong$lambda$7;
        String parseStringAsColorInt$lambda$13;
        String parseLong$lambda$10;
        String parseString$lambda$11;
        String parseStringAsBoolean$lambda$9;
        String parseNonBlankString$lambda$14;
        String parseStringAsInteger$lambda$3;
        switch (this.f15656a) {
            case 0:
                parseObjectAsInteger$lambda$5 = BrazeNotificationPayload.Companion.parseObjectAsInteger$lambda$5(this.f15657b, this.f15658c);
                return parseObjectAsInteger$lambda$5;
            case 1:
                parseStringAsLong$lambda$7 = BrazeNotificationPayload.Companion.parseStringAsLong$lambda$7(this.f15657b, this.f15658c);
                return parseStringAsLong$lambda$7;
            case 2:
                parseStringAsColorInt$lambda$13 = BrazeNotificationPayload.Companion.parseStringAsColorInt$lambda$13(this.f15657b, this.f15658c);
                return parseStringAsColorInt$lambda$13;
            case 3:
                parseLong$lambda$10 = BrazeNotificationPayload.Companion.parseLong$lambda$10(this.f15657b, this.f15658c);
                return parseLong$lambda$10;
            case 4:
                parseString$lambda$11 = BrazeNotificationPayload.Companion.parseString$lambda$11(this.f15657b, this.f15658c);
                return parseString$lambda$11;
            case 5:
                parseStringAsBoolean$lambda$9 = BrazeNotificationPayload.Companion.parseStringAsBoolean$lambda$9(this.f15657b, this.f15658c);
                return parseStringAsBoolean$lambda$9;
            case 6:
                parseNonBlankString$lambda$14 = BrazeNotificationPayload.Companion.parseNonBlankString$lambda$14(this.f15657b, this.f15658c);
                return parseNonBlankString$lambda$14;
            default:
                parseStringAsInteger$lambda$3 = BrazeNotificationPayload.Companion.parseStringAsInteger$lambda$3(this.f15657b, this.f15658c);
                return parseStringAsInteger$lambda$3;
        }
    }
}
