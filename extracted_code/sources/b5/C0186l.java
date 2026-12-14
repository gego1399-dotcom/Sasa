package B5;

import com.braze.Braze;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: B5.l, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0186l implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1577a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Braze f1578b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.braze.managers.a f1579c;

    public /* synthetic */ C0186l(Braze braze, com.braze.managers.a aVar, int i10) {
        this.f1577a = i10;
        this.f1578b = braze;
        this.f1579c = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Unit closeSession$lambda$43;
        Unit openSession$lambda$40;
        switch (this.f1577a) {
            case 0:
                closeSession$lambda$43 = Braze.closeSession$lambda$43(this.f1578b, this.f1579c);
                return closeSession$lambda$43;
            default:
                openSession$lambda$40 = Braze.openSession$lambda$40(this.f1578b, this.f1579c);
                return openSession$lambda$40;
        }
    }
}
