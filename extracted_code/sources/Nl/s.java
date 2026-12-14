package Nl;

import Gl.H;
import Gl.I;
import Vl.C1022m;
import Vl.K;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes.dex */
public final class s implements Ll.d {

    /* renamed from: g, reason: collision with root package name */
    public static final List f10954g = Hl.b.l("connection", URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST, "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");

    /* renamed from: h, reason: collision with root package name */
    public static final List f10955h = Hl.b.l("connection", URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST, "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");

    /* renamed from: a, reason: collision with root package name */
    public final Kl.n f10956a;

    /* renamed from: b, reason: collision with root package name */
    public final Ll.f f10957b;

    /* renamed from: c, reason: collision with root package name */
    public final r f10958c;

    /* renamed from: d, reason: collision with root package name */
    public volatile z f10959d;

    /* renamed from: e, reason: collision with root package name */
    public final Gl.B f10960e;

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f10961f;

    public s(Gl.A a2, Kl.n nVar, Ll.f fVar, r http2Connection) {
        Intrinsics.d(http2Connection, "http2Connection");
        this.f10956a = nVar;
        this.f10957b = fVar;
        this.f10958c = http2Connection;
        List list = a2.f5807r;
        Gl.B b7 = Gl.B.H2_PRIOR_KNOWLEDGE;
        this.f10960e = list.contains(b7) ? b7 : Gl.B.HTTP_2;
    }

    @Override // Ll.d
    public final void a() {
        z zVar = this.f10959d;
        Intrinsics.checkNotNull(zVar);
        zVar.f().close();
    }

    @Override // Ll.d
    public final Kl.n b() {
        return this.f10956a;
    }

    @Override // Ll.d
    public final long c(I i10) {
        if (Ll.e.a(i10)) {
            return Hl.b.k(i10);
        }
        return 0L;
    }

    @Override // Ll.d
    public final void cancel() {
        this.f10961f = true;
        z zVar = this.f10959d;
        if (zVar != null) {
            zVar.e(EnumC0630b.CANCEL);
        }
    }

    @Override // Ll.d
    public final Vl.I d(Gl.D request, long j10) {
        Intrinsics.d(request, "request");
        z zVar = this.f10959d;
        Intrinsics.checkNotNull(zVar);
        return zVar.f();
    }

