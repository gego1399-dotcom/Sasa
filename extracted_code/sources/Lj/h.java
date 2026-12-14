package lj;

import com.google.android.gms.internal.measurement.M8;
import dc.C2912h0;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Timer;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import kj.C4051a;
import rj.AbstractC4728a;
import rk.C4745q;
import tj.AbstractC4888a;

/* loaded from: classes4.dex */
public final class h extends M8 {

    /* renamed from: r, reason: collision with root package name */
    public static final Logger f51491r = Logger.getLogger(h.class.getName());

    /* renamed from: b, reason: collision with root package name */
    public final boolean f51492b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f51493c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f51494d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f51495e;

    /* renamed from: f, reason: collision with root package name */
    public final int f51496f;

    /* renamed from: g, reason: collision with root package name */
    public final C4051a f51497g;

    /* renamed from: h, reason: collision with root package name */
    public final long f51498h;

    /* renamed from: i, reason: collision with root package name */
    public final URI f51499i;

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList f51500j;

    /* renamed from: k, reason: collision with root package name */
    public final LinkedList f51501k;

    /* renamed from: l, reason: collision with root package name */
    public final C4166a f51502l;
    public g m;
    public final tj.c n;

    /* renamed from: o, reason: collision with root package name */
    public final C2912h0 f51503o;

    /* renamed from: p, reason: collision with root package name */
    public final ConcurrentHashMap f51504p;

    /* renamed from: q, reason: collision with root package name */
    public int f51505q;

    public h(URI uri, C4166a c4166a) {
        super(1);
        if (c4166a.f53170b == null) {
            c4166a.f53170b = "/socket.io";
        }
        if (c4166a.f53177i == null) {
            c4166a.f53177i = null;
        }
        if (c4166a.f53178j == null) {
            c4166a.f53178j = null;
        }
        this.f51502l = c4166a;
        this.f51504p = new ConcurrentHashMap();
        this.f51501k = new LinkedList();
        this.f51492b = true;
        this.f51496f = Integer.MAX_VALUE;
        C4051a c4051a = this.f51497g;
        if (c4051a != null) {
            c4051a.f50717a = 1000L;
        }
        if (c4051a != null) {
            c4051a.f50718b = 5000L;
        }
        C4051a c4051a2 = new C4051a();
        c4051a2.f50717a = 1000L;
        c4051a2.f50718b = 5000L;
        this.f51497g = c4051a2;
        this.f51498h = 20000L;
        this.f51505q = 1;
        this.f51499i = uri;
        this.f51495e = false;
        this.f51500j = new ArrayList();
        this.n = new tj.c(0);
        C2912h0 c2912h0 = new C2912h0(25, false);
        c2912h0.f42119b = null;
        this.f51503o = c2912h0;
    }

    public final void g() {
        f51491r.fine("cleanup");
        while (true) {
            j jVar = (j) this.f51501k.poll();
            if (jVar == null) {
                break;
            } else {
                jVar.destroy();
            }
        }
        C2912h0 c2912h0 = this.f51503o;
        c2912h0.f42120c = null;
        this.f51500j.clear();
        this.f51495e = false;
        C4745q c4745q = (C4745q) c2912h0.f42119b;
        if (c4745q != null) {
            c4745q.f54676b = null;
            c4745q.f54677c = new ArrayList();
        }
        c2912h0.f42120c = null;
    }

    public final void h(tj.e eVar) {
        Level level = Level.FINE;
        Logger logger = f51491r;
        if (logger.isLoggable(level)) {
            logger.fine("writing packet " + eVar);
        }
        if (this.f51495e) {
            this.f51500j.add(eVar);
            return;
        }
        this.f51495e = true;
        f fVar = new f(this);
        this.n.getClass();
        int i10 = eVar.f55242a;
        if ((i10 == 2 || i10 == 3) && AbstractC4728a.a(eVar.f55245d)) {
            eVar.f55242a = eVar.f55242a == 2 ? 5 : 6;
        }
        Logger logger2 = tj.d.f55241a;
        if (logger2.isLoggable(level)) {
            logger2.fine("encoding packet " + eVar);
        }
        int i11 = eVar.f55242a;
        if (5 != i11 && 6 != i11) {
            fVar.a(new String[]{tj.c.a(eVar)});
            return;
        }
        Logger logger3 = AbstractC4888a.f55239a;
        ArrayList arrayList = new ArrayList();
        eVar.f55245d = AbstractC4888a.a(eVar.f55245d, arrayList);
        eVar.f55246e = arrayList.size();
        byte[][] bArr = (byte[][]) arrayList.toArray(new byte[arrayList.size()][]);
        String a2 = tj.c.a(eVar);
        ArrayList arrayList2 = new ArrayList(Arrays.asList(bArr));
        arrayList2.add(0, a2);
        fVar.a(arrayList2.toArray());
    }

    public final void i() {
        if (this.f51494d || this.f51493c) {
            return;
        }
        C4051a c4051a = this.f51497g;
        int i10 = c4051a.f50719c;
        int i11 = this.f51496f;
        Logger logger = f51491r;
        if (i10 >= i11) {
            logger.fine("reconnect failed");
            c4051a.f50719c = 0;
            a("reconnect_failed", new Object[0]);
            this.f51494d = false;
            return;
        }
        BigInteger valueOf = BigInteger.valueOf(c4051a.f50717a);
        BigInteger valueOf2 = BigInteger.valueOf(2);
        int i12 = c4051a.f50719c;
        c4051a.f50719c = i12 + 1;
        BigInteger multiply = valueOf.multiply(valueOf2.pow(i12));
        double random = Math.random();
        BigInteger bigInteger = BigDecimal.valueOf(random).multiply(BigDecimal.valueOf(0.5d)).multiply(new BigDecimal(multiply)).toBigInteger();
        long longValue = ((((int) Math.floor(random * 10.0d)) & 1) == 0 ? multiply.subtract(bigInteger) : multiply.add(bigInteger)).min(BigInteger.valueOf(c4051a.f50718b)).longValue();
        logger.fine(String.format("will wait %dms before reconnect attempt", Long.valueOf(longValue)));
        this.f51494d = true;
        Timer timer = new Timer();
        timer.schedule(new Ca.j(4, this), longValue);
        this.f51501k.add(new C4170e(timer, 1));
    }
}
