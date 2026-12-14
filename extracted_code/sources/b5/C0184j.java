package B5;

import com.braze.Braze;
import com.braze.models.outgoing.BrazeProperties;
import kotlin.jvm.functions.Function0;

/* renamed from: B5.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0184j implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1572a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f1573b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BrazeProperties f1574c;

    public /* synthetic */ C0184j(String str, BrazeProperties brazeProperties, int i10) {
        this.f1572a = i10;
        this.f1573b = str;
        this.f1574c = brazeProperties;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String logCustomEvent$lambda$50$lambda$45;
        String logCustomEvent$lambda$50$lambda$48;
        switch (this.f1572a) {
            case 0:
                logCustomEvent$lambda$50$lambda$45 = Braze.logCustomEvent$lambda$50$lambda$45(this.f1573b, this.f1574c);
                return logCustomEvent$lambda$50$lambda$45;
            case 1:
                logCustomEvent$lambda$50$lambda$48 = Braze.logCustomEvent$lambda$50$lambda$48(this.f1573b, this.f1574c);
                return logCustomEvent$lambda$50$lambda$48;
            default:
                return com.braze.models.outgoing.event.a.b(this.f1573b, this.f1574c);
        }
    }
}
