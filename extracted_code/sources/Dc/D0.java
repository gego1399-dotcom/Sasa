package dc;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.recaptcha.internal.I7;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public final class D0 extends AbstractC2947z0 {

    /* renamed from: b, reason: collision with root package name */
    public static final D0 f41904b = new D0(0);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41905a;

    public /* synthetic */ D0(int i10) {
        this.f41905a = i10;
    }

    @Override // dc.AbstractC2947z0
    public final j1 b(I7 i72, j1... j1VarArr) {
        int i10;
        j1 j1Var;
        int i11;
        j1 j1Var2;
        int i12;
        char c2;
        int i13;
        j1 j1Var3;
        j1 j1Var4;
        int i14;
        char c4;
        int i15;
        n1 n1Var;
        int i16 = this.f41905a;
        int i17 = -1;
        j1 j1Var5 = o1.f42197h;
        int i18 = 3;
        char c10 = 2;
        char c11 = 1;
        int i19 = 0;
        switch (i16) {
            case 0:
                Preconditions.checkArgument(true);
                Preconditions.checkArgument(j1VarArr.length == 2);
                j1 j1Var6 = j1VarArr[0];
                j1 j1Var7 = j1VarArr[1];
                Preconditions.checkArgument(!AbstractC2931r0.O(j1Var6));
                Preconditions.checkArgument(!AbstractC2931r0.O(j1Var7));
                String D10 = AbstractC2931r0.D(j1Var7);
                if (j1Var6 instanceof p1) {
                    if ("length".equals(D10)) {
                        return new l1(Boolean.TRUE);
                    }
                    double u = AbstractC2931r0.u(j1Var7);
                    if (u == Math.floor(u)) {
                        int i20 = (int) u;
                        if (D10.equals(Integer.toString(i20)) && i20 >= 0 && i20 < ((p1) j1Var6).f42209b.size()) {
                            return new l1(Boolean.TRUE);
                        }
                    }
                } else if (j1Var6 instanceof s1) {
                    if ("length".equals(D10)) {
                        return new l1(Boolean.TRUE);
                    }
                    double u6 = AbstractC2931r0.u(j1Var7);
                    if (u6 == Math.floor(u6)) {
                        int i21 = (int) u6;
                        if (D10.equals(Integer.toString(i21)) && i21 >= 0 && i21 < ((s1) j1Var6).f42259b.length()) {
                            return new l1(Boolean.TRUE);
                        }
                    }
                    return new l1(Boolean.FALSE);
                }
                Map map = j1Var6.f42138a;
                return new l1(Boolean.valueOf(map != null && map.containsKey(D10)));
            case 1:
                Preconditions.checkNotNull(j1VarArr);
                Preconditions.checkArgument(j1VarArr.length > 0);
                Preconditions.checkArgument(j1VarArr[0] instanceof p1);
                p1 p1Var = (p1) j1VarArr[0];
                ArrayList arrayList = new ArrayList();
                Iterator it = p1Var.f42209b.iterator();
                while (it.hasNext()) {
                    arrayList.add((j1) it.next());
                }
                for (int i22 = 1; i22 < j1VarArr.length; i22++) {
                    j1 j1Var8 = j1VarArr[i22];
                    if (j1Var8 instanceof p1) {
                        Iterator it2 = ((p1) j1Var8).f42209b.iterator();
                        while (it2.hasNext()) {
                            arrayList.add((j1) it2.next());
                        }
                    } else {
                        arrayList.add(j1Var8);
                    }
                }
                return new p1(arrayList);
            case 2:
                Preconditions.checkNotNull(j1VarArr);
                Preconditions.checkArgument(j1VarArr.length == 2);
                Preconditions.checkArgument(j1VarArr[0] instanceof p1);
                Preconditions.checkArgument(j1VarArr[1] instanceof n1);
                p1 p1Var2 = (p1) j1VarArr[0];
                n1 n1Var2 = (n1) j1VarArr[1];
                ArrayList arrayList2 = p1Var2.f42209b;
                int size = arrayList2.size();
                boolean z5 = true;
                for (int i23 = 0; z5 && i23 < size && i23 < p1Var2.f42209b.size(); i23++) {
                    if (p1Var2.j(i23)) {
                        z5 &= AbstractC2931r0.r(n1Var2.f42188b.a(i72, (j1) arrayList2.get(i23), new m1(Double.valueOf(i23)), p1Var2));
                    }
                }
                return new l1(Boolean.valueOf(z5));
            case 3:
                Preconditions.checkNotNull(j1VarArr);
                Preconditions.checkArgument(j1VarArr.length == 2);
                Preconditions.checkArgument(j1VarArr[0] instanceof p1);
                Preconditions.checkArgument(j1VarArr[1] instanceof n1);
                p1 p1Var3 = (p1) j1VarArr[0];
                n1 n1Var3 = (n1) j1VarArr[1];
                ArrayList arrayList3 = p1Var3.f42209b;
                int size2 = arrayList3.size();
                ArrayList arrayList4 = new ArrayList();
                for (int i24 = 0; i24 < size2 && i24 < p1Var3.f42209b.size(); i24++) {
                    if (p1Var3.j(i24) && AbstractC2931r0.r(n1Var3.f42188b.a(i72, (j1) arrayList3.get(i24), new m1(Double.valueOf(i24)), p1Var3))) {
                        arrayList4.add((j1) arrayList3.get(i24));
                    }
                }
                return new p1(arrayList4);
            case 4:
                Preconditions.checkNotNull(j1VarArr);
                Preconditions.checkArgument(j1VarArr.length == 2);
                Preconditions.checkArgument(j1VarArr[0] instanceof p1);
                Preconditions.checkArgument(j1VarArr[1] instanceof n1);
                p1 p1Var4 = (p1) j1VarArr[0];
                n1 n1Var4 = (n1) j1VarArr[1];
                ArrayList arrayList5 = p1Var4.f42209b;
                int size3 = arrayList5.size();
                for (int i25 = 0; i25 < size3 && i25 < p1Var4.f42209b.size(); i25++) {
                    if (p1Var4.j(i25)) {
                        n1Var4.f42188b.a(i72, (j1) arrayList5.get(i25), new m1(Double.valueOf(i25)), p1Var4);
                    }
                }
                return j1Var5;
            case 5:
                Preconditions.checkNotNull(j1VarArr);
                Preconditions.checkArgument(j1VarArr.length > 0 && j1VarArr.length <= 3);
                Preconditions.checkArgument(j1VarArr[0] instanceof p1);
                p1 p1Var5 = (p1) j1VarArr[0];
                j1 j1Var9 = j1VarArr.length < 2 ? j1Var5 : j1VarArr[1];
                j1 j1Var10 = j1VarArr.length < 3 ? j1Var5 : j1VarArr[2];
                ArrayList arrayList6 = p1Var5.f42209b;
                int size4 = arrayList6.size();
                if (j1Var10 != j1Var5) {
                    int z6 = (int) AbstractC2931r0.z(j1Var10);
                    i10 = z6 < 0 ? Math.max(size4 - Math.abs(z6), 0) : z6;
                } else {
                    i10 = 0;
                }
                while (true) {
                    if (i10 < size4) {
                        if (p1Var5.j(i10) && AbstractC2931r0.E(j1Var9, (j1) arrayList6.get(i10))) {
                            i17 = i10;
                        } else {
                            i10++;
                        }
                    }
                }
                return new m1(Double.valueOf(i17));
            case 6:
                Preconditions.checkNotNull(j1VarArr);
                Preconditions.checkArgument(j1VarArr.length == 1 || j1VarArr.length == 2);
                Preconditions.checkArgument(j1VarArr[0] instanceof p1);
                ArrayList arrayList7 = ((p1) j1VarArr[0]).f42209b;
                j1 j1Var11 = j1VarArr.length < 2 ? j1Var5 : j1VarArr[1];
                String D11 = j1Var11 == j1Var5 ? "," : AbstractC2931r0.D(j1Var11);
                ArrayList arrayList8 = new ArrayList();
                Iterator it3 = arrayList7.iterator();
                while (it3.hasNext()) {
                    j1 j1Var12 = (j1) it3.next();
                    if (j1Var12 == o1.f42196g || j1Var12 == j1Var5) {
                        arrayList8.add("");
                    } else {
                        arrayList8.add(AbstractC2931r0.D(j1Var12));
                    }
                }
                return new s1(TextUtils.join(D11, arrayList8));
            case 7:
                Preconditions.checkNotNull(j1VarArr);
                Preconditions.checkArgument(j1VarArr.length > 0 && j1VarArr.length <= 3);
                Preconditions.checkArgument(j1VarArr[0] instanceof p1);
                p1 p1Var6 = (p1) j1VarArr[0];
                if (j1VarArr.length >= 2) {
                    j1Var5 = j1VarArr[1];
                }
                ArrayList arrayList9 = p1Var6.f42209b;
                int size5 = arrayList9.size();
                int i26 = size5 - 1;
                if (j1VarArr.length == 3) {
                    int z10 = (int) AbstractC2931r0.z(j1VarArr[2]);
                    i26 = z10 < 0 ? size5 - Math.abs(z10) : Math.min(z10, i26);
                }
                while (true) {
                    if (i26 >= 0) {
                        if (p1Var6.j(i26) && AbstractC2931r0.E(j1Var5, (j1) arrayList9.get(i26))) {
                            i17 = i26;
                        } else {
                            i26--;
                        }
                    }
                }
                return new m1(Double.valueOf(i17));
            case 8:
                int i27 = 3;
                Preconditions.checkNotNull(j1VarArr);
                Preconditions.checkArgument(j1VarArr.length == 2);
                Preconditions.checkArgument(j1VarArr[0] instanceof p1);
                Preconditions.checkArgument(j1VarArr[1] instanceof n1);
                p1 p1Var7 = (p1) j1VarArr[0];
                n1 n1Var5 = (n1) j1VarArr[1];
                ArrayList arrayList10 = p1Var7.f42209b;
                int size6 = arrayList10.size();
                ArrayList arrayList11 = new ArrayList();
                int i28 = 0;
                while (i28 < size6 && i28 < p1Var7.f42209b.size()) {
                    if (p1Var7.j(i28)) {
                        InterfaceC2945y0 interfaceC2945y0 = n1Var5.f42188b;
                        j1 j1Var13 = (j1) arrayList10.get(i28);
                        m1 m1Var = new m1(Double.valueOf(i28));
                        j1[] j1VarArr2 = new j1[i27];
                        j1VarArr2[0] = j1Var13;
                        j1VarArr2[1] = m1Var;
                        j1VarArr2[2] = p1Var7;
                        j1Var = interfaceC2945y0.a(i72, j1VarArr2);
                        Preconditions.checkState(!AbstractC2931r0.O(j1Var));
                    } else {
                        j1Var = null;
                    }
                    arrayList11.add(j1Var);
                    i28++;
                    i27 = 3;
                }
                return new p1(arrayList11);
            case 9:
                Preconditions.checkNotNull(j1VarArr);
                Preconditions.checkArgument(j1VarArr.length == 1);
                Preconditions.checkArgument(j1VarArr[0] instanceof p1);
                ArrayList arrayList12 = ((p1) j1VarArr[0]).f42209b;
                return !arrayList12.isEmpty() ? (j1) arrayList12.remove(arrayList12.size() - 1) : j1Var5;
            case 10:
                Preconditions.checkNotNull(j1VarArr);
                Preconditions.checkArgument(j1VarArr.length > 0);
                Preconditions.checkArgument(j1VarArr[0] instanceof p1);
                p1 p1Var8 = (p1) j1VarArr[0];
                int size7 = p1Var8.f42209b.size();
                p1Var8.h((j1VarArr.length + size7) - 1);
                for (int i29 = 1; i29 < j1VarArr.length; i29++) {
                    j1 j1Var14 = j1VarArr[i29];
                    ArrayList arrayList13 = p1Var8.f42209b;
                    if (size7 < 0) {
                        throw new IndexOutOfBoundsException();
                    }
                    if (size7 >= arrayList13.size()) {
                        p1Var8.h(size7 + 1);
                    }
                    arrayList13.set(size7, j1Var14);
                    size7++;
                }
                return new m1(Double.valueOf(size7));
            case 11:
                Preconditions.checkNotNull(j1VarArr);
                Preconditions.checkArgument(j1VarArr.length == 2 || j1VarArr.length == 3);
                Preconditions.checkArgument(j1VarArr[0] instanceof p1);
                Preconditions.checkArgument(j1VarArr[1] instanceof n1);
                p1 p1Var9 = (p1) j1VarArr[0];
                n1 n1Var6 = (n1) j1VarArr[1];
                ArrayList arrayList14 = p1Var9.f42209b;
                int size8 = arrayList14.size();
                if (j1VarArr.length == 3) {
                    j1Var2 = j1VarArr[2];
                    i11 = 0;
                } else {
                    Preconditions.checkState(size8 > 0);
                    j1 i30 = p1Var9.i(0);
                    int i31 = 0;
                    while (true) {
                        if (i31 >= size8) {
                            i11 = 1;
                        } else if (p1Var9.j(i31)) {
                            i30 = p1Var9.i(i31);
                            i11 = i31 + 1;
                        } else {
                            i31++;
                        }
                    }
                    Preconditions.checkState(i31 < size8);
                    j1Var2 = i30;
                }
                while (i11 < size8 && i11 < p1Var9.f42209b.size()) {
                    if (p1Var9.j(i11)) {
                        InterfaceC2945y0 interfaceC2945y02 = n1Var6.f42188b;
                        j1 j1Var15 = (j1) arrayList14.get(i11);
                        i12 = i18;
                        c2 = c10;
                        m1 m1Var2 = new m1(Double.valueOf(i11));
                        j1[] j1VarArr3 = new j1[4];
                        j1VarArr3[0] = j1Var2;
                        j1VarArr3[1] = j1Var15;
                        j1VarArr3[c2] = m1Var2;
                        j1VarArr3[i12] = p1Var9;
                        j1Var2 = interfaceC2945y02.a(i72, j1VarArr3);
                    } else {
                        i12 = i18;
                        c2 = c10;
                    }
                    i11++;
                    i18 = i12;
                    c10 = c2;
                }
                return j1Var2;
            case 12:
                Preconditions.checkNotNull(j1VarArr);
                Preconditions.checkArgument(j1VarArr.length == 2 || j1VarArr.length == 3);
                Preconditions.checkArgument(j1VarArr[0] instanceof p1);
                Preconditions.checkArgument(j1VarArr[1] instanceof n1);
                p1 p1Var10 = (p1) j1VarArr[0];
                n1 n1Var7 = (n1) j1VarArr[1];
                ArrayList arrayList15 = p1Var10.f42209b;
                int size9 = arrayList15.size();
                if (j1VarArr.length == 3) {
                    j1Var4 = j1VarArr[2];
                    i14 = size9 - 1;
                } else {
                    Preconditions.checkState(size9 > 0);
                    int i32 = size9 - 1;
                    j1 i33 = p1Var10.i(i32);
                    int i34 = size9 - 2;
                    while (true) {
                        if (i32 < 0) {
                            i13 = i34;
                            j1Var3 = i33;
                        } else if (p1Var10.j(i32)) {
                            j1Var3 = p1Var10.i(i32);
                            i13 = i32 - 1;
                        } else {
                            i32--;
                        }
                    }
                    Preconditions.checkState(i32 >= 0);
                    j1Var4 = j1Var3;
                    i14 = i13;
                }
                while (i14 >= 0) {
                    if (p1Var10.j(i14)) {
                        j1Var4 = n1Var7.f42188b.a(i72, j1Var4, (j1) arrayList15.get(i14), new m1(Double.valueOf(i14)), p1Var10);
                    }
                    i14--;
                }
                return j1Var4;
            case 13:
                Preconditions.checkNotNull(j1VarArr);
                Preconditions.checkArgument(j1VarArr.length == 1);
                Preconditions.checkArgument(j1VarArr[0] instanceof p1);
                Collections.reverse(((p1) j1VarArr[0]).f42209b);
                return j1VarArr[0];
            case 14:
                Preconditions.checkNotNull(j1VarArr);
                Preconditions.checkArgument(j1VarArr.length == 1);
                Preconditions.checkArgument(j1VarArr[0] instanceof p1);
                ArrayList arrayList16 = ((p1) j1VarArr[0]).f42209b;
                return !arrayList16.isEmpty() ? (j1) arrayList16.remove(0) : j1Var5;
            case 15:
                Preconditions.checkNotNull(j1VarArr);
                Preconditions.checkArgument(j1VarArr.length == 2 || j1VarArr.length == 3);
                Preconditions.checkArgument(j1VarArr[0] instanceof p1);
                p1 p1Var11 = (p1) j1VarArr[0];
                int z11 = (int) AbstractC2931r0.z(j1VarArr[1]);
                int max = z11 < 0 ? Math.max(p1Var11.f42209b.size() + z11, 0) : Math.min(z11, p1Var11.f42209b.size());
                ArrayList arrayList17 = p1Var11.f42209b;
                int size10 = arrayList17.size();
                if (j1VarArr.length == 3) {
                    int z12 = (int) AbstractC2931r0.z(j1VarArr[2]);
                    size10 = z12 < 0 ? Math.max(arrayList17.size() + z12, 0) : Math.min(z12, arrayList17.size());
                }
                return new p1(new ArrayList(arrayList17.subList(max, Math.max(max, size10))));
            case 16:
                Preconditions.checkNotNull(j1VarArr);
                Preconditions.checkArgument(j1VarArr.length == 2);
                Preconditions.checkArgument(j1VarArr[0] instanceof p1);
                Preconditions.checkArgument(j1VarArr[1] instanceof n1);
                p1 p1Var12 = (p1) j1VarArr[0];
                n1 n1Var8 = (n1) j1VarArr[1];
                ArrayList arrayList18 = p1Var12.f42209b;
                int size11 = arrayList18.size();
                boolean z13 = false;
                int i35 = 0;
                while (!z13 && i35 < size11 && i35 < p1Var12.f42209b.size()) {
                    if (p1Var12.j(i35)) {
                        InterfaceC2945y0 interfaceC2945y03 = n1Var8.f42188b;
                        j1 j1Var16 = (j1) arrayList18.get(i35);
                        c4 = c11;
                        i15 = i19;
                        m1 m1Var3 = new m1(Double.valueOf(i35));
                        j1[] j1VarArr4 = new j1[3];
                        j1VarArr4[i15] = j1Var16;
                        j1VarArr4[c4 == true ? 1 : 0] = m1Var3;
                        j1VarArr4[2] = p1Var12;
                        z13 |= AbstractC2931r0.r(interfaceC2945y03.a(i72, j1VarArr4));
                    } else {
                        c4 = c11;
                        i15 = i19;
                    }
                    i35++;
                    c11 = c4;
                    i19 = i15;
                }
                return new l1(Boolean.valueOf(z13));
            case 17:
                Preconditions.checkNotNull(j1VarArr);
                Preconditions.checkArgument(j1VarArr.length == 1 || j1VarArr.length == 2);
                Preconditions.checkArgument(j1VarArr[0] instanceof p1);
                p1 p1Var13 = (p1) j1VarArr[0];
                if (j1VarArr.length == 2) {
                    Preconditions.checkArgument(j1VarArr[1] instanceof n1);
                    n1Var = (n1) j1VarArr[1];
                } else {
                    n1Var = new n1(new B0(i19));
                }
                Collections.sort(p1Var13.f42209b, new A0(n1Var, i72));
                return j1VarArr[0];
            case 18:
                Preconditions.checkNotNull(j1VarArr);
                Preconditions.checkArgument(j1VarArr.length >= 3);
                Preconditions.checkArgument(j1VarArr[0] instanceof p1);
                p1 p1Var14 = (p1) j1VarArr[0];
                int z14 = (int) AbstractC2931r0.z(j1VarArr[1]);
                int max2 = z14 < 0 ? Math.max(p1Var14.f42209b.size() + z14, 0) : Math.min(z14, p1Var14.f42209b.size());
                int max3 = Math.max((int) AbstractC2931r0.z(j1VarArr[2]), 0);
                ArrayList arrayList19 = p1Var14.f42209b;
                int min = Math.min(max3, arrayList19.size() - max2) + max2;
                ArrayList arrayList20 = new ArrayList(arrayList19.subList(max2, min));
                arrayList19.subList(max2, min).clear();
                ArrayList arrayList21 = new ArrayList();
                while (i18 < j1VarArr.length) {
                    arrayList21.add(j1VarArr[i18]);
                    i18++;
                }
                arrayList19.addAll(max2, arrayList21);
                return new p1(arrayList20);
            case 19:
                Preconditions.checkNotNull(j1VarArr);
                Preconditions.checkArgument(j1VarArr.length > 0);
                Preconditions.checkArgument(j1VarArr[0] instanceof p1);
                p1 p1Var15 = (p1) j1VarArr[0];
                ArrayList arrayList22 = new ArrayList();
                for (int i36 = 1; i36 < j1VarArr.length; i36++) {
                    arrayList22.add(j1VarArr[i36]);
                }
                p1Var15.f42209b.addAll(0, arrayList22);
                return new m1(Double.valueOf(p1Var15.f42209b.size()));
            case 20:
                Preconditions.checkArgument(true);
                Preconditions.checkArgument(j1VarArr.length == 2);
                return new l1(Boolean.valueOf(AbstractC2931r0.A(j1VarArr[0], j1VarArr[1])));
            case 21:
                Preconditions.checkArgument(true);
                Preconditions.checkArgument(j1VarArr.length == 2);
                return new l1(Boolean.valueOf(AbstractC2931r0.y(j1VarArr[1], j1VarArr[0])));
            case 22:
                Preconditions.checkArgument(true);
                Preconditions.checkArgument(j1VarArr.length == 2);
                j1 j1Var17 = j1VarArr[0];
                j1 j1Var18 = j1VarArr[1];
                if ((j1Var17 instanceof q1) || (j1Var17 instanceof p1) || (j1Var17 instanceof n1)) {
                    j1Var17 = new s1(AbstractC2931r0.D(j1Var17));
                }
                if ((j1Var18 instanceof q1) || (j1Var18 instanceof p1) || (j1Var18 instanceof n1)) {
                    j1Var18 = new s1(AbstractC2931r0.D(j1Var18));
                }
                return new l1(Boolean.valueOf((((j1Var17 instanceof s1) && (j1Var18 instanceof s1)) || !(Double.isNaN(AbstractC2931r0.u(j1Var17)) || Double.isNaN(AbstractC2931r0.u(j1Var18)))) && !AbstractC2931r0.y(j1Var17, j1Var18)));
            case 23:
                Preconditions.checkArgument(true);
                Preconditions.checkArgument(j1VarArr.length == 2);
                return new l1(Boolean.valueOf(AbstractC2931r0.E(j1VarArr[1], j1VarArr[0])));
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                Preconditions.checkArgument(true);
                Preconditions.checkArgument(j1VarArr.length == 2);
                return new l1(Boolean.valueOf(!AbstractC2931r0.E(j1VarArr[1], j1VarArr[0])));
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                Preconditions.checkArgument(true);
                Preconditions.checkArgument(j1VarArr.length == 2);
                return new l1(Boolean.valueOf(AbstractC2931r0.y(j1VarArr[0], j1VarArr[1])));
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                Preconditions.checkArgument(true);
                Preconditions.checkArgument(j1VarArr.length == 2);
                j1 j1Var19 = j1VarArr[0];
                j1 j1Var20 = j1VarArr[1];
                if ((j1Var19 instanceof q1) || (j1Var19 instanceof p1) || (j1Var19 instanceof n1)) {
                    j1Var19 = new s1(AbstractC2931r0.D(j1Var19));
                }
                if ((j1Var20 instanceof q1) || (j1Var20 instanceof p1) || (j1Var20 instanceof n1)) {
                    j1Var20 = new s1(AbstractC2931r0.D(j1Var20));
                }
                return new l1(Boolean.valueOf((((j1Var19 instanceof s1) && (j1Var20 instanceof s1)) || !(Double.isNaN(AbstractC2931r0.u(j1Var19)) || Double.isNaN(AbstractC2931r0.u(j1Var20)))) && !AbstractC2931r0.y(j1Var20, j1Var19)));
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                Preconditions.checkArgument(true);
                Preconditions.checkArgument(j1VarArr.length == 1);
                return new m1(Double.valueOf(AbstractC2931r0.u(j1VarArr[0]) * (-1.0d)));
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                Preconditions.checkArgument(true);
                Preconditions.checkArgument(j1VarArr.length == 1);
                return new l1(Boolean.valueOf(!AbstractC2931r0.r(j1VarArr[0])));
            default:
                Preconditions.checkArgument(true);
                Preconditions.checkArgument(j1VarArr.length == 2);
                return new l1(Boolean.valueOf(!AbstractC2931r0.A(j1VarArr[1], j1VarArr[0])));
        }
    }
}
