package f3;

import I2.AbstractC0483a;
import hd.AbstractC3592y;
import hd.J;
import hd.j0;
import hd.k0;
import hd.u0;
import java.util.Comparator;
import z2.S;

/* loaded from: classes3.dex */
public final class m extends o implements Comparable {

    /* renamed from: e, reason: collision with root package name */
    public final int f44488e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f44489f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f44490g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f44491h;

    /* renamed from: i, reason: collision with root package name */
    public final int f44492i;

    /* renamed from: j, reason: collision with root package name */
    public final int f44493j;

    /* renamed from: k, reason: collision with root package name */
    public final int f44494k;

    /* renamed from: l, reason: collision with root package name */
    public final int f44495l;
    public final int m;
    public final boolean n;

    public m(int i10, S s6, int i11, C3269j c3269j, int i12, String str, String str2) {
        super(i10, s6, i11);
        int i13;
        int i14 = 0;
        this.f44489f = AbstractC0483a.n(i12, false);
        int i15 = this.f44499d.f21801e;
        c3269j.getClass();
        J j10 = c3269j.f58850r;
        this.f44490g = (i15 & 1) != 0;
        this.f44491h = (i15 & 2) != 0;
        J H4 = str2 != null ? J.H(str2) : j10.isEmpty() ? J.H("") : j10;
        int i16 = 0;
        while (true) {
            if (i16 >= H4.size()) {
                i13 = 0;
                i16 = Integer.MAX_VALUE;
                break;
            } else {
                i13 = q.f(this.f44499d, (String) H4.get(i16), false);
                if (i13 > 0) {
                    break;
                } else {
                    i16++;
                }
            }
        }
        this.f44492i = i16;
        this.f44493j = i13;
        int i17 = str2 != null ? 1088 : 0;
        int i18 = this.f44499d.f21802f;
        k0 k0Var = q.f44516k;
        int bitCount = (i18 == 0 || i18 != i17) ? Integer.bitCount(i17 & i18) : Integer.MAX_VALUE;
        this.f44494k = bitCount;
        androidx.media3.common.b bVar = this.f44499d;
        this.n = (1088 & bVar.f21802f) != 0;
        int d7 = q.d(bVar, c3269j.f58851s);
        this.f44495l = d7;
        int f6 = q.f(this.f44499d, str, q.i(str) == null);
        this.m = f6;
        boolean z5 = i13 > 0 || (j10.isEmpty() && bitCount > 0) || ((j10.isEmpty() && d7 != Integer.MAX_VALUE) || this.f44490g || (this.f44491h && f6 > 0));
        if (AbstractC0483a.n(i12, c3269j.f44476C) && z5) {
            i14 = 1;
        }
        this.f44488e = i14;
    }

    @Override // f3.o
    public final int a() {
        return this.f44488e;
    }

    @Override // f3.o
    public final /* bridge */ /* synthetic */ boolean b(o oVar) {
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(m mVar) {
        AbstractC3592y c2 = AbstractC3592y.f46357a.c(this.f44489f, mVar.f44489f);
        Integer valueOf = Integer.valueOf(this.f44492i);
        Integer valueOf2 = Integer.valueOf(mVar.f44492i);
        Comparator comparator = u0.f46349a;
        AbstractC3592y b7 = c2.b(valueOf, valueOf2, comparator);
        int i10 = mVar.f44493j;
        int i11 = this.f44493j;
        AbstractC3592y a2 = b7.a(i11, i10);
        int i12 = mVar.f44494k;
        int i13 = this.f44494k;
        AbstractC3592y c4 = a2.a(i13, i12).b(Integer.valueOf(this.f44495l), Integer.valueOf(mVar.f44495l), comparator).c(this.f44490g, mVar.f44490g);
        Boolean valueOf3 = Boolean.valueOf(this.f44491h);
        Boolean valueOf4 = Boolean.valueOf(mVar.f44491h);
        if (i11 == 0) {
            comparator = j0.f46294a;
        }
        AbstractC3592y a10 = c4.b(valueOf3, valueOf4, comparator).a(this.m, mVar.m);
        if (i13 == 0) {
            a10 = a10.d(this.n, mVar.n);
        }
        return a10.e();
    }
}
