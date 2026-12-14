package Q2;

import G2.e;
import G2.f;
import R2.i;
import R2.l;
import R2.o;
import R2.p;
import V2.B;
import V2.q;
import V2.u;
import V2.z;
import a3.C1120b;
import a3.C1121c;
import android.net.Uri;
import com.google.android.gms.internal.measurement.AbstractC2205j0;
import g3.r;
import hd.J;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import z2.C5398y;

/* loaded from: classes3.dex */
public final class b extends B {
    public final /* synthetic */ int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(C5398y c5398y, r rVar, e eVar, Executor executor, long j10, long j11, int i10) {
        super(c5398y, rVar, eVar, executor, j10, j11);
        this.m = i10;
    }

    public static void h(l lVar, i iVar, HashSet hashSet, ArrayList arrayList) {
        String str = lVar.f13355a;
        long j10 = lVar.f13324h + iVar.f13308e;
        String str2 = iVar.f13310g;
        if (str2 != null) {
            Uri F5 = AbstractC2205j0.F(str, str2);
            if (hashSet.add(F5)) {
                arrayList.add(new z(j10, B.d(F5)));
            }
        }
        arrayList.add(new z(j10, new F2.l(AbstractC2205j0.F(str, iVar.f13304a), iVar.f13312i, iVar.f13313j)));
    }

    @Override // V2.B
    public final ArrayList e(f fVar, q qVar, boolean z5) {
        int i10;
        C1120b[] c1120bArr;
        int i11;
        b bVar = this;
        boolean z6 = z5;
        switch (bVar.m) {
            case 0:
                p pVar = (p) qVar;
                ArrayList arrayList = new ArrayList();
                if (pVar instanceof o) {
                    List list = ((o) pVar).f13347d;
                    for (int i12 = 0; i12 < list.size(); i12++) {
                        arrayList.add(B.d((Uri) list.get(i12)));
                    }
                } else {
                    arrayList.add(B.d(Uri.parse(pVar.f13355a)));
                }
                ArrayList arrayList2 = new ArrayList();
                HashSet hashSet = new HashSet();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    F2.l lVar = (F2.l) it.next();
                    arrayList2.add(new z(0L, lVar));
                    try {
                    } catch (IOException e10) {
                        e = e10;
                    }
                    try {
                        l lVar2 = (l) ((q) bVar.c(new u(bVar, fVar, lVar), z6));
                        J j10 = lVar2.f13332r;
                        long j11 = z6 ? 0L : bVar.f16431a;
                        long j12 = z6 ? -9223372036854775807L : bVar.f16432b;
                        i iVar = null;
                        for (int i13 = 0; i13 < j10.size(); i13++) {
                            i iVar2 = (i) j10.get(i13);
                            long j13 = lVar2.f13324h + iVar2.f13308e;
                            if (j13 + iVar2.f13306c > j11) {
                                if (j12 == -9223372036854775807L || j13 < j11 + j12) {
                                    i iVar3 = iVar2.f13305b;
                                    if (iVar3 != null && iVar3 != iVar) {
                                        h(lVar2, iVar3, hashSet, arrayList2);
                                        iVar = iVar3;
                                    }
                                    h(lVar2, iVar2, hashSet, arrayList2);
                                }
                            }
                        }
                    } catch (IOException e11) {
                        e = e11;
                        if (!z5) {
                            throw e;
                        }
                        bVar = this;
                        z6 = z5;
                    }
                    bVar = this;
                    z6 = z5;
                }
                return arrayList2;
            default:
                C1121c c1121c = (C1121c) qVar;
                ArrayList arrayList3 = new ArrayList();
                long j14 = z6 ? 0L : bVar.f16431a;
                long j15 = z6 ? -9223372036854775807L : bVar.f16432b;
                C1120b[] c1120bArr2 = c1121c.f19764f;
                int length = c1120bArr2.length;
                int i14 = 0;
                while (i14 < length) {
                    C1120b c1120b = c1120bArr2[i14];
                    int i15 = 0;
                    while (true) {
                        androidx.media3.common.b[] bVarArr = c1120b.f19754j;
                        long[] jArr = c1120b.f19757o;
                        if (i15 < bVarArr.length) {
                            int i16 = 0;
                            while (i16 < c1120b.f19755k) {
                                long j16 = jArr[i16];
                                if (c1120b.c(i16) + j16 <= j14) {
                                    c1120bArr = c1120bArr2;
                                    i11 = length;
                                    i10 = i14;
                                } else if (j15 == -9223372036854775807L || j16 < j14 + j15) {
                                    i10 = i14;
                                    c1120bArr = c1120bArr2;
                                    i11 = length;
                                    arrayList3.add(new z(jArr[i16], new F2.l(c1120b.a(i15, i16))));
                                } else {
                                    i15++;
                                    i14 = i14;
                                    c1120bArr2 = c1120bArr2;
                                    length = length;
                                }
                                i16++;
                                i14 = i10;
                                c1120bArr2 = c1120bArr;
                                length = i11;
                            }
                            i15++;
                            i14 = i14;
                            c1120bArr2 = c1120bArr2;
                            length = length;
                        }
                    }
                    i14++;
                }
                return arrayList3;
        }
    }
}
