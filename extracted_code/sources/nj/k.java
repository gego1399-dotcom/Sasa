package nj;

import Gl.A;
import Gl.InterfaceC0407d;
import Gl.O;
import com.adjust.sdk.Constants;
import com.google.android.gms.internal.measurement.M8;
import com.huawei.hms.framework.common.ContainerUtils;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import dc.RunnableC2926o0;
import j$.net.URLDecoder;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import lj.C4169d;
import mj.InterfaceC4326a;
import oj.AbstractC4531b;
import uj.C4979a;

/* loaded from: classes4.dex */
public abstract class k extends M8 {

    /* renamed from: B, reason: collision with root package name */
    public static final Logger f53142B = Logger.getLogger(k.class.getName());

    /* renamed from: C, reason: collision with root package name */
    public static A f53143C;

    /* renamed from: A, reason: collision with root package name */
    public int f53144A;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f53145b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f53146c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f53147d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f53148e;

    /* renamed from: f, reason: collision with root package name */
    public final int f53149f;

    /* renamed from: g, reason: collision with root package name */
    public final int f53150g;

    /* renamed from: h, reason: collision with root package name */
    public int f53151h;

    /* renamed from: i, reason: collision with root package name */
    public long f53152i;

    /* renamed from: j, reason: collision with root package name */
    public long f53153j;

    /* renamed from: k, reason: collision with root package name */
    public String f53154k;

    /* renamed from: l, reason: collision with root package name */
    public final String f53155l;
    public final String m;
    public final String n;

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList f53156o;

    /* renamed from: p, reason: collision with root package name */
    public final HashMap f53157p;

    /* renamed from: q, reason: collision with root package name */
    public ArrayList f53158q;

    /* renamed from: r, reason: collision with root package name */
    public final HashMap f53159r;

    /* renamed from: s, reason: collision with root package name */
    public final LinkedList f53160s;

    /* renamed from: t, reason: collision with root package name */
    public n f53161t;
    public ScheduledFuture u;

    /* renamed from: v, reason: collision with root package name */
    public final O f53162v;

    /* renamed from: w, reason: collision with root package name */
    public final InterfaceC0407d f53163w;

    /* renamed from: x, reason: collision with root package name */
    public final Map f53164x;

    /* renamed from: y, reason: collision with root package name */
    public ScheduledExecutorService f53165y;

    /* renamed from: z, reason: collision with root package name */
    public final f f53166z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(URI uri, j jVar) {
        super(1);
        HashMap hashMap;
        String str;
        if (uri != null) {
            jVar = jVar == null ? new j() : jVar;
            jVar.m = uri.getHost();
            jVar.f53172d = Constants.SCHEME.equals(uri.getScheme()) || "wss".equals(uri.getScheme());
            jVar.f53174f = uri.getPort();
            String rawQuery = uri.getRawQuery();
            if (rawQuery != null) {
                jVar.n = rawQuery;
            }
        }
        this.f53160s = new LinkedList();
        this.f53166z = new f(this, 0);
        String str2 = jVar.m;
        if (str2 != null) {
            if (str2.split(":").length > 2) {
                int indexOf = str2.indexOf(91);
                str2 = indexOf != -1 ? str2.substring(indexOf + 1) : str2;
                int lastIndexOf = str2.lastIndexOf(93);
                if (lastIndexOf != -1) {
                    str2 = str2.substring(0, lastIndexOf);
                }
            }
            jVar.f53169a = str2;
        }
        boolean z5 = jVar.f53172d;
        this.f53145b = z5;
        if (jVar.f53174f == -1) {
            jVar.f53174f = z5 ? 443 : 80;
        }
        String str3 = jVar.f53169a;
        this.f53155l = str3 == null ? "localhost" : str3;
        this.f53149f = jVar.f53174f;
        String str4 = jVar.n;
        if (str4 != null) {
            hashMap = new HashMap();
            for (String str5 : str4.split(ContainerUtils.FIELD_DELIMITER)) {
                String[] split = str5.split(ContainerUtils.KEY_VALUE_DELIMITER);
                try {
                    String decode = URLDecoder.decode(split[0], Constants.ENCODING);
                    if (split.length > 1) {
                        try {
                            str = URLDecoder.decode(split[1], Constants.ENCODING);
                        } catch (UnsupportedEncodingException e10) {
                            throw new RuntimeException(e10);
                        }
                    } else {
                        str = "";
                    }
                    hashMap.put(decode, str);
                } catch (UnsupportedEncodingException e11) {
                    throw new RuntimeException(e11);
                }
            }
        } else {
            hashMap = new HashMap();
        }
        this.f53159r = hashMap;
        this.f53146c = true;
        StringBuilder sb2 = new StringBuilder();
        String str6 = jVar.f53170b;
        sb2.append((str6 == null ? "/engine.io" : str6).replaceAll("/$", ""));
        sb2.append("/");
        this.m = sb2.toString();
        String str7 = jVar.f53171c;
        this.n = str7 == null ? "t" : str7;
        this.f53147d = jVar.f53173e;
        String[] strArr = jVar.f53141l;
        this.f53156o = new ArrayList(Arrays.asList(strArr == null ? new String[]{"polling", "websocket"} : strArr));
        this.f53157p = new HashMap();
        int i10 = jVar.f53175g;
        this.f53150g = i10 == 0 ? 843 : i10;
        InterfaceC0407d interfaceC0407d = jVar.f53178j;
        interfaceC0407d = interfaceC0407d == null ? null : interfaceC0407d;
        this.f53163w = interfaceC0407d;
        O o3 = jVar.f53177i;
        O o10 = o3 != null ? o3 : null;
        this.f53162v = o10;
        if (interfaceC0407d == null) {
            if (f53143C == null) {
                f53143C = new A();
            }
            this.f53163w = f53143C;
        }
        if (o10 == null) {
            if (f53143C == null) {
                f53143C = new A();
            }
            this.f53162v = f53143C;
        }
        this.f53164x = jVar.f53179k;
    }

