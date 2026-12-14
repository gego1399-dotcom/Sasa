package B5;

import com.braze.BrazeUser;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class V implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1529a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f1530b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ double f1531c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ double f1532d;

    public /* synthetic */ V(String str, double d7, double d8, int i10) {
        this.f1529a = i10;
        this.f1530b = str;
        this.f1531c = d7;
        this.f1532d = d8;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String locationCustomAttribute$lambda$66;
        switch (this.f1529a) {
            case 0:
                locationCustomAttribute$lambda$66 = BrazeUser.setLocationCustomAttribute$lambda$66(this.f1530b, this.f1531c, this.f1532d);
                return locationCustomAttribute$lambda$66;
            default:
                return com.braze.models.outgoing.event.a.b(this.f1530b, this.f1531c, this.f1532d);
        }
    }
}
