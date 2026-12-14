package Ml;

import F.S0;
import Gl.A;
import Gl.B;
import Gl.D;
import Gl.H;
import Gl.I;
import Gl.r;
import Gl.t;
import Kl.n;
import Vl.C;
import Vl.E;
import Vl.InterfaceC1020k;
import Vl.InterfaceC1021l;
import Vl.K;
import java.io.EOFException;
import java.io.IOException;
import java.net.Proxy;
import java.net.Socket;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import tk.EnumC4889a;

/* loaded from: classes4.dex */
public final class g implements Ll.d {

    /* renamed from: i, reason: collision with root package name */
    public static boolean f10455i = true;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10456a = 2;

    /* renamed from: b, reason: collision with root package name */
    public int f10457b;

    /* renamed from: c, reason: collision with root package name */
    public Object f10458c;

    /* renamed from: d, reason: collision with root package name */
    public Object f10459d;

    /* renamed from: e, reason: collision with root package name */
    public Object f10460e;

    /* renamed from: f, reason: collision with root package name */
    public Object f10461f;

    /* renamed from: g, reason: collision with root package name */
    public Object f10462g;

    /* renamed from: h, reason: collision with root package name */
    public Object f10463h;

    public /* synthetic */ g() {
    }

    @Override // Ll.d
    public void a() {
        ((InterfaceC1020k) this.f10461f).flush();
    }

    @Override // Ll.d
    public n b() {
        return (n) this.f10459d;
    }

    @Override // Ll.d
    public long c(I i10) {
        if (!Ll.e.a(i10)) {
            return 0L;
        }
        if ("chunked".equalsIgnoreCase(I.a(i10, "Transfer-Encoding"))) {
            return -1L;
        }
        return Hl.b.k(i10);
    }

    @Override // Ll.d
    public void cancel() {
        Socket socket = ((n) this.f10459d).f9333c;
        if (socket != null) {
            Hl.b.e(socket);
        }
    }

    @Override // Ll.d
    public Vl.I d(D request, long j10) {
        Intrinsics.d(request, "request");
        if ("chunked".equalsIgnoreCase(request.f5831c.f("Transfer-Encoding"))) {
            if (this.f10457b == 1) {
                this.f10457b = 2;
                return new b(this);
            }
            throw new IllegalStateException(("state: " + this.f10457b).toString());
        }
        if (j10 == -1) {
            throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
        }
        if (this.f10457b == 1) {
            this.f10457b = 2;
            return new e(this);
        }
        throw new IllegalStateException(("state: " + this.f10457b).toString());
    }

    @Override // Ll.d
    public void e(D request) {
        Intrinsics.d(request, "request");
        Proxy.Type type = ((n) this.f10459d).f9332b.f5874b.type();
        Intrinsics.c(type, "connection.route().proxy.type()");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(request.f5830b);
        sb2.append(' ');
        t tVar = request.f5829a;
        if (tVar.f5990j || type != Proxy.Type.HTTP) {
            String b7 = tVar.b();
            String d7 = tVar.d();
            if (d7 != null) {
                b7 = b7 + '?' + d7;
            }
            sb2.append(b7);
        } else {
            sb2.append(tVar);
        }
        sb2.append(" HTTP/1.1");
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "StringBuilder().apply(builderAction).toString()");
        m(request.f5831c, sb3);
    }

    @Override // Ll.d
    public H f(boolean z5) {
        S0 s02 = (S0) this.f10462g;
        int i10 = this.f10457b;
        if (i10 != 1 && i10 != 2 && i10 != 3) {
            throw new IllegalStateException(("state: " + this.f10457b).toString());
        }
        try {
            String a02 = ((InterfaceC1021l) s02.f4601c).a0(s02.f4600b);
            s02.f4600b -= a02.length();
            Ll.g N4 = Vb.c.N(a02);
            int i11 = N4.f9909b;
            H h6 = new H();
            h6.f5841b = (B) N4.f9910c;
            h6.f5842c = i11;
            h6.f5843d = (String) N4.f9911d;
            h6.f5845f = s02.M().r();
            if (z5 && i11 == 100) {
                return null;
            }
            if (i11 == 100) {
                this.f10457b = 3;
                return h6;
            }
            if (102 > i11 || i11 >= 200) {
                this.f10457b = 4;
                return h6;
            }
            this.f10457b = 3;
            return h6;
        } catch (EOFException e10) {
            throw new IOException("unexpected end of stream on ".concat(((n) this.f10459d).f9332b.f5873a.f5890h.h()), e10);
        }
    }

    @Override // Ll.d
    public K g(I i10) {
        if (!Ll.e.a(i10)) {
            return j(0L);
        }
        if ("chunked".equalsIgnoreCase(I.a(i10, "Transfer-Encoding"))) {
            t tVar = i10.f5852a.f5829a;
            if (this.f10457b == 4) {
                this.f10457b = 5;
                return new c(this, tVar);
            }
            throw new IllegalStateException(("state: " + this.f10457b).toString());
        }
        long k10 = Hl.b.k(i10);
        if (k10 != -1) {
            return j(k10);
        }
        if (this.f10457b == 4) {
            this.f10457b = 5;
            ((n) this.f10459d).k();
            return new f(this);
        }
        throw new IllegalStateException(("state: " + this.f10457b).toString());
    }

    @Override // Ll.d
    public void h() {
        ((InterfaceC1020k) this.f10461f).flush();
    }

    public EnumC4889a i() {
        return (EnumC4889a) this.f10458c;
    }

    public d j(long j10) {
        if (this.f10457b == 4) {
            this.f10457b = 5;
            return new d(this, j10);
        }
        throw new IllegalStateException(("state: " + this.f10457b).toString());
    }

    public void k(I i10) {
        long k10 = Hl.b.k(i10);
        if (k10 == -1) {
            return;
        }
        d j10 = j(k10);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        Hl.b.u(j10, Integer.MAX_VALUE);
        j10.close();
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String l() {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Ml.g.l():java.lang.String");
    }

    public void m(r rVar, String requestLine) {
        InterfaceC1020k interfaceC1020k = (InterfaceC1020k) this.f10461f;
        Intrinsics.d(requestLine, "requestLine");
        if (this.f10457b != 0) {
            throw new IllegalStateException(("state: " + this.f10457b).toString());
        }
        interfaceC1020k.m0(requestLine).m0("\r\n");
        int size = rVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            interfaceC1020k.m0(rVar.n(i10)).m0(": ").m0(rVar.t(i10)).m0("\r\n");
        }
        interfaceC1020k.m0("\r\n");
        this.f10457b = 1;
    }

    public String toString() {
        switch (this.f10456a) {
            case 1:
                return ((EnumC4889a) this.f10458c) + " version=" + ((yk.f) this.f10459d);
            case 2:
                tm.b bVar = tm.b.f55276e;
                return l();
            default:
                return super.toString();
        }
    }

    public g(EnumC4889a kind, yk.f fVar, String[] strArr, String[] strArr2, String[] strArr3, String str, int i10) {
        Intrinsics.d(kind, "kind");
        this.f10458c = kind;
        this.f10459d = fVar;
        this.f10460e = strArr;
        this.f10461f = strArr2;
        this.f10462g = strArr3;
        this.f10463h = str;
        this.f10457b = i10;
    }

    public g(A a2, n nVar, E source, C sink) {
        Intrinsics.d(source, "source");
        Intrinsics.d(sink, "sink");
        this.f10458c = a2;
        this.f10459d = nVar;
        this.f10460e = source;
        this.f10461f = sink;
        this.f10462g = new S0(source);
    }
}