    public static void g(k kVar, n nVar) {
        kVar.getClass();
        Level level = Level.FINE;
        Logger logger = f53142B;
        if (logger.isLoggable(level)) {
            logger.fine("setting transport " + nVar.f53181c);
        }
        if (kVar.f53161t != null) {
            if (logger.isLoggable(level)) {
                logger.fine("clearing existing transport " + kVar.f53161t.f53181c);
            }
            kVar.f53161t.f29836a.clear();
        }
        kVar.f53161t = nVar;
        nVar.c("drain", new f(kVar, 4));
        nVar.c("packet", new f(kVar, 3));
        nVar.c(UiComponentContainer.RESULT_ERROR, new f(kVar, 2));
        nVar.c("close", new f(kVar, 1));
    }

    public final n h(String str) {
        n gVar;
        Level level = Level.FINE;
        Logger logger = f53142B;
        if (logger.isLoggable(level)) {
            logger.fine("creating transport '" + str + "'");
        }
        HashMap hashMap = new HashMap(this.f53159r);
        hashMap.put("EIO", String.valueOf(4));
        hashMap.put("transport", str);
        String str2 = this.f53154k;
        if (str2 != null) {
            hashMap.put("sid", str2);
        }
        m mVar = (m) this.f53157p.get(str);
        m mVar2 = new m();
        mVar2.f53176h = hashMap;
        mVar2.f53169a = mVar != null ? mVar.f53169a : this.f53155l;
        mVar2.f53174f = mVar != null ? mVar.f53174f : this.f53149f;
        mVar2.f53172d = mVar != null ? mVar.f53172d : this.f53145b;
        mVar2.f53170b = mVar != null ? mVar.f53170b : this.m;
        mVar2.f53173e = mVar != null ? mVar.f53173e : this.f53147d;
        mVar2.f53171c = mVar != null ? mVar.f53171c : this.n;
        mVar2.f53175g = mVar != null ? mVar.f53175g : this.f53150g;
        mVar2.f53178j = mVar != null ? mVar.f53178j : this.f53163w;
        mVar2.f53177i = mVar != null ? mVar.f53177i : this.f53162v;
        mVar2.f53179k = this.f53164x;
        if ("websocket".equals(str)) {
            gVar = new oj.h(mVar2);
            gVar.f53181c = "websocket";
        } else {
            if (!"polling".equals(str)) {
                throw new RuntimeException();
            }
            gVar = new oj.g(mVar2);
            gVar.f53181c = "polling";
        }
        a("transport", gVar);
        return gVar;
    }

    public final void i() {
        if (this.f53144A == 4 || !this.f53161t.f53180b || this.f53148e) {
            return;
        }
        LinkedList linkedList = this.f53160s;
        if (linkedList.size() != 0) {
            Level level = Level.FINE;
            Logger logger = f53142B;
            if (logger.isLoggable(level)) {
                logger.fine(String.format("flushing %d packets in socket", Integer.valueOf(linkedList.size())));
            }
            this.f53151h = linkedList.size();
            n nVar = this.f53161t;
            pj.d[] dVarArr = (pj.d[]) linkedList.toArray(new pj.d[linkedList.size()]);
            nVar.getClass();
            C4979a.a(new RunnableC2926o0(27, nVar, dVarArr));
            a("flush", new Object[0]);
        }
    }

