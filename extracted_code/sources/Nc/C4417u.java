package nc;

import Rj.InterfaceC0848d;
import android.os.SystemClock;
import com.google.android.gms.internal.measurement.C2117a2;
import com.google.android.gms.internal.measurement.C2137c2;
import com.google.android.gms.internal.measurement.C2226l1;
import com.google.android.gms.internal.measurement.C2246n1;
import com.google.android.gms.internal.measurement.P1;
import com.google.android.gms.internal.measurement.Q1;
import eh.C3215c;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import y2.C5290c;

/* renamed from: nc.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C4417u implements InterfaceC4410q, tb.a {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ C4417u f52837b = new C4417u(0);

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ C4417u f52838c = new C4417u(1);

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ C4417u f52839d = new C4417u(2);

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ C4417u f52840e = new C4417u(3);

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ C4417u f52841f = new C4417u(4);

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ C4417u f52842g = new C4417u(5);

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ C4417u f52843h = new C4417u(6);

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ C4417u f52844i = new C4417u(7);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52845a;

    public /* synthetic */ C4417u(int i10) {
        this.f52845a = i10;
    }

    public static void c(C4417u c4417u, InterfaceC0848d kClass) {
        List typeArgumentsSerializers = CollectionsKt.emptyList();
        c4417u.getClass();
        Intrinsics.d(kClass, "kClass");
        Intrinsics.d(typeArgumentsSerializers, "typeArgumentsSerializers");
    }

    @Override // tb.a
    public long a() {
        return SystemClock.elapsedRealtime();
    }

    @Override // nc.InterfaceC4410q
    public Object b() {
        switch (this.f52845a) {
            case 0:
                List list = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return Integer.valueOf((int) ((Long) C2246n1.f30329a.l0(75, 65536L, "measurement.upload.max_batch_size").get()).longValue());
            case 1:
                List list2 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return Integer.valueOf((int) ((Long) C2246n1.f30329a.l0(24, 1000L, "measurement.rb.max_trigger_registrations_per_day").get()).longValue());
            case 2:
                List list3 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (Long) C2246n1.f30329a.l0(11, 3600000L, "45769094").get();
            case 3:
                List list4 = AbstractC4427z.f52944a;
                return Boolean.valueOf(Q1.a());
            case 4:
                List list5 = AbstractC4427z.f52944a;
                return Boolean.valueOf(com.google.android.gms.internal.measurement.E1.b());
            case 5:
                List list6 = AbstractC4427z.f52944a;
                C2117a2.f30130b.get();
                return (Boolean) C2137c2.f30166a.k0(1, "measurement.rb.attribution.client2", true).get();
            case 6:
                List list7 = AbstractC4427z.f52944a;
                C2117a2.f30130b.get();
                return (Boolean) C2137c2.f30166a.k0(2, "measurement.rb.attribution.service.trigger_uris_high_priority", true).get();
            default:
                return new Boolean(((Boolean) P1.f29860a.get()).booleanValue());
        }
    }

    public synchronized ya.B d() {
        ya.B b7;
        try {
            if (ya.B.f58370e == null) {
                C5290c a2 = C5290c.a(ya.o.a());
                Intrinsics.c(a2, "getInstance(applicationContext)");
                ya.B.f58370e = new ya.B(a2, new C3215c(2));
            }
            b7 = ya.B.f58370e;
            if (b7 == null) {
                Intrinsics.k("instance");
                throw null;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return b7;
    }
}
