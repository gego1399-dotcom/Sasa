package P2;

import A.B;
import C2.M;
import C2.P;
import C2.y;
import android.text.TextUtils;
import fe.C3304a;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import k3.F;
import z2.C5387m;
import z2.E;

/* loaded from: classes3.dex */
public final class v implements k3.n {

    /* renamed from: i, reason: collision with root package name */
    public static final Pattern f12197i = Pattern.compile("LOCAL:([^,]+)");

    /* renamed from: j, reason: collision with root package name */
    public static final Pattern f12198j = Pattern.compile("MPEGTS:(-?\\d+)");

    /* renamed from: a, reason: collision with root package name */
    public final String f12199a;

    /* renamed from: b, reason: collision with root package name */
    public final M f12200b;

    /* renamed from: d, reason: collision with root package name */
    public final H3.k f12202d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f12203e;

    /* renamed from: f, reason: collision with root package name */
    public k3.p f12204f;

    /* renamed from: h, reason: collision with root package name */
    public int f12206h;

    /* renamed from: c, reason: collision with root package name */
    public final y f12201c = new y();

    /* renamed from: g, reason: collision with root package name */
    public byte[] f12205g = new byte[1024];

    public v(String str, M m, H3.k kVar, boolean z5) {
        this.f12199a = str;
        this.f12200b = m;
        this.f12202d = kVar;
        this.f12203e = z5;
    }

    @Override // k3.n
    public final void a(long j10, long j11) {
        throw new IllegalStateException();
    }

    @Override // k3.n
    public final void b(k3.p pVar) {
        if (this.f12203e) {
            pVar = new A2.d(pVar, this.f12202d);
        }
        this.f12204f = pVar;
        pVar.q(new k3.r(-9223372036854775807L));
    }

    @Override // k3.n
    public final boolean c(k3.o oVar) {
        k3.k kVar = (k3.k) oVar;
        kVar.l(this.f12205g, 0, 6, false);
        byte[] bArr = this.f12205g;
        y yVar = this.f12201c;
        yVar.K(6, bArr);
        if (Q3.j.a(yVar)) {
            return true;
        }
        kVar.l(this.f12205g, 6, 3, false);
        yVar.K(9, this.f12205g);
        return Q3.j.a(yVar);
    }

    @Override // k3.n
    public final int d(k3.o oVar, C3304a c3304a) {
        String n;
        this.f12204f.getClass();
        int length = (int) oVar.getLength();
        int i10 = this.f12206h;
        byte[] bArr = this.f12205g;
        if (i10 == bArr.length) {
            this.f12205g = Arrays.copyOf(bArr, ((length != -1 ? length : bArr.length) * 3) / 2);
        }
        byte[] bArr2 = this.f12205g;
        int i11 = this.f12206h;
        int read = oVar.read(bArr2, i11, bArr2.length - i11);
        if (read != -1) {
            int i12 = this.f12206h + read;
            this.f12206h = i12;
            if (length == -1 || i12 != length) {
                return 0;
            }
        }
        y yVar = new y(this.f12205g);
        Q3.j.d(yVar);
        String n3 = yVar.n(StandardCharsets.UTF_8);
        long j10 = 0;
        long j11 = 0;
        while (true) {
            Matcher matcher = null;
            if (TextUtils.isEmpty(n3)) {
                while (true) {
                    String n10 = yVar.n(StandardCharsets.UTF_8);
                    if (n10 == null) {
                        break;
                    }
                    if (Q3.j.f12761a.matcher(n10).matches()) {
                        do {
                            n = yVar.n(StandardCharsets.UTF_8);
                            if (n != null) {
                            }
                        } while (!n.isEmpty());
                    } else {
                        Matcher matcher2 = Q3.h.f12755a.matcher(n10);
                        if (matcher2.matches()) {
                            matcher = matcher2;
                            break;
                        }
                    }
                }
                if (matcher == null) {
                    f(0L);
                    return -1;
                }
                String group = matcher.group(1);
                group.getClass();
                long c2 = Q3.j.c(group);
                String str = P.f2293a;
                long b7 = this.f12200b.b(P.Z((j10 + c2) - j11, 90000L, 1000000L, RoundingMode.DOWN) % 8589934592L);
                F f6 = f(b7 - c2);
                byte[] bArr3 = this.f12205g;
                int i13 = this.f12206h;
                y yVar2 = this.f12201c;
                yVar2.K(i13, bArr3);
                f6.c(this.f12206h, yVar2);
                f6.d(b7, 1, this.f12206h, 0, null);
                return -1;
            }
            if (n3.startsWith("X-TIMESTAMP-MAP")) {
                Matcher matcher3 = f12197i.matcher(n3);
                if (!matcher3.find()) {
                    throw z2.F.a(null, "X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(n3));
                }
                Matcher matcher4 = f12198j.matcher(n3);
                if (!matcher4.find()) {
                    throw z2.F.a(null, "X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(n3));
                }
                String group2 = matcher3.group(1);
                group2.getClass();
                j11 = Q3.j.c(group2);
                String group3 = matcher4.group(1);
                group3.getClass();
                long parseLong = Long.parseLong(group3);
                String str2 = P.f2293a;
                j10 = P.Z(parseLong, 1000000L, 90000L, RoundingMode.DOWN);
            }
            n3 = yVar.n(StandardCharsets.UTF_8);
        }
    }

    public final F f(long j10) {
        F B10 = this.f12204f.B(0, 3);
        C5387m c5387m = new C5387m();
        c5387m.m = E.p("text/vtt");
        c5387m.f58918d = this.f12199a;
        c5387m.f58930r = j10;
        B.A(c5387m, B10);
        this.f12204f.y();
        return B10;
    }

    @Override // k3.n
    public final void release() {
    }
}
