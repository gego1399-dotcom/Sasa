package i5;

import Gl.I;
import Gl.r;
import Vl.C;
import Vl.E;
import java.util.ArrayList;
import kotlin.LazyKt;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final Object f46944a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f46945b;

    /* renamed from: c, reason: collision with root package name */
    public final long f46946c;

    /* renamed from: d, reason: collision with root package name */
    public final long f46947d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f46948e;

    /* renamed from: f, reason: collision with root package name */
    public final r f46949f;

    public b(E e10) {
        j jVar = j.f50884b;
        this.f46944a = LazyKt.a(jVar, new C3698a(this, 0));
        this.f46945b = LazyKt.a(jVar, new C3698a(this, 1));
        this.f46946c = Long.parseLong(e10.a0(Long.MAX_VALUE));
        this.f46947d = Long.parseLong(e10.a0(Long.MAX_VALUE));
        this.f46948e = Integer.parseInt(e10.a0(Long.MAX_VALUE)) > 0;
        int parseInt = Integer.parseInt(e10.a0(Long.MAX_VALUE));
        ArrayList arrayList = new ArrayList(20);
        int i10 = 0;
        while (i10 < parseInt) {
            i10++;
            String a02 = e10.a0(Long.MAX_VALUE);
            int D12 = StringsKt.D1(a02, ':', 0, 6);
            if (D12 == -1) {
                throw new IllegalArgumentException("Unexpected header: ".concat(a02).toString());
            }
            String substring = a02.substring(0, D12);
            Intrinsics.c(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            String name = StringsKt.g2(substring).toString();
            String substring2 = a02.substring(D12 + 1);
            Intrinsics.c(substring2, "this as java.lang.String).substring(startIndex)");
            Intrinsics.d(name, "name");
            Vb.c.h(name);
            Vb.c.j(substring2, name);
            arrayList.add(name);
            arrayList.add(StringsKt.g2(substring2).toString());
        }
        this.f46949f = new r((String[]) arrayList.toArray(new String[0]));
    }

    public final void a(C c2) {
        c2.Q0(this.f46946c);
        c2.writeByte(10);
        c2.Q0(this.f46947d);
        c2.writeByte(10);
        c2.Q0(this.f46948e ? 1L : 0L);
        c2.writeByte(10);
        r rVar = this.f46949f;
        c2.Q0(rVar.size());
        c2.writeByte(10);
        int size = rVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            c2.m0(rVar.n(i10));
            c2.m0(": ");
            c2.m0(rVar.t(i10));
            c2.writeByte(10);
        }
    }

    public b(I i10) {
        j jVar = j.f50884b;
        this.f46944a = LazyKt.a(jVar, new C3698a(this, 0));
        this.f46945b = LazyKt.a(jVar, new C3698a(this, 1));
        this.f46946c = i10.f5862k;
        this.f46947d = i10.f5863l;
        this.f46948e = i10.f5856e != null;
        this.f46949f = i10.f5857f;
    }
}
