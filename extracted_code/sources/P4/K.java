package P4;

import D.U;
import O4.C0635b;
import O4.C0641h;
import android.content.Context;
import androidx.work.impl.WorkDatabase;
import dl.C3064r0;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class K {

    /* renamed from: a, reason: collision with root package name */
    public final W4.o f12246a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f12247b;

    /* renamed from: c, reason: collision with root package name */
    public final String f12248c;

    /* renamed from: d, reason: collision with root package name */
    public final Bd.o f12249d;

    /* renamed from: e, reason: collision with root package name */
    public final Y4.b f12250e;

    /* renamed from: f, reason: collision with root package name */
    public final C0635b f12251f;

    /* renamed from: g, reason: collision with root package name */
    public final O4.A f12252g;

    /* renamed from: h, reason: collision with root package name */
    public final V4.a f12253h;

    /* renamed from: i, reason: collision with root package name */
    public final WorkDatabase f12254i;

    /* renamed from: j, reason: collision with root package name */
    public final W4.u f12255j;

    /* renamed from: k, reason: collision with root package name */
    public final W4.c f12256k;

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList f12257l;
    public final String m;
    public final C3064r0 n;

    public K(D d7) {
        W4.o oVar = d7.f12233e;
        this.f12246a = oVar;
        this.f12247b = d7.f12235g;
        String str = oVar.f17583a;
        this.f12248c = str;
        this.f12249d = d7.f12236h;
        this.f12250e = d7.f12230b;
        C0635b c0635b = d7.f12229a;
        this.f12251f = c0635b;
        this.f12252g = c0635b.f11102d;
        this.f12253h = d7.f12231c;
        WorkDatabase workDatabase = d7.f12232d;
        this.f12254i = workDatabase;
        this.f12255j = workDatabase.g();
        this.f12256k = workDatabase.b();
        ArrayList arrayList = d7.f12234f;
        this.f12257l = arrayList;
        this.m = A.B.q(Rh.C.v("Work [ id=", str, ", tags={ "), CollectionsKt.T(arrayList, ",", null, null, null, 62), " } ]");
        this.n = dl.J.c();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(final P4.K r20, Cj.c r21) {
        /*
            Method dump skipped, instructions count: 565
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: P4.K.a(P4.K, Cj.c):java.lang.Object");
    }

    public final void b(int i10) {
        O4.J j10 = O4.J.f11079a;
        W4.u uVar = this.f12255j;
        String str = this.f12248c;
        uVar.h(j10, str);
        this.f12252g.getClass();
        uVar.g(System.currentTimeMillis(), str);
        uVar.f(this.f12246a.f17601v, str);
        uVar.e(-1L, str);
        uVar.i(i10, str);
    }

    public final void c() {
        this.f12252g.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        W4.u uVar = this.f12255j;
        String str = this.f12248c;
        uVar.g(currentTimeMillis, str);
        uVar.h(O4.J.f11079a, str);
        uVar.getClass();
        ((Number) A2.k.O(uVar.f17614a, false, true, new U(str, 4))).intValue();
        uVar.f(this.f12246a.f17601v, str);
        uVar.getClass();
        A2.k.O(uVar.f17614a, false, true, new U(str, 5));
        uVar.e(-1L, str);
    }

    public final void d(O4.w result) {
        Intrinsics.d(result, "result");
        String str = this.f12248c;
        ArrayList f02 = CollectionsKt.f0(str);
        while (true) {
            boolean isEmpty = f02.isEmpty();
            W4.u uVar = this.f12255j;
            if (isEmpty) {
                C0641h a2 = ((O4.t) result).a();
                Intrinsics.c(a2, "getOutputData(...)");
                uVar.f(this.f12246a.f17601v, str);
                uVar.getClass();
                A2.k.O(uVar.f17614a, false, true, new C5.q(8, str, (Object) a2));
                return;
            }
            String str2 = (String) CollectionsKt.m0(f02);
            if (uVar.b(str2) != O4.J.f11084f) {
                uVar.h(O4.J.f11082d, str2);
            }
            f02.addAll(this.f12256k.a(str2));
        }
    }
}
