package B5;

import com.braze.Braze;
import com.braze.events.IEventSubscriber;
import java.io.Serializable;
import java.util.Set;
import kotlin.jvm.functions.Function0;

/* renamed from: B5.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0193t implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1600a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Serializable f1601b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1602c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f1603d;

    public /* synthetic */ C0193t(Serializable serializable, Object obj, boolean z5, int i10) {
        this.f1600a = i10;
        this.f1601b = serializable;
        this.f1602c = obj;
        this.f1603d = z5;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String removeSingleSubscription$lambda$127$lambda$125;
        String removeSingleSubscription$lambda$127$lambda$126;
        String isEphemeralEventKey$lambda$210;
        switch (this.f1600a) {
            case 0:
                removeSingleSubscription$lambda$127$lambda$125 = Braze.removeSingleSubscription$lambda$127$lambda$125((Class) this.f1601b, (IEventSubscriber) this.f1602c, this.f1603d);
                return removeSingleSubscription$lambda$127$lambda$125;
            case 1:
                removeSingleSubscription$lambda$127$lambda$126 = Braze.removeSingleSubscription$lambda$127$lambda$126((Class) this.f1601b, (IEventSubscriber) this.f1602c, this.f1603d);
                return removeSingleSubscription$lambda$127$lambda$126;
            default:
                isEphemeralEventKey$lambda$210 = Braze.isEphemeralEventKey$lambda$210((String) this.f1601b, (Set) this.f1602c, this.f1603d);
                return isEphemeralEventKey$lambda$210;
        }
    }
}
