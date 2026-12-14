package dc;

import android.content.Context;
import com.checkout.components.interfaces.data.PrimitiveStateFlowRepository;
import com.checkout.components.interfaces.data.PrimitiveStateRepository;
import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.recaptcha.internal.I7;
import java.util.HashSet;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p9.C4567a;
import rh.C4724c;
import rh.InterfaceC4723b;
import rh.InterfaceC4725d;
import z9.C5408e;

/* renamed from: dc.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2907f implements InterfaceC4723b {

    /* renamed from: p, reason: collision with root package name */
    public static volatile C2907f f42075p;

    /* renamed from: a, reason: collision with root package name */
    public final Object f42076a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f42077b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f42078c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f42079d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f42080e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f42081f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f42082g;

    /* renamed from: h, reason: collision with root package name */
    public final Object f42083h;

    /* renamed from: i, reason: collision with root package name */
    public final Object f42084i;

    /* renamed from: j, reason: collision with root package name */
    public final Object f42085j;

    /* renamed from: k, reason: collision with root package name */
    public final Object f42086k;

    /* renamed from: l, reason: collision with root package name */
    public final Object f42087l;
    public final Object m;
    public final Object n;

    /* renamed from: o, reason: collision with root package name */
    public final Object f42088o;

    public C2907f(Tc.e eVar, A8.d dVar, InterfaceC4725d interfaceC4725d, InterfaceC4725d interfaceC4725d2, C4724c c4724c, C4724c c4724c2, InterfaceC4725d interfaceC4725d3, InterfaceC4725d interfaceC4725d4, A.s0 s0Var, C4724c c4724c3, C4724c c4724c4, C4724c c4724c5, InterfaceC4725d interfaceC4725d5, C4724c c4724c6, InterfaceC4725d interfaceC4725d6, InterfaceC4725d interfaceC4725d7) {
        this.f42076a = dVar;
        this.f42077b = interfaceC4725d;
        this.f42078c = interfaceC4725d2;
        this.f42079d = c4724c;
        this.f42080e = c4724c2;
        this.f42081f = interfaceC4725d3;
        this.f42082g = interfaceC4725d4;
        this.f42083h = s0Var;
        this.f42084i = c4724c3;
        this.f42085j = c4724c4;
        this.f42086k = c4724c5;
        this.f42087l = interfaceC4725d5;
        this.m = c4724c6;
        this.n = interfaceC4725d6;
        this.f42088o = interfaceC4725d7;
    }

    public static void a(AbstractC2903d abstractC2903d) {
        Preconditions.checkNotNull(abstractC2903d, "Analytics service not created/initialized");
        Preconditions.checkArgument(abstractC2903d.f42064b, "Analytics service not initialized");
    }

    public wb.b b() {
        wb.b bVar = (wb.b) this.f42086k;
        Preconditions.checkNotNull(bVar);
        Preconditions.checkArgument(bVar.f56983e, "Analytics instance not initialized");
        return bVar;
    }

    @Override // wj.InterfaceC5121a
    public Object get() {
        L6.E e10 = new L6.E(14);
        yl.k kVar = (yl.k) ((A8.d) this.f42076a).get();
        C4567a cvvComponents = (C4567a) ((InterfaceC4725d) this.f42077b).get();
        PrimitiveStateFlowRepository jwtTokenRepository = (PrimitiveStateFlowRepository) ((InterfaceC4725d) this.f42078c).get();
        String publicKey = (String) ((C4724c) this.f42079d).f54621a;
        Function1 onPayRememberMe = (Function1) ((C4724c) this.f42080e).f54621a;
        PrimitiveStateFlowRepository walletRepository = (PrimitiveStateFlowRepository) ((InterfaceC4725d) this.f42081f).get();
        PrimitiveStateFlowRepository walletScreenViewStateRepository = (PrimitiveStateFlowRepository) ((InterfaceC4725d) this.f42082g).get();
        L8.a aVar = (L8.a) ((A.s0) this.f42083h).get();
        Function1 function1 = (Function1) ((C4724c) this.f42084i).f54621a;
        K8.a logDetails = (K8.a) ((C4724c) this.f42085j).f54621a;
        F9.b bVar = (F9.b) ((C4724c) this.f42086k).f54621a;
        N9.a rmStateManager = (N9.a) ((InterfaceC4725d) this.f42087l).get();
        K8.c logger = (K8.c) ((C4724c) this.m).f54621a;
        PrimitiveStateRepository cardMetadataRepository = (PrimitiveStateRepository) ((InterfaceC4725d) this.n).get();
        C5408e paymentStateRepository = (C5408e) ((InterfaceC4725d) this.f42088o).get();
        Intrinsics.d(cvvComponents, "cvvComponents");
        Intrinsics.d(jwtTokenRepository, "jwtTokenRepository");
        Intrinsics.d(publicKey, "publicKey");
        Intrinsics.d(onPayRememberMe, "onPayRememberMe");
        Intrinsics.d(walletRepository, "walletRepository");
        Intrinsics.d(walletScreenViewStateRepository, "walletScreenViewStateRepository");
        Intrinsics.d(logDetails, "logDetails");
        Intrinsics.d(rmStateManager, "rmStateManager");
        Intrinsics.d(logger, "logger");
        Intrinsics.d(cardMetadataRepository, "cardMetadataRepository");
        Intrinsics.d(paymentStateRepository, "paymentStateRepository");
        return new F9.g(e10, kVar, cvvComponents, jwtTokenRepository, publicKey, walletRepository, walletScreenViewStateRepository, aVar, onPayRememberMe, function1, logDetails, bVar != null ? bVar.f5001c : null, rmStateManager, logger, cardMetadataRepository, bVar != null ? bVar.f5002d : null, paymentStateRepository);
    }

    public C2907f(I7 i72) {
        Context context = (Context) i72.f31782a;
        Preconditions.checkNotNull(context, "Application context can't be null");
        Context context2 = (Context) i72.f31783b;
        Preconditions.checkNotNull(context2);
        this.f42076a = context;
        this.f42077b = context2;
        this.f42078c = DefaultClock.getInstance();
        this.f42079d = new wb.i(this);
        C2944y c2944y = new C2944y(this, 0);
        c2944y.b3();
        this.f42080e = c2944y;
        a(c2944y);
        String str = AbstractC2905e.f42071a;
        c2944y.M2(4, AbstractC1704b.g("Google Analytics ", Rh.C.f(134, str), str, " is starting up. To enable debug logging on a device run:\n  adb shell setprop log.tag.GAv4 DEBUG\n  adb logcat -s GAv4"), null, null, null);
        C2883B c2883b = new C2883B(this);
        c2883b.b3();
        this.f42085j = c2883b;
        C2884C c2884c = new C2884C(this);
        c2884c.b3();
        this.f42084i = c2884c;
        C2899b c2899b = new C2899b(this, i72);
        C2925o c2925o = new C2925o(this);
        C2896a c2896a = new C2896a(this);
        C2899b c2899b2 = new C2899b(this);
        C2944y c2944y2 = new C2944y(this, 1);
        Preconditions.checkNotNull(context);
        if (wb.i.f56994e == null) {
            synchronized (wb.i.class) {
                try {
                    if (wb.i.f56994e == null) {
                        wb.i.f56994e = new wb.i(context);
                    }
                } finally {
                }
            }
        }
        wb.i iVar = wb.i.f56994e;
        iVar.f56998d = new C2909g(0, this);
        this.f42081f = iVar;
        wb.b bVar = new wb.b(this);
        new HashSet();
        c2925o.b3();
        this.f42087l = c2925o;
        c2896a.b3();
        this.m = c2896a;
        c2899b2.b3();
        this.n = c2899b2;
        c2944y2.b3();
        this.f42088o = c2944y2;
        r rVar = new r(this);
        rVar.b3();
        this.f42083h = rVar;
        c2899b.b3();
        this.f42082g = c2899b;
        C2884C c2884c2 = (C2884C) ((C2907f) bVar.f42132d).f42084i;
        a(c2884c2);
        c2884c2.d3();
        c2884c2.d3();
        if (c2884c2.f41899g) {
            c2884c2.d3();
            bVar.f56984f = c2884c2.f41900h;
        }
        c2884c2.d3();
        bVar.f56983e = true;
        this.f42086k = bVar;
        C2921m c2921m = (C2921m) c2899b.f42053d;
        c2921m.d3();
        Preconditions.checkState(!c2921m.f42161c, "Analytics backend already started");
        c2921m.f42161c = true;
        c2921m.T2().a(new Dc.f(21, c2921m));
    }
}
