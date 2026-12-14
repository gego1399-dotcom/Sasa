package h0;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: h0.t, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC3508t {

    /* renamed from: a, reason: collision with root package name */
    public static final C3479d0 f45951a = new C3479d0("provider");

    /* renamed from: b, reason: collision with root package name */
    public static final C3479d0 f45952b = new C3479d0("provider");

    /* renamed from: c, reason: collision with root package name */
    public static final C3479d0 f45953c = new C3479d0("compositionLocalMap");

    /* renamed from: d, reason: collision with root package name */
    public static final C3479d0 f45954d = new C3479d0("providers");

    /* renamed from: e, reason: collision with root package name */
    public static final C3479d0 f45955e = new C3479d0("reference");

    /* renamed from: f, reason: collision with root package name */
    public static final I3.d f45956f = new I3.d(23);

    public static final void a(int i10, int i11, List list) {
        int e10 = e(i10, list);
        if (e10 < 0) {
            e10 = -(e10 + 1);
        }
        while (e10 < list.size() && ((O) list.get(e10)).f45753b < i11) {
        }
    }

    public static final void b(w0 w0Var, ArrayList arrayList, int i10) {
        boolean l10 = w0Var.l(i10);
        int[] iArr = w0Var.f45967b;
        if (l10) {
            arrayList.add(w0Var.n(i10));
            return;
        }
        int i11 = iArr[(i10 * 5) + 3] + i10;
        for (int i12 = i10 + 1; i12 < i11; i12 += iArr[(i12 * 5) + 3]) {
            b(w0Var, arrayList, i12);
        }
    }

    public static final void c(String str) {
        throw new C3496m(A.B.m("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    public static final Void d(String str) {
        throw new C3496m(A.B.m("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    public static final int e(int i10, List list) {
        int size = list.size() - 1;
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) >>> 1;
            int e10 = Intrinsics.e(((O) list.get(i12)).f45753b, i10);
            if (e10 < 0) {
                i11 = i12 + 1;
            } else {
                if (e10 <= 0) {
                    return i12;
                }
                size = i12 - 1;
            }
        }
        return -(i11 + 1);
    }

    public static final void f(A0 a02, int i10, Object obj) {
        int h6 = a02.h(i10);
        Object[] objArr = a02.f45686c;
        Object obj2 = objArr[h6];
        objArr[h6] = C3498n.f45850a;
        if (obj == obj2) {
            return;
        }
        c("Slot table is out of sync (expected " + obj + ", got " + obj2 + ')');
    }
}
