package dc;

import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.recaptcha.internal.I7;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes3.dex */
public final class C0 extends AbstractC2947z0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41901a;

    public /* synthetic */ C0(int i10) {
        this.f41901a = i10;
    }

    @Override // dc.AbstractC2947z0
    public final j1 b(I7 i72, j1... j1VarArr) {
        j1 i10;
        m1 m1Var;
        j1 j1Var;
        j1 j1Var2;
        int i11 = this.f41901a;
        o1 o1Var = o1.f42195f;
        o1 o1Var2 = o1.f42194e;
        o1 o1Var3 = o1.f42196g;
        j1 j1Var3 = o1.f42197h;
        int i12 = 0;
        switch (i11) {
            case 0:
                Preconditions.checkArgument(true);
                Preconditions.checkArgument(j1VarArr.length == 2);
                return j1VarArr[0];
            case 1:
                Preconditions.checkArgument(true);
                Preconditions.checkArgument(j1VarArr.length == 1);
                return j1VarArr[0];
            case 2:
                Preconditions.checkArgument(true);
                Preconditions.checkArgument(j1VarArr.length == 1);
                Preconditions.checkArgument(!(j1VarArr[0] instanceof r1));
                Preconditions.checkArgument(!AbstractC2931r0.O(j1VarArr[0]));
                j1 j1Var4 = j1VarArr[0];
                return new s1(j1Var4 == j1Var3 ? "undefined" : j1Var4 instanceof l1 ? "boolean" : j1Var4 instanceof m1 ? "number" : j1Var4 instanceof s1 ? "string" : j1Var4 instanceof n1 ? "function" : "object");
            case 3:
                Preconditions.checkArgument(true);
                Preconditions.checkArgument(j1VarArr.length == 3);
                Preconditions.checkArgument(j1VarArr[1] instanceof s1);
                Preconditions.checkArgument(j1VarArr[2] instanceof p1);
                j1 j1Var5 = j1VarArr[0];
                String str = ((s1) j1VarArr[1]).f42259b;
                ArrayList arrayList = ((p1) j1VarArr[2]).f42209b;
                Map map = j1Var5.f42138a;
                if (map != null && map.containsKey(str)) {
                    j1 c2 = j1Var5.c(str);
                    if (c2 instanceof n1) {
                        return ((n1) c2).f42188b.a(i72, (j1[]) arrayList.toArray(new j1[arrayList.size()]));
                    }
                    throw new IllegalArgumentException(AbstractC1704b.g("Apply TypeError: ", Rh.C.f(35, str), str, " is not a function"));
                }
                if (!j1Var5.d(str)) {
                    throw new IllegalArgumentException(AbstractC1704b.g("Apply TypeError: object has no ", Rh.C.f(40, str), str, " property"));
                }
                InterfaceC2945y0 e10 = j1Var5.e(str);
                arrayList.add(0, j1Var5);
                return e10.a(i72, (j1[]) arrayList.toArray(new j1[arrayList.size()]));
            case 4:
                Preconditions.checkArgument(true);
                Preconditions.checkArgument(j1VarArr.length == 2);
                Preconditions.checkArgument(j1VarArr[0] instanceof s1);
                String str2 = ((s1) j1VarArr[0]).f42259b;
                if (i72.C(str2)) {
                    i72.P(str2, j1VarArr[1]);
                    return j1VarArr[1];
                }
                String valueOf = String.valueOf(str2);
                throw new IllegalStateException(valueOf.length() != 0 ? "Attempting to assign to undefined variable ".concat(valueOf) : new String("Attempting to assign to undefined variable "));
            case 5:
                Preconditions.checkArgument(true);
                Preconditions.checkArgument(j1VarArr.length == 1);
                Preconditions.checkArgument(j1VarArr[0] instanceof p1);
                Iterator it = ((p1) j1VarArr[0]).f42209b.iterator();
                while (it.hasNext()) {
                    j1 f6 = AbstractC2931r0.f(i72, (j1) it.next());
                    if ((f6 instanceof o1) && (f6 == o1Var2 || f6 == o1Var || ((o1) f6).f42199c)) {
                        return f6;
                    }
                }
                return j1Var3;
            case 6:
                Preconditions.checkArgument(true);
                ArrayList arrayList2 = new ArrayList();
                int length = j1VarArr.length;
                for (int i13 = 0; i13 < length; i13++) {
                    j1 j1Var6 = j1VarArr[i13];
                    Preconditions.checkArgument(!(j1Var6 instanceof o1) || j1Var6 == j1Var3 || j1Var6 == o1Var3);
                    arrayList2.add(j1Var6);
                }
                return new p1(arrayList2);
            case 7:
                Preconditions.checkArgument(true);
                HashMap hashMap = new HashMap();
                for (int i14 = 0; i14 < j1VarArr.length - 1; i14 += 2) {
                    String D10 = AbstractC2931r0.D(j1VarArr[i14]);
                    j1 j1Var7 = j1VarArr[i14 + 1];
                    if ((j1Var7 instanceof o1) && j1Var7 != o1Var3 && j1Var7 != j1Var3) {
                        throw new IllegalStateException("Illegal InternalType found in CreateObject.");
                    }
                    hashMap.put(D10, j1Var7);
                }
                return new q1(hashMap);
            case 8:
                Preconditions.checkArgument(true);
                Preconditions.checkArgument(j1VarArr.length > 0);
                return j1VarArr[j1VarArr.length - 1];
            case 9:
                Preconditions.checkNotNull(j1VarArr);
                Preconditions.checkArgument(j1VarArr.length == 3);
                Preconditions.checkArgument(j1VarArr[0] instanceof s1);
                String str3 = ((s1) j1VarArr[0]).f42259b;
                Preconditions.checkArgument(i72.C(str3));
                j1 j1Var8 = j1VarArr[1];
                Preconditions.checkNotNull(j1Var8);
                j1 j1Var9 = j1VarArr[2];
                Preconditions.checkArgument(j1Var9 instanceof p1);
                ArrayList arrayList3 = ((p1) j1Var9).f42209b;
                Iterator f10 = j1Var8.f();
                while (f10.hasNext()) {
                    i72.P(str3, (j1) f10.next());
                    o1 h6 = AbstractC2931r0.h(i72, arrayList3);
                    if (h6 == o1Var2) {
                        return j1Var3;
                    }
                    if (h6.f42199c) {
                        return h6;
                    }
                }
                return j1Var3;
            case 10:
                Preconditions.checkArgument(true);
                Preconditions.checkArgument(j1VarArr.length == 2);
                j1 j1Var10 = j1VarArr[0];
                j1 j1Var11 = j1VarArr[1];
                boolean z5 = j1Var10 instanceof s1;
                Preconditions.checkArgument(z5 || !AbstractC2931r0.N(j1Var10));
                Preconditions.checkArgument(!AbstractC2931r0.O(j1Var10));
                Preconditions.checkArgument(!AbstractC2931r0.O(j1Var11));
                String D11 = AbstractC2931r0.D(j1Var11);
                if (j1Var10 instanceof p1) {
                    p1 p1Var = (p1) j1Var10;
                    if ("length".equals(D11)) {
                        return new m1(Double.valueOf(p1Var.f42209b.size()));
                    }
                    double u = AbstractC2931r0.u(j1Var11);
                    if (u == Math.floor(u)) {
                        int i15 = (int) u;
                        if (D11.equals(Integer.toString(i15)) && (i10 = p1Var.i(i15)) != j1Var3) {
                            return i10;
                        }
                    }
                } else if (z5) {
                    String str4 = ((s1) j1Var10).f42259b;
                    if ("length".equals(D11)) {
                        return new m1(Double.valueOf(str4.length()));
                    }
                    double u6 = AbstractC2931r0.u(j1Var11);
                    if (u6 != Math.floor(u6)) {
                        return j1Var3;
                    }
                    int i16 = (int) u6;
                    return (!D11.equals(Integer.toString(i16)) || i16 < 0 || i16 >= str4.length()) ? j1Var3 : new s1(String.valueOf(str4.charAt(i16)));
                }
                return j1Var10.c(D11);
            case 11:
                Preconditions.checkArgument(true);
                Preconditions.checkArgument(j1VarArr.length == 2 || j1VarArr.length == 3);
                Preconditions.checkArgument(j1VarArr[1] instanceof p1);
                if (j1VarArr.length == 3) {
                    Preconditions.checkArgument(j1VarArr[2] instanceof p1);
                }
                ArrayList arrayList4 = new ArrayList();
                if (AbstractC2931r0.r(j1VarArr[0])) {
                    arrayList4 = ((p1) j1VarArr[1]).f42209b;
                } else if (j1VarArr.length > 2) {
                    arrayList4 = ((p1) j1VarArr[2]).f42209b;
                }
                o1 h10 = AbstractC2931r0.h(i72, arrayList4);
                return AbstractC2931r0.O(h10) ? h10 : j1Var3;
            case 12:
                Preconditions.checkArgument(true);
                Preconditions.checkArgument(j1VarArr.length <= 1);
                if (j1VarArr.length > 0) {
                    j1Var3 = j1VarArr[0];
                }
                return new o1(j1Var3);
            case 13:
                Preconditions.checkArgument(true);
                Preconditions.checkArgument(j1VarArr.length == 3);
                j1 j1Var12 = j1VarArr[0];
                j1 j1Var13 = j1VarArr[1];
                j1 j1Var14 = j1VarArr[2];
                Preconditions.checkArgument(j1Var12 != o1Var3);
                Preconditions.checkArgument(j1Var12 != j1Var3);
                Preconditions.checkArgument(!AbstractC2931r0.O(j1Var12));
                Preconditions.checkArgument(!AbstractC2931r0.O(j1Var13));
                Preconditions.checkArgument(!AbstractC2931r0.O(j1Var14));
                if (!AbstractC2931r0.N(j1Var12)) {
                    String D12 = AbstractC2931r0.D(j1Var13);
                    if (j1Var12 instanceof q1) {
                        q1 q1Var = (q1) j1Var12;
                        if (!q1Var.f42217b) {
                            q1Var.b(D12, j1Var14);
                        }
                    } else {
                        if (j1Var12 instanceof p1) {
                            p1 p1Var2 = (p1) j1Var12;
                            if ("length".equals(D12)) {
                                double u10 = AbstractC2931r0.u(j1Var14);
                                Preconditions.checkArgument(!Double.isInfinite(u10) && u10 == Math.floor(u10));
                                p1Var2.h((int) u10);
                            } else {
                                double u11 = AbstractC2931r0.u(j1Var13);
                                if (!Double.isInfinite(u11) && u11 >= 0.0d) {
                                    int i17 = (int) u11;
                                    if (D12.equals(Integer.toString(i17))) {
                                        ArrayList arrayList5 = p1Var2.f42209b;
                                        if (i17 < 0) {
                                            throw new IndexOutOfBoundsException();
                                        }
                                        if (i17 >= arrayList5.size()) {
                                            p1Var2.h(i17 + 1);
                                        }
                                        arrayList5.set(i17, j1Var14);
                                    }
                                }
                            }
                        }
                        j1Var12.b(D12, j1Var14);
                    }
                }
                return j1Var14;
            case 14:
                Preconditions.checkArgument(true);
                Preconditions.checkArgument(j1VarArr.length == 3);
                Preconditions.checkArgument(j1VarArr[1] instanceof p1);
                Preconditions.checkArgument(j1VarArr[2] instanceof p1);
                j1 j1Var15 = j1VarArr[0];
                ArrayList arrayList6 = ((p1) j1VarArr[1]).f42209b;
                ArrayList arrayList7 = ((p1) j1VarArr[2]).f42209b;
                Preconditions.checkArgument(arrayList7.size() <= arrayList6.size() + 1);
                boolean z6 = false;
                while (i12 < arrayList6.size()) {
                    if (z6 || AbstractC2931r0.E(j1Var15, AbstractC2931r0.f(i72, (j1) arrayList6.get(i12)))) {
                        j1 f11 = AbstractC2931r0.f(i72, (j1) arrayList7.get(i12));
                        if (!(f11 instanceof o1)) {
                            z6 = true;
                        } else {
                            if (f11 == o1Var || ((o1) f11).f42199c) {
                                return f11;
                            }
                            if (f11 == o1Var2) {
                                return j1Var3;
                            }
                        }
                    }
                    i12++;
                    z6 = z6;
                }
                if (arrayList6.size() >= arrayList7.size()) {
                    return j1Var3;
                }
                j1 f12 = AbstractC2931r0.f(i72, (j1) j0.f.d(1, arrayList7));
                return f12 instanceof o1 ? (f12 == o1Var || ((o1) f12).f42199c) ? f12 : j1Var3 : j1Var3;
            case 15:
                Preconditions.checkArgument(true);
                Preconditions.checkArgument(j1VarArr.length == 2);
                j1 j1Var16 = j1VarArr[0];
                j1 j1Var17 = j1VarArr[1];
                if (((j1Var16 instanceof o1) && j1Var16 != j1Var3 && j1Var16 != o1Var3) || ((j1Var17 instanceof o1) && j1Var17 != j1Var3 && j1Var17 != o1Var3)) {
                    throw new IllegalArgumentException("Illegal InternalType passed to Add.");
                }
                if ((j1Var16 instanceof q1) || (j1Var16 instanceof p1) || (j1Var16 instanceof n1)) {
                    j1Var16 = new s1(AbstractC2931r0.D(j1Var16));
                }
                if ((j1Var17 instanceof q1) || (j1Var17 instanceof p1) || (j1Var17 instanceof n1)) {
                    j1Var17 = new s1(AbstractC2931r0.D(j1Var17));
                }
                if (!(j1Var16 instanceof s1) && !(j1Var17 instanceof s1)) {
                    return new m1(Double.valueOf(AbstractC2931r0.d(j1Var16, j1Var17)));
                }
                String valueOf2 = String.valueOf(AbstractC2931r0.D(j1Var16));
                String valueOf3 = String.valueOf(AbstractC2931r0.D(j1Var17));
                return new s1(valueOf3.length() != 0 ? valueOf2.concat(valueOf3) : new String(valueOf2));
            case 16:
                Double valueOf4 = Double.valueOf(Double.NaN);
                Preconditions.checkArgument(true);
                Preconditions.checkArgument(j1VarArr.length == 2);
                double u12 = AbstractC2931r0.u(j1VarArr[0]);
                double u13 = AbstractC2931r0.u(j1VarArr[1]);
                if (Double.isNaN(u12) || Double.isNaN(u13)) {
                    return new m1(valueOf4);
                }
                if (Double.isInfinite(u12) && Double.isInfinite(u13)) {
                    return new m1(valueOf4);
                }
                int i18 = (((double) Double.compare(u12, 0.0d)) < 0.0d ? (char) 1 : (char) 0) ^ (((double) Double.compare(u13, 0.0d)) >= 0.0d ? (char) 0 : (char) 1);
                if (Double.isInfinite(u12) && !Double.isInfinite(u13)) {
                    return new m1(Double.valueOf(i18 != 0 ? Double.NEGATIVE_INFINITY : Double.POSITIVE_INFINITY));
                }
                if (!Double.isInfinite(u12) && Double.isInfinite(u13)) {
                    return new m1(Double.valueOf(i18 != 0 ? -0.0d : 0.0d));
                }
                if (u12 == 0.0d) {
                    if (u13 == 0.0d) {
                        return new m1(valueOf4);
                    }
                    return new m1(Double.valueOf(i18 != 0 ? -0.0d : 0.0d));
                }
                if (Double.isInfinite(u12) || u12 == 0.0d || u13 != 0.0d) {
                    return new m1(Double.valueOf(u12 / u13));
                }
                return new m1(Double.valueOf(i18 != 0 ? Double.NEGATIVE_INFINITY : Double.POSITIVE_INFINITY));
            case 17:
                Double valueOf5 = Double.valueOf(Double.NaN);
                Preconditions.checkArgument(true);
                Preconditions.checkArgument(j1VarArr.length == 2);
                double u14 = AbstractC2931r0.u(j1VarArr[0]);
                double u15 = AbstractC2931r0.u(j1VarArr[1]);
                if (Double.isNaN(u14) || Double.isNaN(u15)) {
                    m1Var = new m1(valueOf5);
                } else {
                    if (!Double.isInfinite(u14) && u15 != 0.0d) {
                        return (Double.isInfinite(u14) || !Double.isInfinite(u15)) ? (u14 != 0.0d || u15 == 0.0d || Double.isInfinite(u15)) ? new m1(Double.valueOf(u14 % u15)) : new m1(Double.valueOf(u14)) : new m1(Double.valueOf(u14));
                    }
                    m1Var = new m1(valueOf5);
                }
                return m1Var;
            case 18:
                Double valueOf6 = Double.valueOf(Double.NaN);
                Preconditions.checkArgument(true);
                Preconditions.checkArgument(j1VarArr.length == 2);
                double u16 = AbstractC2931r0.u(j1VarArr[0]);
                double u17 = AbstractC2931r0.u(j1VarArr[1]);
                if (Double.isNaN(u16) || Double.isNaN(u17)) {
                    return new m1(valueOf6);
                }
                if ((Double.isInfinite(u16) && u17 == 0.0d) || (u16 == 0.0d && Double.isInfinite(u17))) {
                    return new m1(valueOf6);
                }
                if (Double.isInfinite(u16) || Double.isInfinite(u17)) {
                    return new m1(Double.valueOf((((((double) Double.compare(u16, 0.0d)) > 0.0d ? 1 : (((double) Double.compare(u16, 0.0d)) == 0.0d ? 0 : -1)) < 0 ? (char) 1 : (char) 0) ^ (((double) Double.compare(u17, 0.0d)) >= 0.0d ? (char) 0 : (char) 1)) != 0 ? Double.NEGATIVE_INFINITY : Double.POSITIVE_INFINITY));
                }
                return new m1(Double.valueOf(u16 * u17));
            case 19:
                Preconditions.checkArgument(true);
                Preconditions.checkArgument(j1VarArr.length == 2);
                return new m1(Double.valueOf(AbstractC2931r0.d(j1VarArr[0], new m1(Double.valueOf(AbstractC2931r0.u(j1VarArr[1]) * (-1.0d))))));
            case 20:
                Preconditions.checkArgument(true);
                Preconditions.checkArgument(j1VarArr.length == 1 || j1VarArr.length == 2);
                Preconditions.checkArgument(j1VarArr[0] instanceof s1);
                String str5 = ((s1) j1VarArr[0]).f42259b;
                int z10 = j1VarArr.length == 2 ? (int) AbstractC2931r0.z(j1VarArr[1]) : 0;
                return (z10 < 0 || z10 >= str5.length()) ? new s1("") : new s1(String.valueOf(str5.charAt(z10)));
            case 21:
                Preconditions.checkArgument(true);
                Preconditions.checkArgument(j1VarArr.length > 0);
                Preconditions.checkArgument(j1VarArr[0] instanceof s1);
                StringBuilder sb2 = new StringBuilder(((s1) j1VarArr[0]).f42259b);
                for (int i19 = 1; i19 < j1VarArr.length; i19++) {
                    sb2.append(AbstractC2931r0.D(j1VarArr[i19]));
                }
                return new s1(sb2.toString());
            case 22:
                Preconditions.checkArgument(true);
                Preconditions.checkArgument(j1VarArr.length == 2 || j1VarArr.length == 3);
                Preconditions.checkArgument(j1VarArr[0] instanceof s1);
                String str6 = ((s1) j1VarArr[0]).f42259b;
                return new m1(Double.valueOf(str6.indexOf(AbstractC2931r0.D(j1VarArr[1]), (int) Math.min(Math.max(j1VarArr.length < 3 ? 0.0d : AbstractC2931r0.z(j1VarArr[2]), 0.0d), str6.length()))));
            case 23:
                Preconditions.checkArgument(true);
                Preconditions.checkArgument(j1VarArr.length == 2 || j1VarArr.length == 3);
                Preconditions.checkArgument(j1VarArr[0] instanceof s1);
                String str7 = ((s1) j1VarArr[0]).f42259b;
                return new m1(Double.valueOf(str7.lastIndexOf(AbstractC2931r0.D(j1VarArr[1]), (int) Math.min(Math.max((j1VarArr.length != 3 || Double.isNaN(AbstractC2931r0.u(j1VarArr[2]))) ? Double.POSITIVE_INFINITY : AbstractC2931r0.z(j1VarArr[2]), 0.0d), str7.length()))));
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                Preconditions.checkArgument(true);
                Preconditions.checkArgument(j1VarArr.length == 1 || j1VarArr.length == 2);
                Preconditions.checkArgument(j1VarArr[0] instanceof s1);
                Matcher matcher = Pattern.compile(j1VarArr.length >= 2 ? AbstractC2931r0.D(j1VarArr[1]) : "").matcher(((s1) j1VarArr[0]).f42259b);
                if (!matcher.find()) {
                    return o1Var3;
                }
                ArrayList arrayList8 = new ArrayList();
                arrayList8.add(new s1(matcher.group()));
                return new p1(arrayList8);
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                Preconditions.checkArgument(true);
                Preconditions.checkArgument(j1VarArr.length > 0 && j1VarArr.length <= 3);
                Preconditions.checkArgument(j1VarArr[0] instanceof s1);
                String str8 = ((s1) j1VarArr[0]).f42259b;
                if (j1VarArr.length == 1) {
                    return new s1(str8);
                }
                String D13 = AbstractC2931r0.D(j1VarArr[1]);
                if (j1VarArr.length >= 3) {
                    j1Var3 = j1VarArr[2];
                }
                int indexOf = str8.indexOf(D13);
                if (indexOf == -1) {
                    return new s1(str8);
                }
                if (j1Var3 instanceof n1) {
                    j1Var3 = ((n1) j1Var3).f42188b.a(i72, new s1(D13), new m1(Double.valueOf(indexOf)), new s1(str8));
                }
                String D14 = AbstractC2931r0.D(j1Var3);
                String substring = str8.substring(0, indexOf);
                String substring2 = str8.substring(D13.length() + indexOf);
                return new s1(AbstractC1704b.g(substring, Rh.C.f(Rh.C.f(String.valueOf(substring).length(), D14), substring2), D14, substring2));
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                Preconditions.checkArgument(true);
                Preconditions.checkArgument(j1VarArr.length == 1 || j1VarArr.length == 2);
                Preconditions.checkArgument(j1VarArr[0] instanceof s1);
                return Pattern.compile(j1VarArr.length >= 2 ? AbstractC2931r0.D(j1VarArr[1]) : "").matcher(((s1) j1VarArr[0]).f42259b).find() ? new m1(Double.valueOf(r0.start())) : new m1(Double.valueOf(-1.0d));
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                Preconditions.checkArgument(true);
                Preconditions.checkArgument(j1VarArr.length > 0 && j1VarArr.length <= 3);
                Preconditions.checkArgument(j1VarArr[0] instanceof s1);
                String str9 = ((s1) j1VarArr[0]).f42259b;
                double z11 = j1VarArr.length < 2 ? 0.0d : AbstractC2931r0.z(j1VarArr[1]);
                double length2 = str9.length();
                if (j1VarArr.length == 3 && (j1Var = j1VarArr[2]) != j1Var3) {
                    length2 = AbstractC2931r0.z(j1Var);
                }
                int max = (int) (z11 < 0.0d ? Math.max(str9.length() + z11, 0.0d) : Math.min(z11, str9.length()));
                return new s1(str9.substring(max, Math.max(0, ((int) (length2 < 0.0d ? Math.max(str9.length() + length2, 0.0d) : Math.min(length2, str9.length()))) - max) + max));
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                Preconditions.checkArgument(true);
                Preconditions.checkArgument(j1VarArr.length == 1 || j1VarArr.length == 2);
                Preconditions.checkArgument(j1VarArr[0] instanceof s1);
                ArrayList arrayList9 = new ArrayList();
                if (j1VarArr.length == 1) {
                    arrayList9.add(j1VarArr[0]);
                } else {
                    String str10 = ((s1) j1VarArr[0]).f42259b;
                    String D15 = AbstractC2931r0.D(j1VarArr[1]);
                    boolean equals = D15.equals("");
                    String[] split = str10.split(D15, equals ? 0 : -1);
                    for (int i20 = (equals && split.length > 0 && split[0].equals("")) ? 1 : 0; i20 < split.length; i20++) {
                        arrayList9.add(new s1(split[i20]));
                    }
                }
                return new p1(arrayList9);
            default:
                Preconditions.checkArgument(true);
                Preconditions.checkArgument(j1VarArr.length > 0 && j1VarArr.length <= 3);
                Preconditions.checkArgument(j1VarArr[0] instanceof s1);
                String str11 = ((s1) j1VarArr[0]).f42259b;
                int z12 = (int) AbstractC2931r0.z(j1VarArr.length < 2 ? j1Var3 : j1VarArr[1]);
                int length3 = str11.length();
                if (j1VarArr.length == 3 && (j1Var2 = j1VarArr[2]) != j1Var3) {
                    length3 = (int) AbstractC2931r0.z(AbstractC2931r0.f(i72, j1Var2));
                }
                int min = Math.min(Math.max(z12, 0), str11.length());
                int min2 = Math.min(Math.max(length3, 0), str11.length());
                return new s1(str11.substring(Math.min(min, min2), Math.max(min, min2)));
        }
    }
}
