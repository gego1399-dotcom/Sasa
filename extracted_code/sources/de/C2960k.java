package de;

import android.graphics.Typeface;
import android.os.SystemClock;
import com.google.android.gms.internal.measurement.AbstractC2205j0;
import com.huawei.hms.android.HwBuildEx;
import e8.C3188a;
import f3.C3261b;
import ge.InterfaceC3372a;
import h3.AbstractC3545b;
import hd.l0;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import rh.InterfaceC4723b;

/* renamed from: de.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C2960k implements Yd.o, ge.g, Aj.j, InterfaceC4723b, f3.s, g3.q, InterfaceC3372a, gf.d, h1.x, h1.y, g3.l, i5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42407a;

    public /* synthetic */ C2960k(int i10) {
        this.f42407a = i10;
    }

    public static Typeface l(String str, h1.s sVar, int i10) {
        if (i10 == 0 && Intrinsics.areEqual(sVar, h1.s.f46066f) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        int v10 = AbstractC2205j0.v(sVar, i10);
        return (str == null || str.length() == 0) ? Typeface.defaultFromStyle(v10) : Typeface.create(str, v10);
    }

    @Override // g3.q
    public void a() {
    }

    @Override // g3.l
    public void b() {
        synchronized (AbstractC3545b.f46134a) {
            Object obj = AbstractC3545b.f46135b;
            synchronized (obj) {
                if (AbstractC3545b.f46136c) {
                    return;
                }
                long a2 = AbstractC3545b.a();
                synchronized (obj) {
                    SystemClock.elapsedRealtime();
                    AbstractC3545b.f46137d = a2;
                    AbstractC3545b.f46136c = true;
                }
            }
        }
    }

    @Override // h1.y
    public Typeface c(h1.s sVar, int i10) {
        return l(null, sVar, i10);
    }

    @Override // h1.y
    public Typeface d(h1.u uVar, h1.s sVar, int i10) {
        String str = uVar.f46073f;
        int i11 = sVar.f46071a / 100;
        if (i11 >= 0 && i11 < 2) {
            str = str.concat("-thin");
        } else if (2 <= i11 && i11 < 4) {
            str = str.concat("-light");
        } else if (i11 != 4) {
            if (i11 == 5) {
                str = str.concat("-medium");
            } else if ((6 > i11 || i11 >= 8) && 8 <= i11 && i11 < 11) {
                str = str.concat("-black");
            }
        }
        Typeface typeface = null;
        if (str.length() != 0) {
            Typeface l10 = l(str, sVar, i10);
            if (!Intrinsics.areEqual(l10, Typeface.create(Typeface.DEFAULT, AbstractC2205j0.v(sVar, i10))) && !Intrinsics.areEqual(l10, l(null, sVar, i10))) {
                typeface = l10;
            }
        }
        return typeface == null ? l(uVar.f46073f, sVar, i10) : typeface;
    }

    @Override // i5.f
    public boolean e() {
        return true;
    }

    @Override // Yd.o
    public void f(Yd.b bVar) {
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ed  */
    @Override // gf.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public kf.C4039b g(java.lang.String r21, int r22, java.util.EnumMap r23) {
        /*
            Method dump skipped, instructions count: 1326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: de.C2960k.g(java.lang.String, int, java.util.EnumMap):kf.b");
    }

    @Override // wj.InterfaceC5121a
    public Object get() {
        C3188a c3188a = new C3188a();
        c3188a.f43998a = CollectionsKt.emptyList();
        c3188a.f43999b = CollectionsKt.emptyList();
        return c3188a;
    }

    @Override // ge.g
    public boolean h(Object obj) {
        switch (this.f42407a) {
            case 1:
                ((I) obj).getClass();
                return true;
            case 11:
                return !((Boolean) obj).booleanValue();
            case 12:
                return ((Boolean) obj).booleanValue();
            case 13:
                fe.d dVar = (fe.d) ((Map) obj).get(ie.f.f47148i);
                return dVar != null && dVar.f44685d;
            case 14:
                fe.d dVar2 = (fe.d) ((Map) obj).get(ie.f.f47148i);
                return dVar2 != null && dVar2.f44686e;
            case 15:
                return !((fe.d) obj).f44686e;
            case 16:
                return ((fe.d) obj).f44686e;
            default:
                return true;
        }
    }

    @Override // f3.s
    public f3.t[] i(f3.r[] rVarArr, g3.d dVar) {
        f3.t c3261b;
        l0 v10 = C3261b.v(rVarArr);
        f3.t[] tVarArr = new f3.t[rVarArr.length];
        for (int i10 = 0; i10 < rVarArr.length; i10++) {
            f3.r rVar = rVarArr[i10];
            if (rVar != null) {
                int[] iArr = rVar.f44526b;
                if (iArr.length != 0) {
                    if (iArr.length == 1) {
                        c3261b = new V2.e(rVar.f44525a, iArr[0]);
                    } else {
                        long j10 = 25000;
                        c3261b = new C3261b(rVar.f44525a, iArr, dVar, HwBuildEx.VersionCodes.CUR_DEVELOPMENT, j10, j10, (hd.J) v10.get(i10));
                    }
                    tVarArr[i10] = c3261b;
                }
            }
        }
        return tVarArr;
    }

    @Override // Yd.o
    public void j(Yd.c cVar) {
    }

    @Override // g3.l
    public void k() {
    }

    public boolean m(CharSequence charSequence) {
        return charSequence instanceof P1.d;
    }

    @Override // ge.InterfaceC3372a
    public long millis() {
        return System.currentTimeMillis();
    }

    @Override // i5.f
    public void shutdown() {
    }
}
