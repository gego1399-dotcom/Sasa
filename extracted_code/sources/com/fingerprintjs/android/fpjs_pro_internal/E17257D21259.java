package com.fingerprintjs.android.fpjs_pro_internal;

import android.net.Uri;
import com.fingerprintjs.android.fpjs_pro_internal.AbstractC1992q1;
import com.fingerprintjs.android.fpjs_pro_internal.P28427;
import com.fingerprintjs.android.fpjs_pro_internal.getRightG17489;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class E17257D21259 implements cf {

    /* renamed from: p, reason: collision with root package name */
    public static int f27092p = 0;

    /* renamed from: q, reason: collision with root package name */
    public static int f27093q = 1;

    /* renamed from: a, reason: collision with root package name */
    public final String f27094a;

    /* renamed from: b, reason: collision with root package name */
    public final String f27095b;

    /* renamed from: c, reason: collision with root package name */
    public final String f27096c;

    /* renamed from: d, reason: collision with root package name */
    public final String f27097d;

    /* renamed from: e, reason: collision with root package name */
    public final String f27098e;

    /* renamed from: f, reason: collision with root package name */
    public final String f27099f;

    /* renamed from: g, reason: collision with root package name */
    public final Function1 f27100g;

    /* renamed from: h, reason: collision with root package name */
    public final Map f27101h;

    /* renamed from: i, reason: collision with root package name */
    public final String f27102i;

    /* renamed from: j, reason: collision with root package name */
    public final String f27103j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f27104k;

    /* renamed from: l, reason: collision with root package name */
    public final List f27105l;
    public final String m;
    public final AbstractC1992q1.b n = AbstractC1992q1.b.f28368a;

    /* renamed from: o, reason: collision with root package name */
    public final Map f27106o = kotlin.collections.z.m(new Pair(P28427.C1737d5.f27570e.vD14832N6715(), P28427.G.f27382e.vD14832N6715()));

    public E17257D21259(String str, String str2, String str3, String str4, String str5, String str6, Function1<? super ca, ? extends List<? extends gF31878<? extends Object>>> function1, Map<String, ? extends Object> map, String str7, String str8, boolean z5, List<Pair<String, String>> list, String str9) {
        this.f27094a = str;
        this.f27095b = str2;
        this.f27096c = str3;
        this.f27097d = str4;
        this.f27098e = str5;
        this.f27099f = str6;
        this.f27100g = function1;
        this.f27101h = map;
        this.f27102i = str7;
        this.f27103j = str8;
        this.f27104k = z5;
        this.f27105l = list;
        this.m = str9;
    }

    public static Object b(Object[] objArr, int i10, int i11, int i12, int i13, int i14, int i15) {
        int i16 = ~i15;
        int i17 = ~i11;
        int i18 = (~((~i10) | i17)) | i16;
        int i19 = i15 | i17;
        int i20 = (~(i10 | i16 | i17)) | (~(i11 | i15));
        int i21 = (-243269632) * i14;
        int i22 = ((-895483904) * i12) + i21 + ((-1205862400) * i13) + (1605645861 * i20) + (1083675574 * i19) + (i18 * 1605645861) + (2005429323 * i15) + ((1483459036 * i11) - 1284505600);
        int j10 = Re.j.j(i12, -609071723, (2049387148 * i14) + i11 + i15 + i13);
        int i23 = i19 * (-1866);
        int i24 = i20 * 933;
        int i25 = i13 * 335896449;
        int i26 = i14 * (-616405876);
        int i27 = i12 * 126640917;
        int k10 = Re.j.k(j10, 2020605952, i27 + i26 + i25 + i24 + i23 + (i18 * 933) + (i15 * 335898315) + ((i11 * 335895516) - 1139737737), -544210944, ((-1334837248) * j10) + i22);
        if (k10 != 1) {
            if (k10 == 2) {
                E17257D21259 e17257d21259 = (E17257D21259) objArr[0];
                int i28 = f27092p;
                f27093q = ((i28 ^ 19) + ((i28 & 19) << 1)) % 128;
                AbstractC1992q1.b bVar = e17257d21259.n;
                int i29 = i28 + 75;
                f27093q = i29 % 128;
                if (i29 % 2 == 0) {
                    int i30 = 42 / 0;
                }
                return bVar;
            }
            E17257D21259 e17257d212592 = (E17257D21259) objArr[0];
            int i31 = f27093q;
            int i32 = (i31 & 65) + (i31 | 65);
            f27092p = i32 % 128;
            int i33 = i32 % 2;
            Object[] objArr2 = {e17257d212592};
            int D8871 = getRightG17489.g.D8871();
            int D88712 = getRightG17489.g.D8871();
            int D88713 = getRightG17489.g.D8871();
            int D88714 = getRightG17489.g.D8871();
            if (i33 != 0) {
                throw null;
            }
            AbstractC1992q1.b bVar2 = (AbstractC1992q1.b) b(objArr2, D8871, 1259382195, D88714, D88712, D88713, -1259382193);
            int i34 = f27093q;
            int i35 = ((i34 | 115) << 1) - (i34 ^ 115);
            f27092p = i35 % 128;
            if (i35 % 2 == 0) {
                return bVar2;
            }
            throw null;
        }
        E17257D21259 e17257d212593 = (E17257D21259) objArr[0];
        f27092p = (f27093q + 57) % 128;
        e17257d212593.getClass();
        int i36 = f27092p;
        f27093q = ((i36 ^ 89) + ((i36 & 89) << 1)) % 128;
        Uri parse = Uri.parse(e17257d212593.f27094a);
        Intrinsics.checkNotNull(parse);
        Uri.Builder buildUpon = parse.buildUpon();
        Intrinsics.checkNotNull(buildUpon);
        String vD14832N6715 = P28427.K.f27414e.vD14832N6715();
        C2011v1 c2011v1 = C2011v1.f28482a;
        buildUpon.appendQueryParameter(vD14832N6715, C2011v1.a(e17257d212593.f27102i));
        buildUpon.appendQueryParameter(P28427.C1718b2.f27551e.vD14832N6715(), e17257d212593.f27095b);
        Iterator it = e17257d212593.f27105l.iterator();
        int i37 = f27092p;
        int i38 = (i37 | 45) << 1;
        int i39 = i37 ^ 45;
        while (true) {
            f27093q = (i38 - i39) % 128;
            if (!it.hasNext()) {
                break;
            }
            f27093q = (f27092p + 19) % 128;
            Pair pair = (Pair) it.next();
            buildUpon.appendQueryParameter(P28427.T0.f27487e.vD14832N6715(), pair.getFirst() + "/" + pair.getSecond());
            int i40 = f27092p;
            i38 = (i40 | 41) << 1;
            i39 = i40 ^ 41;
        }
        String obj = buildUpon.build().toString();
        int i41 = f27093q;
        int i42 = ((i41 | 65) << 1) - (i41 ^ 65);
        f27092p = i42 % 128;
        if (i42 % 2 != 0) {
            int i43 = 29 / 0;
        }
        return obj;
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.cf
    public final Map D8871() {
        int i10 = f27093q + 41;
        f27092p = i10 % 128;
        if (i10 % 2 == 0) {
            return this.f27106o;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x018a, code lost:
    
        if (r7.length() == 0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0194, code lost:
    
        r17 = com.fingerprintjs.android.fpjs_pro_internal.yY18494.component9();
        r15 = com.fingerprintjs.android.fpjs_pro_internal.yY18494.component9();
        r2.put(com.fingerprintjs.android.fpjs_pro_internal.AbstractC1978n.b(com.fingerprintjs.android.fpjs_pro_internal.yY18494.component9(), com.fingerprintjs.android.fpjs_pro_internal.yY18494.component9(), -1110570877, r15, 1110570879, r17), kotlin.collections.y.q(new kotlin.Pair(r4.vD14832N6715(), 0), new kotlin.Pair(r3.vD14832N6715(), r7)));
        r7 = com.fingerprintjs.android.fpjs_pro_internal.E17257D21259.f27092p;
        com.fingerprintjs.android.fpjs_pro_internal.E17257D21259.f27093q = ((r7 ^ 91) + ((r7 & 91) << 1)) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x021d, code lost:
    
        if (r7.length() == 0) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0227, code lost:
    
        r17 = com.fingerprintjs.android.fpjs_pro_internal.yY18494.component9();
        r15 = com.fingerprintjs.android.fpjs_pro_internal.yY18494.component9();
        r2.put(com.fingerprintjs.android.fpjs_pro_internal.AbstractC1978n.b(com.fingerprintjs.android.fpjs_pro_internal.yY18494.component9(), com.fingerprintjs.android.fpjs_pro_internal.yY18494.component9(), -1001534988, r15, 1001534992, r17), kotlin.collections.y.q(new kotlin.Pair(r4.vD14832N6715(), 0), new kotlin.Pair(r3.vD14832N6715(), r7)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0224, code lost:
    
        if (r7.length() == 0) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0191, code lost:
    
        if (r7.length() == 0) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x037a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x037c  */
    @Override // com.fingerprintjs.android.fpjs_pro_internal.cf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map a(com.fingerprintjs.android.fpjs_pro_internal.ca r19) {
        /*
            Method dump skipped, instructions count: 979
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.E17257D21259.a(com.fingerprintjs.android.fpjs_pro_internal.ca):java.util.Map");
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.cf
    public final String component5() {
        return (String) b(new Object[]{this}, getRightG17489.g.D8871(), -326160366, getRightG17489.g.D8871(), getRightG17489.g.D8871(), getRightG17489.g.D8871(), 326160367);
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.cf
    public final /* synthetic */ AbstractC1992q1 setPivotYN16904() {
        return (AbstractC1992q1) b(new Object[]{this}, getRightG17489.g.D8871(), 1659724203, getRightG17489.g.D8871(), getRightG17489.g.D8871(), getRightG17489.g.D8871(), -1659724203);
    }
}
