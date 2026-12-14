package nc;

import com.google.android.gms.internal.measurement.C2117a2;
import com.google.android.gms.internal.measurement.C2137c2;
import com.google.android.gms.internal.measurement.C2177g2;
import com.google.android.gms.internal.measurement.C2226l1;
import com.google.android.gms.internal.measurement.C2237m2;
import com.google.android.gms.internal.measurement.C2246n1;
import com.google.android.gms.internal.measurement.C2356y2;
import com.google.android.gms.internal.measurement.P1;
import java.util.List;

/* renamed from: nc.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C4419v implements InterfaceC4410q, tb.a {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ C4419v f52858b = new C4419v(0);

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ C4419v f52859c = new C4419v(1);

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ C4419v f52860d = new C4419v(2);

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ C4419v f52861e = new C4419v(3);

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ C4419v f52862f = new C4419v(4);

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ C4419v f52863g = new C4419v(5);

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ C4419v f52864h = new C4419v(6);

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ C4419v f52865i = new C4419v(7);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52866a;

    public /* synthetic */ C4419v(int i10) {
        this.f52866a = i10;
    }

    @Override // tb.a
    public long a() {
        return System.currentTimeMillis();
    }

    @Override // nc.InterfaceC4410q
    public Object b() {
        switch (this.f52866a) {
            case 0:
                List list = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (Long) C2246n1.f30329a.l0(57, 864000000L, "measurement.rb.attribution.max_queue_time").get();
            case 1:
                List list2 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (Boolean) C2246n1.f30329a.k0(2, "measurement.config.bundle_for_all_apps_on_backgrounded", true).get();
            case 2:
                List list3 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return Integer.valueOf((int) ((Long) C2246n1.f30329a.l0(66, 65536L, "measurement.upload.max_bundle_size").get()).longValue());
            case 3:
                List list4 = AbstractC4427z.f52944a;
                return (Boolean) C2356y2.f30505a.get();
            case 4:
                List list5 = AbstractC4427z.f52944a;
                return Boolean.valueOf(C2237m2.a());
            case 5:
                List list6 = AbstractC4427z.f52944a;
                C2117a2.f30130b.get();
                return (Boolean) C2137c2.f30166a.k0(8, "measurement.rb.attribution.uuid_generation", true).get();
            case 6:
                List list7 = AbstractC4427z.f52944a;
                return Boolean.valueOf(C2177g2.b());
            default:
                return new Boolean(((Boolean) P1.f29861b.get()).booleanValue());
        }
    }
}
