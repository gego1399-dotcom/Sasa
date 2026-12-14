package g6;

import com.braze.triggers.managers.h;
import com.braze.ui.inappmessage.BrazeInAppMessageManager;
import kotlin.jvm.functions.Function0;

/* renamed from: g6.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C3357d implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45216a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f45217b;

    public /* synthetic */ C3357d(String str, int i10) {
        this.f45216a = i10;
        this.f45217b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String createBrazeUserChangeEventSubscriber$lambda$57$lambda$55;
        switch (this.f45216a) {
            case 0:
                return com.braze.triggers.managers.f.a(this.f45217b);
            case 1:
                return h.c(this.f45217b);
            case 2:
                return com.braze.triggers.utils.c.a(this.f45217b);
            default:
                createBrazeUserChangeEventSubscriber$lambda$57$lambda$55 = BrazeInAppMessageManager.createBrazeUserChangeEventSubscriber$lambda$57$lambda$55(this.f45217b);
                return createBrazeUserChangeEventSubscriber$lambda$57$lambda$55;
        }
    }
}
