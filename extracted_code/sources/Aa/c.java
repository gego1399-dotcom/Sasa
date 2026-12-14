package Aa;

import B9.q;
import Od.p;
import P2.u;
import Qf.g;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.internal.auth.AbstractC2083t;
import g0.AbstractC3328c;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import nf.C4430a;
import o2.o;
import o2.r;

/* loaded from: classes3.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f709a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f710b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f711c;

    public /* synthetic */ c(int i10, Object obj, Object obj2) {
        this.f709a = i10;
        this.f710b = obj;
        this.f711c = obj2;
    }

    private final void a() {
        o b7;
        q qVar = (q) this.f710b;
        u uVar = (u) this.f711c;
        r rVar = (r) uVar.f12196b;
        C4430a c4430a = new C4430a(4);
        synchronized (rVar.f53381a) {
            try {
                int d7 = AbstractC3328c.d(rVar.f53387g);
                if (d7 == 0) {
                    try {
                        b7 = o.a(rVar, c4430a);
                    } catch (DeadObjectException e10) {
                        rVar.d(e10);
                        b7 = o.b(rVar, "sandbox found dead during call to createIsolate");
                    } catch (RemoteException e11) {
                        e = e11;
                        rVar.d(e);
                        throw AbstractC2083t.r(e);
                    } catch (RuntimeException e12) {
                        e = e12;
                        rVar.d(e);
                        throw AbstractC2083t.r(e);
                    }
                } else {
                    if (d7 != 1) {
                        if (d7 == 2) {
                            throw new IllegalStateException("Cannot create isolate in closed sandbox");
                        }
                        throw new AssertionError("unreachable");
                    }
                    b7 = o.b(rVar, "sandbox was dead before call to createIsolate");
                }
                rVar.f53386f.add(b7);
            } finally {
            }
        }
        qVar.f1758g = new Rf.a(b7, 0);
        ExecutorService executorService = (ExecutorService) qVar.f1753b;
        g gVar = (g) qVar.f1752a;
        Objects.requireNonNull(executorService);
        synchronized (b7.f53371a) {
            b7.f53374d.c(executorService, gVar);
        }
        if (((r) uVar.f12196b).f53389i.contains("JS_FEATURE_CONSOLE_MESSAGING")) {
            ExecutorService executorService2 = (ExecutorService) qVar.f1753b;
            Ch.d dVar = new Ch.d(22, qVar);
            Objects.requireNonNull(executorService2);
            synchronized (b7.f53371a) {
                b7.f53374d.j(executorService2, dVar);
            }
        }
        qVar.f("this.omidNative = (function() {  var cbs = {}, nextId = 1, q = [], pr = null;  function enq(m) { if (pr) { pr(m); pr = null; } else { q.push(m); } }  function req(m, cb, msg) {    var id = msg.id = nextId++;    if (cb) cbs[id] = cb;    msg.method = m;    enq(JSON.stringify(msg));    return id;  }  function cancelTimer(id) {    delete cbs[id];    enq(JSON.stringify({method:'cancelTimer', id:id}));  }  globalThis.omidJsAttestationListener = { postMessage: enq };  return {    __onSuccess: function(id, content) {      var c = cbs[id]; if (c && c.success) c.success(content); delete cbs[id];    },    __onFailure: function(id) {      var c = cbs[id]; if (c && c.failure) c.failure(); delete cbs[id];    },    __fireTimer: function(id) {      var t = cbs[id]; if (t) { t.fn(); if (!t.repeat) delete cbs[id]; }    },    __waitNextMessage: function() {      return new Promise(function(res) { if (q.length > 0) res(q.shift()); else pr = res; });    },    setTimeout: function(fn, delay) { return req('setTimeout', {fn:fn, repeat:false}, {delay:(+delay||0)}); },    setInterval: function(fn, delay) { return req('setInterval', {fn:fn, repeat:true}, {delay:(+delay||0)}); },    clearTimeout: cancelTimer,    clearInterval: cancelTimer,    sendUrl: function(url, sCb, fCb) { req('sendUrl', {success:sCb, failure:fCb}, {url:url}); },    downloadJavaScriptResource: function(url, sCb, fCb) { req('downloadJS', {success:sCb, failure:fCb}, {url:url}); }  };})();");
        qVar.c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:343:0x074f  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x077e  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x07f2  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x0870  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x0877 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 2268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Aa.c.run():void");
    }

    public /* synthetic */ c(p pVar, Throwable th2) {
        this.f709a = 24;
        Map map = Collections.EMPTY_MAP;
        this.f710b = pVar;
        this.f711c = th2;
    }
}
