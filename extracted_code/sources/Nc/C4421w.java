package nc;

import com.google.android.gms.internal.measurement.C2117a2;
import com.google.android.gms.internal.measurement.C2137c2;
import com.google.android.gms.internal.measurement.C2177g2;
import com.google.android.gms.internal.measurement.C2226l1;
import com.google.android.gms.internal.measurement.C2246n1;
import com.google.android.gms.internal.measurement.C2366z2;
import com.google.android.gms.internal.measurement.W1;
import eh.C3215c;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import qb.C4653a;
import y2.C5290c;
import ya.C5329c;

/* renamed from: nc.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C4421w implements InterfaceC4410q, lb.b {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ C4421w f52874b = new C4421w(0);

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ C4421w f52875c = new C4421w(1);

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ C4421w f52876d = new C4421w(2);

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ C4421w f52877e = new C4421w(3);

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ C4421w f52878f = new C4421w(4);

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ C4421w f52879g = new C4421w(5);

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ C4421w f52880h = new C4421w(6);

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ C4421w f52881i = new C4421w(7);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52882a;

    public /* synthetic */ C4421w(int i10) {
        this.f52882a = i10;
    }

    public C5329c a() {
        C5329c c5329c;
        C5329c c5329c2 = C5329c.f58399g;
        if (c5329c2 != null) {
            return c5329c2;
        }
        synchronized (this) {
            c5329c = C5329c.f58399g;
            if (c5329c == null) {
                C5290c a2 = C5290c.a(ya.o.a());
                Intrinsics.c(a2, "getInstance(applicationContext)");
                C5329c c5329c3 = new C5329c(a2, new C3215c(1));
                C5329c.f58399g = c5329c3;
                c5329c = c5329c3;
            }
        }
        return c5329c;
    }

    @Override // nc.InterfaceC4410q
    public Object b() {
        switch (this.f52882a) {
            case 0:
                List list = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return Integer.valueOf((int) ((Long) C2246n1.f30329a.l0(54, 16L, "measurement.rb.attribution.max_retry_delay_seconds").get()).longValue());
            case 1:
                List list2 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (Boolean) C2246n1.f30329a.k0(31, "measurement.config.notify_trigger_uris_on_backgrounded", true).get();
            case 2:
                List list3 = AbstractC4427z.f52944a;
                return (Boolean) com.google.android.gms.internal.measurement.J1.f29752b.get();
            case 3:
                List list4 = AbstractC4427z.f52944a;
                return Boolean.valueOf(C2366z2.a());
            case 4:
                List list5 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return Integer.valueOf((int) ((Long) C2246n1.f30329a.l0(70, 1000L, "measurement.upload.max_events_per_bundle").get()).longValue());
            case 5:
                List list6 = AbstractC4427z.f52944a;
                C2117a2.f30130b.get();
                return (Boolean) C2137c2.f30166a.k0(7, "measurement.rb.attribution.enable_trigger_redaction", true).get();
            case 6:
                List list7 = AbstractC4427z.f52944a;
                return Boolean.valueOf(C2177g2.a());
            default:
                return new Boolean(((Boolean) W1.f30039a.get()).booleanValue());
        }
    }

    @Override // wj.InterfaceC5121a
    public Object get() {
        C4419v c4419v = new C4419v(9);
        HashMap hashMap = new HashMap();
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            throw new NullPointerException("Null flags");
        }
        hashMap.put(gb.d.f45283a, new qb.b(30000L, 86400000L, set));
        if (set == null) {
            throw new NullPointerException("Null flags");
        }
        hashMap.put(gb.d.f45285c, new qb.b(1000L, 86400000L, set));
        if (set == null) {
            throw new NullPointerException("Null flags");
        }
        Set unmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(qb.c.f54365b)));
        if (unmodifiableSet == null) {
            throw new NullPointerException("Null flags");
        }
        hashMap.put(gb.d.f45284b, new qb.b(86400000L, 86400000L, unmodifiableSet));
        if (hashMap.keySet().size() < gb.d.values().length) {
            throw new IllegalStateException("Not all priorities have been configured");
        }
        new HashMap();
        return new C4653a(c4419v, hashMap);
    }

    public C4421w() {
        this.f52882a = 11;
        hd.F f6 = hd.J.f46228b;
        hd.l0 l0Var = hd.l0.f46302e;
    }
}