    public final void j(String str, Exception exc) {
        int i10 = this.f53144A;
        if (1 == i10 || 2 == i10 || 3 == i10) {
            Level level = Level.FINE;
            Logger logger = f53142B;
            if (logger.isLoggable(level)) {
                logger.fine("socket close with reason: ".concat(str));
            }
            ScheduledFuture scheduledFuture = this.u;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            ScheduledExecutorService scheduledExecutorService = this.f53165y;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdown();
            }
            this.f53161t.f29836a.remove("close");
            n nVar = this.f53161t;
            nVar.getClass();
            C4979a.a(new l(nVar, 1));
            this.f53161t.f29836a.clear();
            this.f53144A = 4;
            this.f53154k = null;
            a("close", str, exc);
            this.f53160s.clear();
            this.f53151h = 0;
        }
    }

    public final void k(Exception exc) {
        Level level = Level.FINE;
        Logger logger = f53142B;
        if (logger.isLoggable(level)) {
            logger.fine(String.format("socket error %s", exc));
        }
        a(UiComponentContainer.RESULT_ERROR, exc);
        j("transport error", exc);
    }

    public final void l(F3.c cVar) {
        a("handshake", cVar);
        String str = (String) cVar.f4905c;
        this.f53154k = str;
        this.f53161t.f53182d.put("sid", str);
        List<String> asList = Arrays.asList((String[]) cVar.f4906d);
        ArrayList arrayList = new ArrayList();
        for (String str2 : asList) {
            if (this.f53156o.contains(str2)) {
                arrayList.add(str2);
            }
        }
        this.f53158q = arrayList;
        this.f53152i = cVar.f4903a;
        this.f53153j = cVar.f4904b;
        Logger logger = f53142B;
        logger.fine("socket open");
        int i10 = 2;
        this.f53144A = 2;
        "websocket".equals(this.f53161t.f53181c);
        int i11 = 0;
        a("open", new Object[0]);
        i();
        if (this.f53144A == 2 && this.f53146c && (this.f53161t instanceof AbstractC4531b)) {
            logger.fine("starting upgrade probes");
            Iterator it = this.f53158q.iterator();
            while (it.hasNext()) {
                String str3 = (String) it.next();
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine("probing transport '" + str3 + "'");
                }
                n[] nVarArr = {h(str3)};
                boolean[] zArr = {false};
                Runnable[] runnableArr = {new c(nVarArr, r0, r1, r4, this, r2, r7)};
                h hVar = new h(zArr, str3, nVarArr, this, runnableArr);
                e eVar = new e(i10, zArr, nVarArr, runnableArr);
                i iVar = new i(nVarArr, eVar, str3, this);
                b bVar = new b(iVar, i11);
                b bVar2 = new b(iVar, 1);
                C4169d c4169d = new C4169d(nVarArr, eVar);
                nVarArr[0].d("open", hVar);
                nVarArr[0].d(UiComponentContainer.RESULT_ERROR, iVar);
                nVarArr[0].d("close", bVar);
                d("close", bVar2);
                d("upgrading", c4169d);
                n nVar = nVarArr[0];
                nVar.getClass();
                C4979a.a(new l(nVar, i11));
            }
        }
        if (4 == this.f53144A) {
            return;
        }
        m();
        InterfaceC4326a interfaceC4326a = this.f53166z;
        b("heartbeat", interfaceC4326a);
        c("heartbeat", interfaceC4326a);
    }

    public final void m() {
        ScheduledFuture scheduledFuture = this.u;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        long j10 = this.f53152i + this.f53153j;
        ScheduledExecutorService scheduledExecutorService = this.f53165y;
        if (scheduledExecutorService == null || scheduledExecutorService.isShutdown()) {
            this.f53165y = Executors.newSingleThreadScheduledExecutor();
        }
        this.u = this.f53165y.schedule(new d(this, 1), j10, TimeUnit.MILLISECONDS);
    }

    public final void n(pj.d dVar) {
        int i10 = this.f53144A;
        if (3 == i10 || 4 == i10) {
            return;
        }
        a("packetCreate", dVar);
        this.f53160s.offer(dVar);
        i();
    }
}
