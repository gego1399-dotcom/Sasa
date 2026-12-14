package M2;

import C2.P;
import android.net.Uri;
import androidx.media3.common.StreamKey;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes3.dex */
public final class c implements V2.q {

    /* renamed from: a, reason: collision with root package name */
    public final long f10063a;

    /* renamed from: b, reason: collision with root package name */
    public final long f10064b;

    /* renamed from: c, reason: collision with root package name */
    public final long f10065c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f10066d;

    /* renamed from: e, reason: collision with root package name */
    public final long f10067e;

    /* renamed from: f, reason: collision with root package name */
    public final long f10068f;

    /* renamed from: g, reason: collision with root package name */
    public final long f10069g;

    /* renamed from: h, reason: collision with root package name */
    public final long f10070h;

    /* renamed from: i, reason: collision with root package name */
    public final u f10071i;

    /* renamed from: j, reason: collision with root package name */
    public final t f10072j;

    /* renamed from: k, reason: collision with root package name */
    public final Uri f10073k;

    /* renamed from: l, reason: collision with root package name */
    public final i f10074l;
    public final List m;

    public c(long j10, long j11, long j12, boolean z5, long j13, long j14, long j15, long j16, i iVar, u uVar, t tVar, Uri uri, ArrayList arrayList) {
        this.f10063a = j10;
        this.f10064b = j11;
        this.f10065c = j12;
        this.f10066d = z5;
        this.f10067e = j13;
        this.f10068f = j14;
        this.f10069g = j15;
        this.f10070h = j16;
        this.f10074l = iVar;
        this.f10071i = uVar;
        this.f10073k = uri;
        this.f10072j = tVar;
        this.m = arrayList;
    }

    @Override // V2.q
    public final Object a(List list) {
        long j10;
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new StreamKey(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j11 = 0;
        int i10 = 0;
        while (true) {
            if (i10 >= this.m.size()) {
                break;
            }
            if (((StreamKey) linkedList.peek()).f21778a != i10) {
                long c2 = c(i10);
                if (c2 != -9223372036854775807L) {
                    j11 += c2;
                }
            } else {
                h b7 = b(i10);
                List list2 = b7.f10096c;
                StreamKey streamKey = (StreamKey) linkedList.poll();
                int i11 = streamKey.f21778a;
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    int i12 = streamKey.f21779b;
                    a aVar = (a) list2.get(i12);
                    List list3 = aVar.f10055c;
                    ArrayList arrayList3 = new ArrayList();
                    do {
                        arrayList3.add((m) list3.get(streamKey.f21780c));
                        streamKey = (StreamKey) linkedList.poll();
                        if (streamKey.f21778a != i11) {
                            break;
                        }
                    } while (streamKey.f21779b == i12);
                    j10 = j11;
                    arrayList2.add(new a(aVar.f10053a, aVar.f10054b, arrayList3, aVar.f10056d, aVar.f10057e, aVar.f10058f));
                    if (streamKey.f21778a != i11) {
                        break;
                    }
                    j11 = j10;
                }
                linkedList.addFirst(streamKey);
                arrayList.add(new h(b7.f10094a, b7.f10095b - j10, arrayList2, b7.f10097d));
                j11 = j10;
            }
            i10++;
        }
        long j12 = j11;
        long j13 = this.f10064b;
        return new c(this.f10063a, j13 != -9223372036854775807L ? j13 - j12 : -9223372036854775807L, this.f10065c, this.f10066d, this.f10067e, this.f10068f, this.f10069g, this.f10070h, this.f10074l, this.f10071i, this.f10072j, this.f10073k, arrayList);
    }

    public final h b(int i10) {
        return (h) this.m.get(i10);
    }

    public final long c(int i10) {
        long j10;
        long j11;
        List list = this.m;
        if (i10 == list.size() - 1) {
            j10 = this.f10064b;
            if (j10 == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            j11 = ((h) list.get(i10)).f10095b;
        } else {
            j10 = ((h) list.get(i10 + 1)).f10095b;
            j11 = ((h) list.get(i10)).f10095b;
        }
        return j10 - j11;
    }

    public final long d(int i10) {
        return P.Q(c(i10));
    }
}
