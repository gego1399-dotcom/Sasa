package M5;

import com.braze.events.BrazeUserChangeEvent;
import com.braze.ui.inappmessage.BrazeInAppMessageManager;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class o implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10182a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BrazeUserChangeEvent f10183b;

    public /* synthetic */ o(BrazeUserChangeEvent brazeUserChangeEvent, int i10) {
        this.f10182a = i10;
        this.f10183b = brazeUserChangeEvent;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String createBrazeUserChangeEventSubscriber$lambda$57$lambda$54;
        switch (this.f10182a) {
            case 0:
                return com.braze.managers.j.a(this.f10183b);
            case 1:
                return com.braze.managers.j.b(this.f10183b);
            default:
                createBrazeUserChangeEventSubscriber$lambda$57$lambda$54 = BrazeInAppMessageManager.createBrazeUserChangeEventSubscriber$lambda$57$lambda$54(this.f10183b);
                return createBrazeUserChangeEventSubscriber$lambda$57$lambda$54;
        }
    }
}
