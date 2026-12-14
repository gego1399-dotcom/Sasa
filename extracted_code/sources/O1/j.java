package O1;

import A0.C0065i;
import C2.AbstractC0211d;
import C2.y;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import z2.C5387m;
import z2.E;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final int f11035a;

    /* renamed from: b, reason: collision with root package name */
    public final List f11036b;

    public j(int i10, List list) {
        this.f11035a = i10;
        this.f11036b = list;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:38:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public R3.G a(int r6, A0.C0065i r7) {
        /*
            Method dump skipped, instructions count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: O1.j.a(int, A0.i):R3.G");
    }

    public List b(C0065i c0065i) {
        String str;
        int i10;
        List list;
        boolean c2 = c(32);
        List list2 = this.f11036b;
        if (c2) {
            return list2;
        }
        y yVar = new y((byte[]) c0065i.f306d);
        while (yVar.a() > 0) {
            int z5 = yVar.z();
            int z6 = yVar.f2400b + yVar.z();
            if (z5 == 134) {
                ArrayList arrayList = new ArrayList();
                int z10 = yVar.z() & 31;
                for (int i11 = 0; i11 < z10; i11++) {
                    String x10 = yVar.x(3, StandardCharsets.UTF_8);
                    int z11 = yVar.z();
                    boolean z12 = (z11 & 128) != 0;
                    if (z12) {
                        i10 = z11 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i10 = 1;
                    }
                    byte z13 = (byte) yVar.z();
                    yVar.N(1);
                    if (z12) {
                        boolean z14 = (z13 & 64) != 0;
                        byte[] bArr = AbstractC0211d.f2328a;
                        list = Collections.singletonList(z14 ? new byte[]{1} : new byte[]{0});
                    } else {
                        list = null;
                    }
                    C5387m c5387m = new C5387m();
                    c5387m.m = E.p(str);
                    c5387m.f58918d = x10;
                    c5387m.f58910J = i10;
                    c5387m.f58928p = list;
                    arrayList.add(new androidx.media3.common.b(c5387m));
                }
                list2 = arrayList;
            }
            yVar.M(z6);
        }
        return list2;
    }

    public boolean c(int i10) {
        return (i10 & this.f11035a) != 0;
    }

    public j() {
        this.f11035a = 1;
        this.f11036b = Collections.singletonList(null);
    }

    public j(ArrayList arrayList) {
        this.f11035a = 0;
        this.f11036b = arrayList;
    }
}
