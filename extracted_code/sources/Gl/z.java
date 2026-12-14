package Gl;

import Rd.A0;
import com.huawei.hms.android.HwBuildEx;
import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class z {

    /* renamed from: A, reason: collision with root package name */
    public C3.c f6007A;

    /* renamed from: a, reason: collision with root package name */
    public C0416m f6008a = new C0416m();

    /* renamed from: b, reason: collision with root package name */
    public C3.c f6009b = new C3.c(2);

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f6010c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f6011d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public D3.d f6012e = new D3.d(10);

    /* renamed from: f, reason: collision with root package name */
    public boolean f6013f = true;

    /* renamed from: g, reason: collision with root package name */
    public C0405b f6014g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f6015h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f6016i;

    /* renamed from: j, reason: collision with root package name */
    public C0405b f6017j;

    /* renamed from: k, reason: collision with root package name */
    public C0405b f6018k;

    /* renamed from: l, reason: collision with root package name */
    public ProxySelector f6019l;
    public C0405b m;
    public SocketFactory n;

    /* renamed from: o, reason: collision with root package name */
    public SSLSocketFactory f6020o;

    /* renamed from: p, reason: collision with root package name */
    public X509TrustManager f6021p;

    /* renamed from: q, reason: collision with root package name */
    public List f6022q;

    /* renamed from: r, reason: collision with root package name */
    public List f6023r;

    /* renamed from: s, reason: collision with root package name */
    public Sl.c f6024s;

    /* renamed from: t, reason: collision with root package name */
    public C0410g f6025t;
    public A0 u;

    /* renamed from: v, reason: collision with root package name */
    public int f6026v;

    /* renamed from: w, reason: collision with root package name */
    public int f6027w;

    /* renamed from: x, reason: collision with root package name */
    public int f6028x;

    /* renamed from: y, reason: collision with root package name */
    public int f6029y;

    /* renamed from: z, reason: collision with root package name */
    public long f6030z;

    public z() {
        C0405b c0405b = C0405b.f5893a;
        this.f6014g = c0405b;
        this.f6015h = true;
        this.f6016i = true;
        this.f6017j = C0405b.f5894b;
        this.f6018k = C0405b.f5895c;
        this.m = c0405b;
        SocketFactory socketFactory = SocketFactory.getDefault();
        Intrinsics.c(socketFactory, "getDefault()");
        this.n = socketFactory;
        this.f6022q = A.f5790C;
        this.f6023r = A.f5789B;
        this.f6024s = Sl.c.f15161a;
        this.f6025t = C0410g.f5913c;
        this.f6027w = HwBuildEx.VersionCodes.CUR_DEVELOPMENT;
        this.f6028x = HwBuildEx.VersionCodes.CUR_DEVELOPMENT;
        this.f6029y = HwBuildEx.VersionCodes.CUR_DEVELOPMENT;
        this.f6030z = 1024L;
    }

    public final void a(v interceptor) {
        Intrinsics.d(interceptor, "interceptor");
        this.f6010c.add(interceptor);
    }

    public final void b(long j10, TimeUnit unit) {
        Intrinsics.d(unit, "unit");
        this.f6027w = Hl.b.b(j10, unit);
    }

    public final void c(List protocols) {
        Intrinsics.d(protocols, "protocols");
        ArrayList I02 = CollectionsKt.I0(protocols);
        B b7 = B.H2_PRIOR_KNOWLEDGE;
        if (!I02.contains(b7) && !I02.contains(B.HTTP_1_1)) {
            throw new IllegalArgumentException(("protocols must contain h2_prior_knowledge or http/1.1: " + I02).toString());
        }
        if (I02.contains(b7) && I02.size() > 1) {
            throw new IllegalArgumentException(("protocols containing h2_prior_knowledge cannot use other protocols: " + I02).toString());
        }
        if (I02.contains(B.HTTP_1_0)) {
            throw new IllegalArgumentException(("protocols must not contain http/1.0: " + I02).toString());
        }
        if (I02.contains(null)) {
            throw new IllegalArgumentException("protocols must not contain null");
        }
        I02.remove(B.SPDY_3);
        if (!Intrinsics.areEqual(I02, this.f6023r)) {
            this.f6007A = null;
        }
        List unmodifiableList = Collections.unmodifiableList(I02);
        Intrinsics.c(unmodifiableList, "unmodifiableList(protocolsCopy)");
        this.f6023r = unmodifiableList;
    }

    public final void d(long j10, TimeUnit unit) {
        Intrinsics.d(unit, "unit");
        this.f6028x = Hl.b.b(j10, unit);
    }

    public final void e(long j10, TimeUnit unit) {
        Intrinsics.d(unit, "unit");
        this.f6029y = Hl.b.b(j10, unit);
    }
}
