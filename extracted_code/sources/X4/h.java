package X4;

import D.U;
import O4.J;
import O4.y;
import P4.C0686e;
import P4.InterfaceC0688g;
import P4.K;
import P4.w;
import W4.u;
import android.net.NetworkRequest;
import android.os.Build;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f18280a = {13, 15, 14};

    public static final void a(w wVar, String str) {
        K b7;
        WorkDatabase workDatabase = wVar.f12332c;
        Intrinsics.c(workDatabase, "getWorkDatabase(...)");
        u g8 = workDatabase.g();
        W4.c b8 = workDatabase.b();
        ArrayList f02 = CollectionsKt.f0(str);
        while (!f02.isEmpty()) {
            String str2 = (String) CollectionsKt.m0(f02);
            J b10 = g8.b(str2);
            if (b10 != J.f11081c && b10 != J.f11082d) {
                ((Number) A2.k.O(g8.f17614a, false, true, new U(str2, 3))).intValue();
            }
            f02.addAll(b8.a(str2));
        }
        C0686e c0686e = wVar.f12335f;
        Intrinsics.c(c0686e, "getProcessor(...)");
        synchronized (c0686e.f12287k) {
            y.c().getClass();
            c0686e.f12285i.add(str);
            b7 = c0686e.b(str);
        }
        C0686e.d(b7, 1);
        Iterator it = wVar.f12334e.iterator();
        while (it.hasNext()) {
            ((InterfaceC0688g) it.next()).b(str);
        }
    }

    public static final int[] b(NetworkRequest networkRequest) {
        Intrinsics.d(networkRequest, "<this>");
        if (Build.VERSION.SDK_INT >= 31) {
            return f.a(networkRequest);
        }
        int[] iArr = {17, 5, 2, 10, 29, 19, 3, 32, 7, 4, 12, 36, 23, 0, 33, 20, 11, 13, 18, 21, 15, 35, 34, 8, 1, 25, 14, 16, 6, 9};
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < 30; i10++) {
            int i11 = iArr[i10];
            if (e.b(networkRequest, i11)) {
                arrayList.add(Integer.valueOf(i11));
            }
        }
        return CollectionsKt.F0(arrayList);
    }

    public static final int[] c(NetworkRequest networkRequest) {
        Intrinsics.d(networkRequest, "<this>");
        if (Build.VERSION.SDK_INT >= 31) {
            return f.b(networkRequest);
        }
        int[] iArr = {2, 0, 3, 6, 10, 9, 8, 4, 1, 5};
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < 10; i10++) {
            int i11 = iArr[i10];
            if (e.c(networkRequest, i11)) {
                arrayList.add(Integer.valueOf(i11));
            }
        }
        return CollectionsKt.F0(arrayList);
    }
}
