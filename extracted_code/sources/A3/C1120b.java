package a3;

import P4.y;
import android.net.Uri;
import com.google.android.gms.internal.measurement.AbstractC2205j0;
import java.util.List;

/* renamed from: a3.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1120b {

    /* renamed from: a, reason: collision with root package name */
    public final int f19745a;

    /* renamed from: b, reason: collision with root package name */
    public final String f19746b;

    /* renamed from: c, reason: collision with root package name */
    public final long f19747c;

    /* renamed from: d, reason: collision with root package name */
    public final String f19748d;

    /* renamed from: e, reason: collision with root package name */
    public final int f19749e;

    /* renamed from: f, reason: collision with root package name */
    public final int f19750f;

    /* renamed from: g, reason: collision with root package name */
    public final int f19751g;

    /* renamed from: h, reason: collision with root package name */
    public final int f19752h;

    /* renamed from: i, reason: collision with root package name */
    public final String f19753i;

    /* renamed from: j, reason: collision with root package name */
    public final androidx.media3.common.b[] f19754j;

    /* renamed from: k, reason: collision with root package name */
    public final int f19755k;

    /* renamed from: l, reason: collision with root package name */
    public final String f19756l;
    public final String m;
    public final List n;

    /* renamed from: o, reason: collision with root package name */
    public final long[] f19757o;

    /* renamed from: p, reason: collision with root package name */
    public final long f19758p;

    public C1120b(String str, String str2, int i10, String str3, long j10, String str4, int i11, int i12, int i13, int i14, String str5, androidx.media3.common.b[] bVarArr, List list, long[] jArr, long j11) {
        this.f19756l = str;
        this.m = str2;
        this.f19745a = i10;
        this.f19746b = str3;
        this.f19747c = j10;
        this.f19748d = str4;
        this.f19749e = i11;
        this.f19750f = i12;
        this.f19751g = i13;
        this.f19752h = i14;
        this.f19753i = str5;
        this.f19754j = bVarArr;
        this.n = list;
        this.f19757o = jArr;
        this.f19758p = j11;
        this.f19755k = list.size();
    }

    public final Uri a(int i10, int i11) {
        androidx.media3.common.b[] bVarArr = this.f19754j;
        y.x(bVarArr != null);
        List list = this.n;
        y.x(list != null);
        y.x(i11 < list.size());
        String num = Integer.toString(bVarArr[i10].f21806j);
        String l10 = ((Long) list.get(i11)).toString();
        return AbstractC2205j0.F(this.f19756l, this.m.replace("{bitrate}", num).replace("{Bitrate}", num).replace("{start time}", l10).replace("{start_time}", l10));
    }

    public final C1120b b(androidx.media3.common.b[] bVarArr) {
        return new C1120b(this.f19756l, this.m, this.f19745a, this.f19746b, this.f19747c, this.f19748d, this.f19749e, this.f19750f, this.f19751g, this.f19752h, this.f19753i, bVarArr, this.n, this.f19757o, this.f19758p);
    }

    public final long c(int i10) {
        if (i10 == this.f19755k - 1) {
            return this.f19758p;
        }
        long[] jArr = this.f19757o;
        return jArr[i10 + 1] - jArr[i10];
    }
}