    @Override // Ll.d
    public final void e(Gl.D request) {
        int i10;
        z zVar;
        boolean z5;
        Intrinsics.d(request, "request");
        if (this.f10959d != null) {
            return;
        }
        boolean z6 = request.f5832d != null;
        Gl.r rVar = request.f5831c;
        ArrayList arrayList = new ArrayList(rVar.size() + 4);
        arrayList.add(new C0631c(C0631c.f10879f, request.f5830b));
        C1022m c1022m = C0631c.f10880g;
        Gl.t url = request.f5829a;
        Intrinsics.d(url, "url");
        String b7 = url.b();
        String d7 = url.d();
        if (d7 != null) {
            b7 = b7 + '?' + d7;
        }
        arrayList.add(new C0631c(c1022m, b7));
        String f6 = request.f5831c.f("Host");
        if (f6 != null) {
            arrayList.add(new C0631c(C0631c.f10882i, f6));
        }
        arrayList.add(new C0631c(C0631c.f10881h, url.f5981a));
        int size = rVar.size();
        for (int i11 = 0; i11 < size; i11++) {
            String n = rVar.n(i11);
            Locale US = Locale.US;
            Intrinsics.c(US, "US");
            String lowerCase = n.toLowerCase(US);
            Intrinsics.c(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (!f10954g.contains(lowerCase) || (Intrinsics.areEqual(lowerCase, "te") && Intrinsics.areEqual(rVar.t(i11), "trailers"))) {
                arrayList.add(new C0631c(lowerCase, rVar.t(i11)));
            }
        }
        r rVar2 = this.f10958c;
        rVar2.getClass();
        boolean z10 = !z6;
        synchronized (rVar2.f10951w) {
            synchronized (rVar2) {
                try {
                    if (rVar2.f10936e > 1073741823) {
                        rVar2.e(EnumC0630b.REFUSED_STREAM);
                    }
                    if (rVar2.f10937f) {
                        throw new C0629a();
                    }
                    i10 = rVar2.f10936e;
                    rVar2.f10936e = i10 + 2;
                    zVar = new z(i10, rVar2, z10, false, null);
                    z5 = !z6 || rVar2.f10949t >= rVar2.u || zVar.f10986e >= zVar.f10987f;
                    if (zVar.h()) {
                        rVar2.f10933b.put(Integer.valueOf(i10), zVar);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            rVar2.f10951w.e(z10, i10, arrayList);
        }
        if (z5) {
            rVar2.f10951w.flush();
        }
        this.f10959d = zVar;
        if (this.f10961f) {
            z zVar2 = this.f10959d;
            Intrinsics.checkNotNull(zVar2);
            zVar2.e(EnumC0630b.CANCEL);
            throw new IOException("Canceled");
        }
        z zVar3 = this.f10959d;
        Intrinsics.checkNotNull(zVar3);
        y yVar = zVar3.f10992k;
        long j10 = this.f10957b.f9905g;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        yVar.g(j10, timeUnit);
        z zVar4 = this.f10959d;
        Intrinsics.checkNotNull(zVar4);
        zVar4.f10993l.g(this.f10957b.f9906h, timeUnit);
    }

    @Override // Ll.d
    public final H f(boolean z5) {
        Gl.r rVar;
        z zVar = this.f10959d;
        if (zVar == null) {
            throw new IOException("stream wasn't created");
        }
        synchronized (zVar) {
            zVar.f10992k.i();
            while (zVar.f10988g.isEmpty() && zVar.m == null) {
                try {
                    try {
                        zVar.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                } catch (Throwable th2) {
                    zVar.f10992k.l();
                    throw th2;
                }
            }
            zVar.f10992k.l();
            if (zVar.f10988g.isEmpty()) {
                IOException iOException = zVar.n;
                if (iOException != null) {
                    throw iOException;
                }
                EnumC0630b enumC0630b = zVar.m;
                Intrinsics.checkNotNull(enumC0630b);
                throw new E(enumC0630b);
            }
            Object removeFirst = zVar.f10988g.removeFirst();
            Intrinsics.c(removeFirst, "headersQueue.removeFirst()");
            rVar = (Gl.r) removeFirst;
        }
        Gl.B protocol = this.f10960e;
        Intrinsics.d(protocol, "protocol");
        ArrayList arrayList = new ArrayList(20);
        int size = rVar.size();
        Ll.g gVar = null;
        for (int i10 = 0; i10 < size; i10++) {
            String name = rVar.n(i10);
            String value = rVar.t(i10);
            if (Intrinsics.areEqual(name, ":status")) {
                gVar = Vb.c.N("HTTP/1.1 " + value);
            } else if (!f10955h.contains(name)) {
                Intrinsics.d(name, "name");
                Intrinsics.d(value, "value");
                arrayList.add(name);
                arrayList.add(StringsKt.g2(value).toString());
            }
        }
        if (gVar == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        H h6 = new H();
        h6.f5841b = protocol;
        h6.f5842c = gVar.f9909b;
        h6.f5843d = (String) gVar.f9911d;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        Gl.q qVar = new Gl.q(0);
        CollectionsKt.x(qVar.f5970a, strArr);
        h6.f5845f = qVar;
        if (z5 && h6.f5842c == 100) {
            return null;
        }
        return h6;
    }

    @Override // Ll.d
    public final K g(I i10) {
        z zVar = this.f10959d;
        Intrinsics.checkNotNull(zVar);
        return zVar.f10990i;
    }

    @Override // Ll.d
    public final void h() {
        this.f10958c.flush();
    }
}
