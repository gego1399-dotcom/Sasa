package h0;

import dk.C3010f;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: h0.h0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3487h0 {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f45821a;

    /* renamed from: b, reason: collision with root package name */
    public final int f45822b;

    /* renamed from: c, reason: collision with root package name */
    public int f45823c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f45824d;

    /* renamed from: e, reason: collision with root package name */
    public final y.z f45825e;

    /* renamed from: f, reason: collision with root package name */
    public final Lazy f45826f;

    public C3487h0(int i10, ArrayList arrayList) {
        this.f45821a = arrayList;
        this.f45822b = i10;
        if (i10 < 0) {
            AbstractC3491j0.a("Invalid start index");
        }
        this.f45824d = new ArrayList();
        y.z zVar = new y.z();
        int size = arrayList.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            S s6 = (S) this.f45821a.get(i12);
            int i13 = s6.f45765c;
            int i14 = s6.f45766d;
            zVar.h(i13, new L(i12, i11, i14));
            i11 += i14;
        }
        this.f45825e = zVar;
        this.f45826f = LazyKt.lazy(new C3010f(3, this));
    }

    public final boolean a(int i10, int i11) {
        int i12;
        y.z zVar = this.f45825e;
        L l10 = (L) zVar.b(i10);
        if (l10 == null) {
            return false;
        }
        int i13 = l10.f45736b;
        int i14 = i11 - l10.f45737c;
        l10.f45737c = i11;
        if (i14 == 0) {
            return true;
        }
        Object[] objArr = zVar.f57936c;
        long[] jArr = zVar.f57934a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i15 = 0;
        while (true) {
            long j10 = jArr[i15];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i16 = 8 - ((~(i15 - length)) >>> 31);
                for (int i17 = 0; i17 < i16; i17++) {
                    if ((255 & j10) < 128) {
                        L l11 = (L) objArr[(i15 << 3) + i17];
                        if (l11.f45736b >= i13 && !Intrinsics.areEqual(l11, l10) && (i12 = l11.f45736b + i14) >= 0) {
                            l11.f45736b = i12;
                        }
                    }
                    j10 >>= 8;
                }
                if (i16 != 8) {
                    return true;
                }
            }
            if (i15 == length) {
                return true;
            }
            i15++;
        }
    }
}
