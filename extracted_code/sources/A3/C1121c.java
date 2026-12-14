package a3;

import V2.q;
import androidx.media3.common.StreamKey;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: a3.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1121c implements q {

    /* renamed from: a, reason: collision with root package name */
    public final int f19759a;

    /* renamed from: b, reason: collision with root package name */
    public final int f19760b;

    /* renamed from: c, reason: collision with root package name */
    public final int f19761c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f19762d;

    /* renamed from: e, reason: collision with root package name */
    public final C1119a f19763e;

    /* renamed from: f, reason: collision with root package name */
    public final C1120b[] f19764f;

    /* renamed from: g, reason: collision with root package name */
    public final long f19765g;

    /* renamed from: h, reason: collision with root package name */
    public final long f19766h;

    public C1121c(int i10, int i11, long j10, long j11, int i12, boolean z5, C1119a c1119a, C1120b[] c1120bArr) {
        this.f19759a = i10;
        this.f19760b = i11;
        this.f19765g = j10;
        this.f19766h = j11;
        this.f19761c = i12;
        this.f19762d = z5;
        this.f19763e = c1119a;
        this.f19764f = c1120bArr;
    }

    @Override // V2.q
    public final Object a(List list) {
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        C1120b c1120b = null;
        int i10 = 0;
        while (i10 < arrayList.size()) {
            StreamKey streamKey = (StreamKey) arrayList.get(i10);
            C1120b c1120b2 = this.f19764f[streamKey.f21779b];
            if (c1120b2 != c1120b && c1120b != null) {
                arrayList2.add(c1120b.b((androidx.media3.common.b[]) arrayList3.toArray(new androidx.media3.common.b[0])));
                arrayList3.clear();
            }
            arrayList3.add(c1120b2.f19754j[streamKey.f21780c]);
            i10++;
            c1120b = c1120b2;
        }
        if (c1120b != null) {
            arrayList2.add(c1120b.b((androidx.media3.common.b[]) arrayList3.toArray(new androidx.media3.common.b[0])));
        }
        return new C1121c(this.f19759a, this.f19760b, this.f19765g, this.f19766h, this.f19761c, this.f19762d, this.f19763e, (C1120b[]) arrayList2.toArray(new C1120b[0]));
    }
}
