package nc;

import com.google.android.gms.common.internal.Preconditions;
import java.math.BigInteger;
import java.util.List;
import java.util.Locale;

/* renamed from: nc.H, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4360H extends AbstractC4354B {

    /* renamed from: d, reason: collision with root package name */
    public String f52326d;

    /* renamed from: e, reason: collision with root package name */
    public String f52327e;

    /* renamed from: f, reason: collision with root package name */
    public int f52328f;

    /* renamed from: g, reason: collision with root package name */
    public String f52329g;

    /* renamed from: h, reason: collision with root package name */
    public String f52330h;

    /* renamed from: i, reason: collision with root package name */
    public long f52331i;

    /* renamed from: j, reason: collision with root package name */
    public final long f52332j;

    /* renamed from: k, reason: collision with root package name */
    public final long f52333k;

    /* renamed from: l, reason: collision with root package name */
    public List f52334l;
    public String m;
    public final String n;

    /* renamed from: o, reason: collision with root package name */
    public int f52335o;

    /* renamed from: p, reason: collision with root package name */
    public String f52336p;

    /* renamed from: q, reason: collision with root package name */
    public String f52337q;

    /* renamed from: r, reason: collision with root package name */
    public long f52338r;

    /* renamed from: s, reason: collision with root package name */
    public String f52339s;

    public C4360H(C4390i0 c4390i0, long j10, long j11, String str) {
        super(c4390i0);
        this.f52338r = 0L;
        this.f52339s = null;
        this.f52332j = j10;
        this.f52333k = j11;
        this.n = str;
    }

    @Override // nc.AbstractC4354B
    public final boolean E() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x025c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x010c  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.measurement.internal.zzr F(java.lang.String r47) {
        /*
            Method dump skipped, instructions count: 837
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nc.C4360H.F(java.lang.String):com.google.android.gms.measurement.internal.zzr");
    }

    public final void G() {
        String format;
        B();
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        Z z5 = c4390i0.f52672f;
        S s6 = c4390i0.f52673g;
        C4390i0.k(z5);
        if (z5.I().i(EnumC4414s0.ANALYTICS_STORAGE)) {
            byte[] bArr = new byte[16];
            K1 k12 = c4390i0.f52676j;
            C4390i0.k(k12);
            k12.z0().nextBytes(bArr);
            format = String.format(Locale.US, "%032x", new BigInteger(1, bArr));
        } else {
            C4390i0.m(s6);
            s6.n.b("Analytics Storage consent is not granted");
            format = null;
        }
        C4390i0.m(s6);
        s6.n.b("Resetting session stitching token to ".concat(format == null ? "null" : "not null"));
        this.f52337q = format;
        this.f52338r = c4390i0.f52678l.currentTimeMillis();
    }

    public final String H() {
        C();
        Preconditions.checkNotNull(this.f52326d);
        return this.f52326d;
    }

    public final String I() {
        B();
        C();
        Preconditions.checkNotNull(this.f52336p);
        return this.f52336p;
    }
}
