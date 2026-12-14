package M5;

import com.braze.models.IBrazeLocation;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class u implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10194a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IBrazeLocation f10195b;

    public /* synthetic */ u(IBrazeLocation iBrazeLocation, int i10) {
        this.f10194a = i10;
        this.f10195b = iBrazeLocation;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f10194a) {
            case 0:
                return com.braze.managers.p.b(this.f10195b);
            default:
                return com.braze.models.outgoing.event.a.b(this.f10195b);
        }
    }
}
