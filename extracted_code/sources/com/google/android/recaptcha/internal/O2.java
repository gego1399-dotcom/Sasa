package com.google.android.recaptcha.internal;

import B.C0134f;
import android.app.Application;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import xj.C5218b;

/* loaded from: classes3.dex */
public final class O2 extends B2 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f31883b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f31884c;

    /* renamed from: d, reason: collision with root package name */
    public Object f31885d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f31886e;

    public O2(Application application, Qf.c cVar) {
        this.f31883b = 0;
        this.f31884c = application;
        this.f31886e = cVar;
    }

    public static final V1 g(Ve.a aVar, Z2 z22) {
        T1 C9 = V1.C();
        C9.b();
        ((V1) C9.f31925b).I();
        int i10 = z22.f32143a;
        byte[] byteArray = BigInteger.valueOf(i10).toByteArray();
        C c2 = E.f31594b;
        C J10 = E.J(0, byteArray.length, byteArray);
        C9.b();
        ((V1) C9.f31925b).H(J10);
        if (z22 instanceof W2) {
            byte[] w6 = aVar.w(i10, ((W2) z22).f32112b.d());
            C J11 = E.J(0, w6.length, w6);
            C9.b();
            ((V1) C9.f31925b).F(J11);
        } else {
            if (!(z22 instanceof V2)) {
                throw new NoWhenBranchMatchedException();
            }
            byte[] w10 = aVar.w(i10, ((V2) z22).f32092b.d());
            C J12 = E.J(0, w10.length, w10);
            C9.b();
            ((V1) C9.f31925b).G(J12);
        }
        return (V1) C9.e();
    }

    @Override // com.google.android.recaptcha.internal.B2
    public final C2557u4 a(C2554u1 c2554u1) {
        switch (this.f31883b) {
            case 0:
                return new C2557u4(new N2(this, c2554u1, null));
            default:
                return new C2557u4(new A.F(c2554u1, this, (Continuation) null, 23));
        }
    }

    @Override // com.google.android.recaptcha.internal.B2
    public final C2557u4 b(String str, C2501o1 c2501o1) {
        switch (this.f31883b) {
            case 0:
                return new C2557u4(new M2(this, c2501o1, str, null));
            default:
                return new C2557u4(new C0134f(this, str, c2501o1, (Continuation) null, 16));
        }
    }

    @Override // com.google.android.recaptcha.internal.B2
    public final Object c(String str) {
        switch (this.f31883b) {
            case 0:
                G1 w6 = I1.w();
                w6.g(str);
                return w6.e();
            default:
                return f(str);
        }
    }

    @Override // com.google.android.recaptcha.internal.B2
    public final int d() {
        switch (this.f31883b) {
            case 0:
                return 39;
            default:
                return 34;
        }
    }

    @Override // com.google.android.recaptcha.internal.B2
    public final int e() {
        switch (this.f31883b) {
            case 0:
                return 40;
            default:
                return 35;
        }
    }

    public I1 f(String str) {
        Map map;
        int collectionSizeOrDefault;
        int collectionSizeOrDefault2;
        List list = (List) ((LinkedHashMap) this.f31886e).remove(str);
        E e10 = (E) this.f31885d;
        if (e10 == null) {
            e10 = null;
        }
        Ve.a aVar = new Ve.a(e10);
        if (list != null) {
            List<Z2> list2 = list;
            collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
            int l10 = kotlin.collections.z.l(collectionSizeOrDefault2);
            if (l10 < 16) {
                l10 = 16;
            }
            map = new LinkedHashMap(l10);
            for (Z2 z22 : list2) {
                map.put(Integer.valueOf(z22.f32143a), z22);
            }
        } else {
            map = kotlin.collections.t.f50853a;
        }
        W1 z5 = X1.z();
        z5.b();
        ((X1) z5.f31925b).A(str);
        List list3 = (List) this.f31884c;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list3) {
            if (((Y2) obj).d()) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Y2 y22 = (Y2) it.next();
            if (!map.containsKey(Integer.valueOf(y22.b()))) {
                int b7 = y22.b();
                Z1 w6 = C2376a2.w();
                w6.b();
                ((C2376a2) w6.f31925b).x(b7);
                w6.b();
                ((C2376a2) w6.f31925b).y(13);
                w6.b();
                ((C2376a2) w6.f31925b).z(27);
                V1 g8 = g(aVar, new V2(b7, (C2376a2) w6.e()));
                z5.b();
                ((X1) z5.f31925b).B(g8);
            }
        }
        Collection values = map.values();
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(values, 10);
        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
        Iterator it2 = values.iterator();
        while (it2.hasNext()) {
            arrayList2.add(g(aVar, (Z2) it2.next()));
        }
        z5.b();
        ((X1) z5.f31925b).C(arrayList2);
        X1 x12 = (X1) z5.e();
        G1 w10 = I1.w();
        w10.g(str);
        C2599z1 w11 = A1.w();
        w11.b();
        ((A1) w11.f31925b).x(x12);
        C J10 = E.J(0, 12, (byte[]) aVar.f17034c);
        w11.b();
        ((A1) w11.f31925b).y(J10);
        w10.b();
        ((I1) w10.f31925b).A((A1) w11.e());
        return (I1) w10.e();
    }

    public O2(C5218b c5218b) {
        this.f31883b = 1;
        this.f31884c = c5218b;
        this.f31886e = new LinkedHashMap();
    }
}
