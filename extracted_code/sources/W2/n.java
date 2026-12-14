package W2;

import A0.C0065i;
import C2.P;
import android.net.Uri;
import android.util.SparseArray;
import hd.q0;
import java.io.Closeable;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.Locale;
import java.util.regex.Pattern;
import javax.net.SocketFactory;

/* loaded from: classes3.dex */
public final class n implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    public final L2.h f17382a;

    /* renamed from: b, reason: collision with root package name */
    public final L2.h f17383b;

    /* renamed from: c, reason: collision with root package name */
    public final String f17384c;

    /* renamed from: d, reason: collision with root package name */
    public final SocketFactory f17385d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayDeque f17386e = new ArrayDeque();

    /* renamed from: f, reason: collision with root package name */
    public final SparseArray f17387f = new SparseArray();

    /* renamed from: g, reason: collision with root package name */
    public final E6.m f17388g;

    /* renamed from: h, reason: collision with root package name */
    public Uri f17389h;

    /* renamed from: i, reason: collision with root package name */
    public A f17390i;

    /* renamed from: j, reason: collision with root package name */
    public M2.u f17391j;

    /* renamed from: k, reason: collision with root package name */
    public String f17392k;

    /* renamed from: l, reason: collision with root package name */
    public long f17393l;
    public m m;
    public C0065i n;

    /* renamed from: o, reason: collision with root package name */
    public int f17394o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f17395p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f17396q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f17397r;

    /* renamed from: s, reason: collision with root package name */
    public long f17398s;

    public n(L2.h hVar, L2.h hVar2, String str, Uri uri, SocketFactory socketFactory) {
        Uri build;
        this.f17382a = hVar;
        this.f17383b = hVar2;
        this.f17384c = str;
        this.f17385d = socketFactory;
        E6.m mVar = new E6.m();
        mVar.f4072c = this;
        this.f17388g = mVar;
        Pattern pattern = B.f17254a;
        if (uri.getUserInfo() == null) {
            build = uri;
        } else {
            String encodedAuthority = uri.getEncodedAuthority();
            encodedAuthority.getClass();
            P4.y.k(encodedAuthority.contains("@"));
            String str2 = P.f2293a;
            build = uri.buildUpon().encodedAuthority(encodedAuthority.split("@", -1)[1]).build();
        }
        this.f17389h = build;
        this.f17390i = new A(new Ve.a(this));
        this.f17393l = 60000L;
        this.f17391j = B.d(uri);
        this.f17398s = -9223372036854775807L;
        this.f17394o = -1;
    }

    public static void a(n nVar, v vVar) {
        if (nVar.f17395p) {
            nVar.f17383b.c(vVar);
            return;
        }
        L2.h hVar = nVar.f17382a;
        String message = vVar.getMessage();
        if (message == null) {
            message = "";
        }
        hVar.f(message, vVar);
    }

    public final void b() {
        long e02;
        r rVar = (r) this.f17386e.pollFirst();
        if (rVar == null) {
            t tVar = (t) this.f17383b.f9587b;
            long j10 = tVar.n;
            if (j10 != -9223372036854775807L) {
                e02 = P.e0(j10);
            } else {
                long j11 = tVar.f17433o;
                e02 = j11 != -9223372036854775807L ? P.e0(j11) : 0L;
            }
            tVar.f17424d.e(e02);
            return;
        }
        Uri uri = rVar.f17412b.f17331b.f17448b;
        rVar.f17413c.getClass();
        String str = rVar.f17413c;
        String str2 = this.f17392k;
        E6.m mVar = this.f17388g;
        ((n) mVar.f4072c).f17394o = 0;
        Vb.c.g("Transport", str);
        mVar.m(mVar.i(10, str2, q0.f(1, new Object[]{"Transport", str}, null), uri));
    }

    public final Socket c(Uri uri) {
        P4.y.k(uri.getHost() != null);
        int port = uri.getPort() > 0 ? uri.getPort() : 554;
        String host = uri.getHost();
        host.getClass();
        return this.f17385d.createSocket(host, port);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        m mVar = this.m;
        if (mVar != null) {
            mVar.close();
            this.m = null;
            Uri uri = this.f17389h;
            String str = this.f17392k;
            str.getClass();
            E6.m mVar2 = this.f17388g;
            n nVar = (n) mVar2.f4072c;
            int i10 = nVar.f17394o;
            if (i10 != -1 && i10 != 0) {
                nVar.f17394o = 0;
                mVar2.m(mVar2.i(12, str, q0.f46321g, uri));
            }
        }
        this.f17390i.close();
    }

    public final void d(long j10) {
        if (this.f17394o == 2 && !this.f17397r) {
            Uri uri = this.f17389h;
            String str = this.f17392k;
            str.getClass();
            E6.m mVar = this.f17388g;
            n nVar = (n) mVar.f4072c;
            P4.y.x(nVar.f17394o == 2);
            mVar.m(mVar.i(5, str, q0.f46321g, uri));
            nVar.f17397r = true;
        }
        this.f17398s = j10;
    }

    public final void e(long j10) {
        Uri uri = this.f17389h;
        String str = this.f17392k;
        str.getClass();
        E6.m mVar = this.f17388g;
        int i10 = ((n) mVar.f4072c).f17394o;
        P4.y.x(i10 == 1 || i10 == 2);
        D d7 = D.f17266c;
        Object[] objArr = {Double.valueOf(j10 / 1000.0d)};
        String str2 = P.f2293a;
        mVar.m(mVar.i(6, str, q0.f(1, new Object[]{"Range", String.format(Locale.US, "npt=%.3f-", objArr)}, null), uri));
    }
}
