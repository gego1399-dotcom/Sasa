package D;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import q1.InterfaceC4633e;
import z0.C5365c;

/* loaded from: classes3.dex */
public final class O implements A0.Q {

    /* renamed from: b, reason: collision with root package name */
    public static final O f2848b = new O(0);

    /* renamed from: c, reason: collision with root package name */
    public static final O f2849c = new O(1);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2850a;

    public /* synthetic */ O(int i10) {
        this.f2850a = i10;
    }

    @Override // A0.Q
    public final A0.M a(long j10, q1.t tVar, InterfaceC4633e interfaceC4633e) {
        switch (this.f2850a) {
            case 0:
                float F5 = interfaceC4633e.F(AbstractC0252z.f3046a);
                return new A0.H(new C5365c(BitmapDescriptorFactory.HUE_RED, -F5, Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)) + F5));
            default:
                float F8 = interfaceC4633e.F(AbstractC0252z.f3046a);
                return new A0.H(new C5365c(-F8, BitmapDescriptorFactory.HUE_RED, Float.intBitsToFloat((int) (j10 >> 32)) + F8, Float.intBitsToFloat((int) (j10 & 4294967295L))));
        }
    }
}
