package f3;

import C2.AbstractC0209b;
import C2.P;
import P4.y;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import c3.n0;
import de.C2960k;
import hd.C3589v;
import hd.J;
import hd.k0;
import hd.l0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.RandomAccess;
import z2.C5379e;
import z2.C5389o;
import z2.S;
import z2.T;
import z2.W;

/* loaded from: classes.dex */
public final class q extends v {

    /* renamed from: k, reason: collision with root package name */
    public static final k0 f44516k = new C3589v(new O1.b(5));

    /* renamed from: c, reason: collision with root package name */
    public final Object f44517c;

    /* renamed from: d, reason: collision with root package name */
    public final Context f44518d;

    /* renamed from: e, reason: collision with root package name */
    public final s f44519e;

    /* renamed from: f, reason: collision with root package name */
    public C3269j f44520f;

    /* renamed from: g, reason: collision with root package name */
    public Thread f44521g;

    /* renamed from: h, reason: collision with root package name */
    public l f44522h;

    /* renamed from: i, reason: collision with root package name */
    public C5379e f44523i;

    /* renamed from: j, reason: collision with root package name */
    public Boolean f44524j;

    public q(W w6, s sVar, Context context) {
        this.f44517c = new Object();
        this.f44518d = context != null ? context.getApplicationContext() : null;
        this.f44519e = sVar;
        if (w6 instanceof C3269j) {
            this.f44520f = (C3269j) w6;
        } else {
            C3269j c3269j = C3269j.f44473G;
            c3269j.getClass();
            C3268i c3268i = new C3268i(c3269j);
            c3268i.b(w6);
            this.f44520f = new C3269j(c3268i);
        }
        this.f44523i = C5379e.f58880c;
        if (this.f44520f.f44475B && context == null) {
            AbstractC0209b.g("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    public static int d(androidx.media3.common.b bVar, J j10) {
        for (int i10 = 0; i10 < j10.size(); i10++) {
            for (int i11 = 0; i11 < bVar.f21799c.size(); i11++) {
                if (((C5389o) bVar.f21799c.get(i11)).f58939b.equals(j10.get(i10))) {
                    return i10;
                }
            }
        }
        return Integer.MAX_VALUE;
    }

    public static void e(n0 n0Var, C3269j c3269j, HashMap hashMap) {
        T t9;
        for (int i10 = 0; i10 < n0Var.f23489a; i10++) {
            T t10 = (T) c3269j.f58853v.get(n0Var.a(i10));
            if (t10 != null && ((t9 = (T) hashMap.get(Integer.valueOf(t10.a()))) == null || (t9.f58813b.isEmpty() && !t10.f58813b.isEmpty()))) {
                hashMap.put(Integer.valueOf(t10.a()), t10);
            }
        }
    }

    public static int f(androidx.media3.common.b bVar, String str, boolean z5) {
        if (!TextUtils.isEmpty(str) && str.equals(bVar.f21800d)) {
            return 4;
        }
        String i10 = i(str);
        String i11 = i(bVar.f21800d);
        if (i11 == null || i10 == null) {
            return (z5 && i11 == null) ? 1 : 0;
        }
        if (i11.startsWith(i10) || i10.startsWith(i11)) {
            return 3;
        }
        String str2 = P.f2293a;
        return i11.split("-", 2)[0].equals(i10.split("-", 2)[0]) ? 2 : 0;
    }

    public static String i(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    public static Pair j(int i10, u uVar, int[][][] iArr, n nVar, Comparator comparator) {
        int i11;
        RandomAccess randomAccess;
        u uVar2 = uVar;
        ArrayList arrayList = new ArrayList();
        int a2 = uVar2.a();
        int i12 = 0;
        while (i12 < a2) {
            if (i10 == uVar2.b(i12)) {
                n0 c2 = uVar2.c(i12);
                for (int i13 = 0; i13 < c2.f23489a; i13++) {
                    S a10 = c2.a(i13);
                    l0 c4 = nVar.c(i12, a10, iArr[i12][i13]);
                    int i14 = a10.f58807a;
                    boolean[] zArr = new boolean[i14];
                    int i15 = 0;
                    while (i15 < i14) {
                        o oVar = (o) c4.get(i15);
                        int a11 = oVar.a();
                        if (zArr[i15] || a11 == 0) {
                            i11 = a2;
                        } else {
                            if (a11 == 1) {
                                randomAccess = J.H(oVar);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(oVar);
                                int i16 = i15 + 1;
                                while (i16 < i14) {
                                    o oVar2 = (o) c4.get(i16);
                                    int i17 = a2;
                                    if (oVar2.a() == 2 && oVar.b(oVar2)) {
                                        arrayList2.add(oVar2);
                                        zArr[i16] = true;
                                    }
                                    i16++;
                                    a2 = i17;
                                }
                                randomAccess = arrayList2;
                            }
                            i11 = a2;
                            arrayList.add(randomAccess);
                        }
                        i15++;
                        a2 = i11;
                    }
                }
            }
            i12++;
            uVar2 = uVar;
            a2 = a2;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i18 = 0; i18 < list.size(); i18++) {
            iArr2[i18] = ((o) list.get(i18)).f44498c;
        }
        o oVar3 = (o) list.get(0);
        return Pair.create(new r(oVar3.f44497b, iArr2), Integer.valueOf(oVar3.f44496a));
    }

    @Override // f3.v
    public final void a() {
        l lVar;
        synchronized (this.f44517c) {
            try {
                Thread thread = this.f44521g;
                if (thread != null) {
                    y.w("DefaultTrackSelector is accessed on the wrong thread.", thread == Thread.currentThread());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (Build.VERSION.SDK_INT >= 32 && (lVar = this.f44522h) != null) {
            lVar.e();
            this.f44522h = null;
        }
        this.f44533a = null;
        this.f44534b = null;
    }

    @Override // f3.v
    public final void c(W w6) {
        if (w6 instanceof C3269j) {
            k((C3269j) w6);
        }
        C3268i c3268i = new C3268i(g());
        c3268i.b(w6);
        k(new C3269j(c3268i));
    }

    public final C3269j g() {
        C3269j c3269j;
        synchronized (this.f44517c) {
            c3269j = this.f44520f;
        }
        return c3269j;
    }

    public final void h() {
        boolean z5;
        w wVar;
        l lVar;
        synchronized (this.f44517c) {
            try {
                z5 = this.f44520f.f44475B && Build.VERSION.SDK_INT >= 32 && (lVar = this.f44522h) != null && lVar.d();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (!z5 || (wVar = this.f44533a) == null) {
            return;
        }
        wVar.a();
    }

    public final void k(C3269j c3269j) {
        boolean equals;
        synchronized (this.f44517c) {
            equals = this.f44520f.equals(c3269j);
            this.f44520f = c3269j;
        }
        if (equals) {
            return;
        }
        if (c3269j.f44475B && this.f44518d == null) {
            AbstractC0209b.g("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
        w wVar = this.f44533a;
        if (wVar != null) {
            wVar.a();
        }
    }

    public q(Context context) {
        this(C3269j.f44473G, new C2960k(9), context);
    }
}
