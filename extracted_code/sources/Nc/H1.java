package nc;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.A4;
import com.google.android.gms.internal.measurement.AbstractC2225l0;
import com.google.android.gms.internal.measurement.B4;
import com.google.android.gms.internal.measurement.C2117a2;
import com.google.android.gms.internal.measurement.C2119a4;
import com.google.android.gms.internal.measurement.C2124b;
import com.google.android.gms.internal.measurement.C2155e0;
import com.google.android.gms.internal.measurement.C2298s4;
import com.google.android.gms.internal.measurement.C2328v4;
import com.google.android.gms.internal.measurement.C2348x4;
import com.google.android.gms.internal.measurement.D4;
import com.google.android.gms.internal.measurement.E4;
import com.google.android.gms.internal.measurement.F4;
import com.google.android.gms.internal.measurement.H4;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.InterfaceC2334w0;
import com.google.android.gms.internal.measurement.InterfaceC2344x0;
import com.google.android.gms.internal.measurement.L4;
import com.google.android.gms.internal.measurement.M4;
import com.google.android.gms.internal.measurement.N4;
import com.google.android.gms.internal.measurement.Q4;
import com.google.android.gms.internal.measurement.S4;
import com.google.android.gms.internal.measurement.U3;
import com.google.android.gms.internal.measurement.V4;
import com.google.android.gms.internal.measurement.W4;
import com.google.android.gms.internal.measurement.X3;
import com.google.android.gms.internal.measurement.X4;
import com.google.android.gms.internal.measurement.Z3;
import com.google.android.gms.measurement.internal.zzbf;
import com.google.android.gms.measurement.internal.zzbh;
import com.google.android.gms.measurement.internal.zzoh;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import io.sentry.SentryBaseEvent;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.security.MessageDigest;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.zip.GZIPOutputStream;

/* loaded from: classes3.dex */
public final class H1 extends y1 {

    /* renamed from: e, reason: collision with root package name */
    public long f52343e;

    /* renamed from: f, reason: collision with root package name */
    public long f52344f;

    public static zzbh F(C2124b c2124b) {
        Object obj;
        Bundle G5 = G(c2124b.f30149c, true);
        String obj2 = (!G5.containsKey("_o") || (obj = G5.get("_o")) == null) ? "app" : obj.toString();
        String f6 = AbstractC4418u0.f(c2124b.f30147a, AbstractC4418u0.f52846a, AbstractC4418u0.f52851f);
        if (f6 == null) {
            f6 = c2124b.f30147a;
        }
        return new zzbh(f6, new zzbf(G5), obj2, c2124b.f30148b, 0L);
    }

    public static Bundle G(Map map, boolean z5) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (!(obj instanceof ArrayList)) {
                bundle.putString(str, obj.toString());
            } else if (z5) {
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    arrayList2.add(G((Map) arrayList.get(i10), false));
                }
                bundle.putParcelableArray(str, (Parcelable[]) arrayList2.toArray(new Parcelable[0]));
            }
        }
        return bundle;
    }

    public static final void J(E4 e42, String str, Long l10) {
        List i10 = e42.i();
        int i11 = 0;
        while (true) {
            if (i11 >= i10.size()) {
                i11 = -1;
                break;
            } else if (str.equals(((I4) i10.get(i11)).t())) {
                break;
            } else {
                i11++;
            }
        }
        H4 E10 = I4.E();
        E10.i(str);
        E10.k(l10.longValue());
        if (i11 < 0) {
            e42.m(E10);
        } else {
            e42.c();
            ((F4) e42.f30299b).J(i11, (I4) E10.f());
        }
    }

    public static final Bundle K(List list) {
        Bundle bundle = new Bundle();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            I4 i42 = (I4) it.next();
            String t9 = i42.t();
            if (i42.A()) {
                bundle.putDouble(t9, i42.B());
            } else if (i42.y()) {
                bundle.putFloat(t9, i42.z());
            } else if (i42.u()) {
                bundle.putString(t9, i42.v());
            } else if (i42.w()) {
                bundle.putLong(t9, i42.x());
            }
        }
        return bundle;
    }

    public static final I4 L(F4 f42, String str) {
        for (I4 i42 : f42.u()) {
            if (i42.t().equals(str)) {
                return i42;
            }
        }
        return null;
    }

    public static final String M(String str, Map map) {
        if (map == null) {
            return null;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (str.equalsIgnoreCase((String) entry.getKey())) {
                if (entry.getValue() == null || ((List) entry.getValue()).isEmpty()) {
                    return null;
                }
                return (String) ((List) entry.getValue()).get(0);
            }
        }
        return null;
    }

    public static final Serializable N(F4 f42, String str) {
        I4 L10 = L(f42, str);
        if (L10 == null) {
            return null;
        }
        return T(L10);
    }

    public static final void Q(int i10, StringBuilder sb2) {
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append("  ");
        }
    }

    public static final void R(Uri.Builder builder, String str, String str2, HashSet hashSet) {
        if (hashSet.contains(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        builder.appendQueryParameter(str, str2);
    }

    public static final String S(boolean z5, boolean z6, boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        if (z5) {
            sb2.append("Dynamic ");
        }
        if (z6) {
            sb2.append("Sequence ");
        }
        if (z10) {
            sb2.append("Session-Scoped ");
        }
        return sb2.toString();
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [android.os.Bundle[], java.io.Serializable] */
    public static final Serializable T(I4 i42) {
        if (i42.u()) {
            return i42.v();
        }
        if (i42.w()) {
            return Long.valueOf(i42.x());
        }
        if (i42.A()) {
            return Double.valueOf(i42.B());
        }
        if (i42.D() > 0) {
            return o0(i42.C());
        }
        return null;
    }

    public static final void U(Uri.Builder builder, String[] strArr, Bundle bundle, HashSet hashSet) {
        for (String str : strArr) {
            String[] split = str.split(",");
            String str2 = split[0];
            String str3 = split[split.length - 1];
            String string = bundle.getString(str2);
            if (string != null) {
                R(builder, str3, string, hashSet);
            }
        }
    }

    public static final void V(StringBuilder sb2, String str, Q4 q42) {
        if (q42 == null) {
            return;
        }
        Q(3, sb2);
        sb2.append(str);
        sb2.append(" {\n");
        if (q42.v() != 0) {
            Q(4, sb2);
            sb2.append("results: ");
            int i10 = 0;
            for (Long l10 : q42.u()) {
                int i11 = i10 + 1;
                if (i10 != 0) {
                    sb2.append(", ");
                }
                sb2.append(l10);
                i10 = i11;
            }
            sb2.append('\n');
        }
        if (q42.t() != 0) {
            Q(4, sb2);
            sb2.append("status: ");
            int i12 = 0;
            for (Long l11 : q42.s()) {
                int i13 = i12 + 1;
                if (i12 != 0) {
                    sb2.append(", ");
                }
                sb2.append(l11);
                i12 = i13;
            }
            sb2.append('\n');
        }
        if (q42.x() != 0) {
            Q(4, sb2);
            sb2.append("dynamic_filter_timestamps: {");
            int i14 = 0;
            for (D4 d42 : q42.w()) {
                int i15 = i14 + 1;
                if (i14 != 0) {
                    sb2.append(", ");
                }
                sb2.append(d42.s() ? Integer.valueOf(d42.t()) : null);
                sb2.append(":");
                sb2.append(d42.u() ? Long.valueOf(d42.v()) : null);
                i14 = i15;
            }
            sb2.append("}\n");
        }
        if (q42.z() != 0) {
            Q(4, sb2);
            sb2.append("sequence_filter_timestamps: {");
            int i16 = 0;
            for (S4 s42 : q42.y()) {
                int i17 = i16 + 1;
                if (i16 != 0) {
                    sb2.append(", ");
                }
                sb2.append(s42.s() ? Integer.valueOf(s42.t()) : null);
                sb2.append(": [");
                Iterator it = s42.u().iterator();
                int i18 = 0;
                while (it.hasNext()) {
                    long longValue = ((Long) it.next()).longValue();
                    int i19 = i18 + 1;
                    if (i18 != 0) {
                        sb2.append(", ");
                    }
                    sb2.append(longValue);
                    i18 = i19;
                }
                sb2.append("]");
                i16 = i17;
            }
            sb2.append("}\n");
        }
        Q(3, sb2);
        sb2.append("}\n");
    }

    public static final void W(StringBuilder sb2, int i10, String str, Object obj) {
        if (obj == null) {
            return;
        }
        Q(i10 + 1, sb2);
        sb2.append(str);
        sb2.append(": ");
        sb2.append(obj);
        sb2.append('\n');
    }

    public static final void X(StringBuilder sb2, int i10, String str, X3 x32) {
        if (x32 == null) {
            return;
        }
        Q(i10, sb2);
        sb2.append(str);
        sb2.append(" {\n");
        if (x32.s()) {
            int C9 = x32.C();
            W(sb2, i10, "comparison_type", C9 != 1 ? C9 != 2 ? C9 != 3 ? C9 != 4 ? "BETWEEN" : "EQUAL" : "GREATER_THAN" : "LESS_THAN" : "UNKNOWN_COMPARISON_TYPE");
        }
        if (x32.t()) {
            W(sb2, i10, "match_as_float", Boolean.valueOf(x32.u()));
        }
        if (x32.v()) {
            W(sb2, i10, "comparison_value", x32.w());
        }
        if (x32.x()) {
            W(sb2, i10, "min_comparison_value", x32.y());
        }
        if (x32.z()) {
            W(sb2, i10, "max_comparison_value", x32.A());
        }
        Q(i10, sb2);
        sb2.append("}\n");
    }

    public static boolean f0(String str) {
        return str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310;
    }

    public static boolean g0(InterfaceC2334w0 interfaceC2334w0, int i10) {
        if (i10 < interfaceC2334w0.size() * 64) {
            return ((1 << (i10 % 64)) & ((Long) interfaceC2334w0.get(i10 / 64)).longValue()) != 0;
        }
        return false;
    }

    public static ArrayList h0(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        ArrayList arrayList = new ArrayList(length);
        for (int i10 = 0; i10 < length; i10++) {
            long j10 = 0;
            for (int i11 = 0; i11 < 64; i11++) {
                int i12 = (i10 * 64) + i11;
                if (i12 >= bitSet.length()) {
                    break;
                }
                if (bitSet.get(i12)) {
                    j10 |= 1 << i11;
                }
            }
            arrayList.add(Long.valueOf(j10));
        }
        return arrayList;
    }

    public static AbstractC2225l0 m0(AbstractC2225l0 abstractC2225l0, byte[] bArr) {
        C2155e0 a2 = C2155e0.a();
        if (a2 != null) {
            abstractC2225l0.getClass();
            abstractC2225l0.h(bArr, bArr.length, a2);
            return abstractC2225l0;
        }
        abstractC2225l0.getClass();
        int length = bArr.length;
        int i10 = com.google.android.gms.internal.measurement.O.f29847a;
        abstractC2225l0.h(bArr, length, C2155e0.f30190b);
        return abstractC2225l0;
    }

    public static int n0(M4 m42, String str) {
        for (int i10 = 0; i10 < ((N4) m42.f30299b).Z1(); i10++) {
            if (str.equals(((N4) m42.f30299b).a2(i10).u())) {
                return i10;
            }
        }
        return -1;
    }

    public static Bundle[] o0(InterfaceC2344x0 interfaceC2344x0) {
        ArrayList arrayList = new ArrayList();
        Iterator it = interfaceC2344x0.iterator();
        while (it.hasNext()) {
            I4 i42 = (I4) it.next();
            if (i42 != null) {
                Bundle bundle = new Bundle();
                for (I4 i43 : i42.C()) {
                    if (i43.u()) {
                        bundle.putString(i43.t(), i43.v());
                    } else if (i43.w()) {
                        bundle.putLong(i43.t(), i43.x());
                    } else if (i43.A()) {
                        bundle.putDouble(i43.t(), i43.B());
                    }
                }
                if (!bundle.isEmpty()) {
                    arrayList.add(bundle);
                }
            }
        }
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0032, code lost:
    
        r5 = new java.util.ArrayList();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
    
        if (r4 == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
    
        r3 = (android.os.Parcelable[]) r3;
        r4 = r3.length;
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003e, code lost:
    
        if (r7 >= r4) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0040, code lost:
    
        r8 = r3[r7];
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:
    
        if ((r8 instanceof android.os.Bundle) == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0046, code lost:
    
        r5.add(p0(false, (android.os.Bundle) r8));
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004f, code lost:
    
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0080, code lost:
    
        r0.put(r2, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0054, code lost:
    
        if ((r3 instanceof java.util.ArrayList) == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0056, code lost:
    
        r3 = (java.util.ArrayList) r3;
        r4 = r3.size();
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005d, code lost:
    
        if (r7 >= r4) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005f, code lost:
    
        r8 = r3.get(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0065, code lost:
    
        if ((r8 instanceof android.os.Bundle) == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0067, code lost:
    
        r5.add(p0(false, (android.os.Bundle) r8));
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0070, code lost:
    
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0075, code lost:
    
        if ((r3 instanceof android.os.Bundle) == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0077, code lost:
    
        r5.add(p0(false, (android.os.Bundle) r3));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.HashMap p0(boolean r10, android.os.Bundle r11) {
        /*
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.util.Set r1 = r11.keySet()
            java.util.Iterator r1 = r1.iterator()
        Ld:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L84
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r11.get(r2)
            boolean r4 = r3 instanceof android.os.Parcelable[]
            if (r4 != 0) goto L30
            boolean r5 = r3 instanceof java.util.ArrayList
            if (r5 != 0) goto L30
            boolean r5 = r3 instanceof android.os.Bundle
            if (r5 == 0) goto L2a
            goto L30
        L2a:
            if (r3 == 0) goto Ld
            r0.put(r2, r3)
            goto Ld
        L30:
            if (r10 == 0) goto Ld
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r6 = 0
            if (r4 == 0) goto L52
            android.os.Parcelable[] r3 = (android.os.Parcelable[]) r3
            int r4 = r3.length
            r7 = r6
        L3e:
            if (r7 >= r4) goto L80
            r8 = r3[r7]
            boolean r9 = r8 instanceof android.os.Bundle
            if (r9 == 0) goto L4f
            android.os.Bundle r8 = (android.os.Bundle) r8
            java.util.HashMap r8 = p0(r6, r8)
            r5.add(r8)
        L4f:
            int r7 = r7 + 1
            goto L3e
        L52:
            boolean r4 = r3 instanceof java.util.ArrayList
            if (r4 == 0) goto L73
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            int r4 = r3.size()
            r7 = r6
        L5d:
            if (r7 >= r4) goto L80
            java.lang.Object r8 = r3.get(r7)
            boolean r9 = r8 instanceof android.os.Bundle
            if (r9 == 0) goto L70
            android.os.Bundle r8 = (android.os.Bundle) r8
            java.util.HashMap r8 = p0(r6, r8)
            r5.add(r8)
        L70:
            int r7 = r7 + 1
            goto L5d
        L73:
            boolean r4 = r3 instanceof android.os.Bundle
            if (r4 == 0) goto L80
            android.os.Bundle r3 = (android.os.Bundle) r3
            java.util.HashMap r3 = p0(r6, r3)
            r5.add(r3)
        L80:
            r0.put(r2, r5)
            goto Ld
        L84:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: nc.H1.p0(boolean, android.os.Bundle):java.util.HashMap");
    }

    @Override // nc.y1
    public final void E() {
    }

    public final void H(Map map) {
        long j10;
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        String M8 = M("Date", map);
        if (TextUtils.isEmpty(M8)) {
            return;
        }
        try {
            j10 = ZonedDateTime.parse(M8, DateTimeFormatter.RFC_1123_DATE_TIME).toInstant().toEpochMilli();
        } catch (DateTimeParseException unused) {
            S s6 = c4390i0.f52673g;
            C4390i0.m(s6);
            s6.f52431j.c(M8, "Unable to parse header time, time");
            j10 = 0;
        }
        if (j10 > 0) {
            long elapsedRealtime = c4390i0.f52678l.elapsedRealtime();
            B();
            if (this.f52344f == 0) {
                this.f52343e = elapsedRealtime;
                this.f52344f = j10;
            }
        }
    }

    public final long I(long j10) {
        B();
        long j11 = this.f52344f;
        if (j11 == 0 || j10 == 0) {
            return 0L;
        }
        return (j11 - this.f52343e) + j10;
    }

    public final void O(StringBuilder sb2, int i10, InterfaceC2344x0 interfaceC2344x0) {
        if (interfaceC2344x0 == null) {
            return;
        }
        int i11 = i10 + 1;
        Iterator it = interfaceC2344x0.iterator();
        while (it.hasNext()) {
            I4 i42 = (I4) it.next();
            if (i42 != null) {
                Q(i11, sb2);
                sb2.append("param {\n");
                W(sb2, i11, "name", i42.s() ? ((C4390i0) this.f50144b).f52677k.b(i42.t()) : null);
                W(sb2, i11, "string_value", i42.u() ? i42.v() : null);
                W(sb2, i11, "int_value", i42.w() ? Long.valueOf(i42.x()) : null);
                W(sb2, i11, "double_value", i42.A() ? Double.valueOf(i42.B()) : null);
                if (i42.D() > 0) {
                    O(sb2, i11, i42.C());
                }
                Q(i11, sb2);
                sb2.append("}\n");
            }
        }
    }

    public final void P(StringBuilder sb2, int i10, U3 u32) {
        String str;
        if (u32 == null) {
            return;
        }
        Q(i10, sb2);
        sb2.append("filter {\n");
        if (u32.w()) {
            W(sb2, i10, "complement", Boolean.valueOf(u32.x()));
        }
        if (u32.y()) {
            W(sb2, i10, "param_name", ((C4390i0) this.f50144b).f52677k.b(u32.z()));
        }
        if (u32.s()) {
            int i11 = i10 + 1;
            C2119a4 t9 = u32.t();
            if (t9 != null) {
                Q(i11, sb2);
                sb2.append("string_filter {\n");
                if (t9.s()) {
                    switch (t9.A()) {
                        case 1:
                            str = "UNKNOWN_MATCH_TYPE";
                            break;
                        case 2:
                            str = "REGEXP";
                            break;
                        case 3:
                            str = "BEGINS_WITH";
                            break;
                        case 4:
                            str = "ENDS_WITH";
                            break;
                        case 5:
                            str = "PARTIAL";
                            break;
                        case 6:
                            str = "EXACT";
                            break;
                        default:
                            str = "IN_LIST";
                            break;
                    }
                    W(sb2, i11, "match_type", str);
                }
                if (t9.t()) {
                    W(sb2, i11, "expression", t9.u());
                }
                if (t9.v()) {
                    W(sb2, i11, "case_sensitive", Boolean.valueOf(t9.w()));
                }
                if (t9.y() > 0) {
                    Q(i10 + 2, sb2);
                    sb2.append("expression_list {\n");
                    for (String str2 : t9.x()) {
                        Q(i10 + 3, sb2);
                        sb2.append(str2);
                        sb2.append("\n");
                    }
                    sb2.append("}\n");
                }
                Q(i11, sb2);
                sb2.append("}\n");
            }
        }
        if (u32.u()) {
            X(sb2, i10 + 1, "number_filter", u32.v());
        }
        Q(i10, sb2);
        sb2.append("}\n");
    }

    public final void Y(W4 w42, Object obj) {
        Preconditions.checkNotNull(obj);
        w42.c();
        ((X4) w42.f30299b).H();
        w42.c();
        ((X4) w42.f30299b).J();
        w42.c();
        ((X4) w42.f30299b).L();
        if (obj instanceof String) {
            w42.c();
            ((X4) w42.f30299b).G((String) obj);
        } else if (obj instanceof Long) {
            long longValue = ((Long) obj).longValue();
            w42.c();
            ((X4) w42.f30299b).I(longValue);
        } else if (obj instanceof Double) {
            double doubleValue = ((Double) obj).doubleValue();
            w42.c();
            ((X4) w42.f30299b).K(doubleValue);
        } else {
            S s6 = ((C4390i0) this.f50144b).f52673g;
            C4390i0.m(s6);
            s6.f52428g.c(obj, "Ignoring invalid (type) user attribute value");
        }
    }

    public final void Z(H4 h42, Object obj) {
        Preconditions.checkNotNull(obj);
        h42.c();
        ((I4) h42.f30299b).H();
        h42.c();
        ((I4) h42.f30299b).J();
        h42.c();
        ((I4) h42.f30299b).L();
        h42.c();
        ((I4) h42.f30299b).O();
        if (obj instanceof String) {
            h42.j((String) obj);
            return;
        }
        if (obj instanceof Long) {
            h42.k(((Long) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            double doubleValue = ((Double) obj).doubleValue();
            h42.c();
            ((I4) h42.f30299b).K(doubleValue);
            return;
        }
        if (!(obj instanceof Bundle[])) {
            S s6 = ((C4390i0) this.f50144b).f52673g;
            C4390i0.m(s6);
            s6.f52428g.c(obj, "Ignoring invalid (type) event param value");
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : (Bundle[]) obj) {
            if (bundle != null) {
                H4 E10 = I4.E();
                for (String str : bundle.keySet()) {
                    H4 E11 = I4.E();
                    E11.i(str);
                    Object obj2 = bundle.get(str);
                    if (obj2 instanceof Long) {
                        E11.k(((Long) obj2).longValue());
                    } else if (obj2 instanceof String) {
                        E11.j((String) obj2);
                    } else if (obj2 instanceof Double) {
                        double doubleValue2 = ((Double) obj2).doubleValue();
                        E11.c();
                        ((I4) E11.f30299b).K(doubleValue2);
                    }
                    E10.c();
                    ((I4) E10.f30299b).M((I4) E11.f());
                }
                if (((I4) E10.f30299b).D() > 0) {
                    arrayList.add((I4) E10.f());
                }
            }
        }
        h42.c();
        ((I4) h42.f30299b).N(arrayList);
    }

    public final zzoh a0(String str, M4 m42, E4 e42, String str2) {
        int indexOf;
        C2117a2.a();
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        C4380f c4380f = c4390i0.f52671e;
        if (!c4380f.M(str, AbstractC4427z.f52922O0)) {
            return null;
        }
        long currentTimeMillis = c4390i0.f52678l.currentTimeMillis();
        HashSet hashSet = new HashSet(Arrays.asList(c4380f.I(str, AbstractC4427z.f52989t0).split(",")));
        E1 e12 = this.f52883c;
        A1 a12 = e12.f52289k;
        C4372c0 c4372c0 = e12.f52280b;
        C4372c0 c4372c02 = a12.f52883c.f52280b;
        E1.U(c4372c02);
        String O6 = c4372c02.O(str);
        Uri.Builder builder = new Uri.Builder();
        C4380f c4380f2 = ((C4390i0) a12.f50144b).f52671e;
        builder.scheme(c4380f2.I(str, AbstractC4427z.f52976m0));
        if (TextUtils.isEmpty(O6)) {
            builder.authority(c4380f2.I(str, AbstractC4427z.f52977n0));
        } else {
            String I10 = c4380f2.I(str, AbstractC4427z.f52977n0);
            StringBuilder sb2 = new StringBuilder(Rh.C.f(1, O6) + String.valueOf(I10).length());
            sb2.append(O6);
            sb2.append(".");
            sb2.append(I10);
            builder.authority(sb2.toString());
        }
        builder.path(c4380f2.I(str, AbstractC4427z.f52979o0));
        R(builder, "gmp_app_id", ((N4) m42.f30299b).H(), hashSet);
        c4380f.H();
        R(builder, "gmp_version", String.valueOf(161000L), hashSet);
        String B10 = ((N4) m42.f30299b).B();
        C4425y c4425y = AbstractC4427z.f52928R0;
        if (c4380f.M(str, c4425y)) {
            E1.U(c4372c0);
            if (c4372c0.V(str)) {
                B10 = "";
            }
        }
        R(builder, "app_instance_id", B10, hashSet);
        R(builder, "rdid", ((N4) m42.f30299b).y(), hashSet);
        R(builder, "bundle_id", m42.p(), hashSet);
        String o3 = e42.o();
        String f6 = AbstractC4418u0.f(o3, AbstractC4418u0.f52851f, AbstractC4418u0.f52846a);
        if (true != TextUtils.isEmpty(f6)) {
            o3 = f6;
        }
        R(builder, "app_event_name", o3, hashSet);
        R(builder, "app_version", String.valueOf(((N4) m42.f30299b).N()), hashSet);
        String m22 = ((N4) m42.f30299b).m2();
        if (c4380f.M(str, c4425y)) {
            E1.U(c4372c0);
            if (c4372c0.U(str) && !TextUtils.isEmpty(m22) && (indexOf = m22.indexOf(".")) != -1) {
                m22 = m22.substring(0, indexOf);
            }
        }
        R(builder, "os_version", m22, hashSet);
        R(builder, "timestamp", String.valueOf(e42.q()), hashSet);
        if (((N4) m42.f30299b).A()) {
            R(builder, "lat", "1", hashSet);
        }
        R(builder, "privacy_sandbox_version", String.valueOf(((N4) m42.f30299b).J0()), hashSet);
        R(builder, "trigger_uri_source", "1", hashSet);
        R(builder, "trigger_uri_timestamp", String.valueOf(currentTimeMillis), hashSet);
        R(builder, "request_uuid", str2, hashSet);
        List<I4> i10 = e42.i();
        Bundle bundle = new Bundle();
        for (I4 i42 : i10) {
            String t9 = i42.t();
            if (i42.A()) {
                bundle.putString(t9, String.valueOf(i42.B()));
            } else if (i42.y()) {
                bundle.putString(t9, String.valueOf(i42.z()));
            } else if (i42.u()) {
                bundle.putString(t9, i42.v());
            } else if (i42.w()) {
                bundle.putString(t9, String.valueOf(i42.x()));
            }
        }
        U(builder, c4380f.I(str, AbstractC4427z.f52987s0).split("\\|"), bundle, hashSet);
        List<X4> unmodifiableList = Collections.unmodifiableList(((N4) m42.f30299b).Y1());
        Bundle bundle2 = new Bundle();
        for (X4 x42 : unmodifiableList) {
            String u = x42.u();
            if (x42.B()) {
                bundle2.putString(u, String.valueOf(x42.C()));
            } else if (x42.z()) {
                bundle2.putString(u, String.valueOf(x42.A()));
            } else if (x42.v()) {
                bundle2.putString(u, x42.w());
            } else if (x42.x()) {
                bundle2.putString(u, String.valueOf(x42.y()));
            }
        }
        U(builder, c4380f.I(str, AbstractC4427z.f52985r0).split("\\|"), bundle2, hashSet);
        R(builder, "dma", true != ((N4) m42.f30299b).G0() ? "0" : "1", hashSet);
        if (!((N4) m42.f30299b).I0().isEmpty()) {
            R(builder, "dma_cps", ((N4) m42.f30299b).I0(), hashSet);
        }
        if (((N4) m42.f30299b).O0()) {
            C2298s4 P02 = ((N4) m42.f30299b).P0();
            if (!P02.G().isEmpty()) {
                R(builder, "dl_gclid", P02.G(), hashSet);
            }
            if (!P02.I().isEmpty()) {
                R(builder, "dl_gbraid", P02.I(), hashSet);
            }
            if (!P02.K().isEmpty()) {
                R(builder, "dl_gs", P02.K(), hashSet);
            }
            if (P02.M() > 0) {
                R(builder, "dl_ss_ts", String.valueOf(P02.M()), hashSet);
            }
            if (!P02.O().isEmpty()) {
                R(builder, "mr_gclid", P02.O(), hashSet);
            }
            if (!P02.Q().isEmpty()) {
                R(builder, "mr_gbraid", P02.Q(), hashSet);
            }
            if (!P02.S().isEmpty()) {
                R(builder, "mr_gs", P02.S(), hashSet);
            }
            if (P02.U() > 0) {
                R(builder, "mr_click_ts", String.valueOf(P02.U()), hashSet);
            }
        }
        return new zzoh(1, currentTimeMillis, builder.build().toString());
    }

    public final F4 b0(C4406o c4406o) {
        E4 I10 = F4.I();
        long j10 = c4406o.f52765f;
        I10.c();
        ((F4) I10.f30299b).Q(j10);
        long j11 = c4406o.f52764e;
        I10.c();
        ((F4) I10.f30299b).s(j11);
        zzbf zzbfVar = c4406o.f52766g;
        Objects.requireNonNull(zzbfVar);
        Bundle bundle = zzbfVar.f30820a;
        for (String str : bundle.keySet()) {
            H4 E10 = I4.E();
            E10.i(str);
            Object obj = bundle.get(str);
            Preconditions.checkNotNull(obj);
            Z(E10, obj);
            I10.m(E10);
        }
        String str2 = c4406o.f52762c;
        if (!TextUtils.isEmpty(str2) && bundle.get("_o") == null) {
            H4 E11 = I4.E();
            E11.i("_o");
            E11.j(str2);
            I10.l((I4) E11.f());
        }
        return (F4) I10.f();
    }

    public final String c0(L4 l42) {
        C2328v4 L02;
        StringBuilder m = j0.f.m("\nbatch {\n");
        if (l42.x()) {
            W(m, 0, "upload_subdomain", l42.y());
        }
        if (l42.v()) {
            W(m, 0, "sgtm_join_id", l42.w());
        }
        for (N4 n42 : l42.s()) {
            if (n42 != null) {
                Q(1, m);
                m.append("bundle {\n");
                if (n42.S()) {
                    W(m, 1, "protocol_version", Integer.valueOf(n42.S0()));
                }
                C4390i0 c4390i0 = (C4390i0) this.f50144b;
                C4380f c4380f = c4390i0.f52671e;
                C4364L c4364l = c4390i0.f52677k;
                if (c4380f.M(n42.s(), AbstractC4427z.f52918M0) && n42.y0()) {
                    W(m, 1, "session_stitching_token", n42.z0());
                }
                W(m, 1, SentryBaseEvent.JsonKeys.PLATFORM, n42.l2());
                if (n42.u()) {
                    W(m, 1, "gmp_version", Long.valueOf(n42.v()));
                }
                if (n42.w()) {
                    W(m, 1, "uploading_gmp_version", Long.valueOf(n42.x()));
                }
                if (n42.u0()) {
                    W(m, 1, "dynamite_version", Long.valueOf(n42.v0()));
                }
                if (n42.O()) {
                    W(m, 1, "config_version", Long.valueOf(n42.P()));
                }
                W(m, 1, "gmp_app_id", n42.H());
                W(m, 1, HiAnalyticsConstant.BI_KEY_APP_ID, n42.s());
                W(m, 1, "app_version", n42.t());
                if (n42.M()) {
                    W(m, 1, "app_version_major", Integer.valueOf(n42.N()));
                }
                W(m, 1, "firebase_instance_id", n42.L());
                if (n42.C()) {
                    W(m, 1, "dev_cert_hash", Long.valueOf(n42.D()));
                }
                W(m, 1, "app_store", n42.r2());
                if (n42.b2()) {
                    W(m, 1, "upload_timestamp_millis", Long.valueOf(n42.c2()));
                }
                if (n42.d2()) {
                    W(m, 1, "start_timestamp_millis", Long.valueOf(n42.e2()));
                }
                if (n42.f2()) {
                    W(m, 1, "end_timestamp_millis", Long.valueOf(n42.g2()));
                }
                if (n42.h2()) {
                    W(m, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(n42.i2()));
                }
                if (n42.j2()) {
                    W(m, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(n42.k2()));
                }
                W(m, 1, "app_instance_id", n42.B());
                W(m, 1, "resettable_device_id", n42.y());
                W(m, 1, "ds_id", n42.R());
                if (n42.z()) {
                    W(m, 1, "limited_ad_tracking", Boolean.valueOf(n42.A()));
                }
                W(m, 1, "os_version", n42.m2());
                W(m, 1, "device_model", n42.n2());
                W(m, 1, "user_default_language", n42.o2());
                if (n42.p2()) {
                    W(m, 1, "time_zone_offset_minutes", Integer.valueOf(n42.q2()));
                }
                if (n42.E()) {
                    W(m, 1, "bundle_sequential_index", Integer.valueOf(n42.F()));
                }
                if (n42.M0()) {
                    W(m, 1, "delivery_index", Integer.valueOf(n42.N0()));
                }
                if (n42.I()) {
                    W(m, 1, "service_upload", Boolean.valueOf(n42.J()));
                }
                W(m, 1, "health_monitor", n42.G());
                if (n42.s0()) {
                    W(m, 1, "retry_counter", Integer.valueOf(n42.t0()));
                }
                if (n42.w0()) {
                    W(m, 1, "consent_signals", n42.x0());
                }
                if (n42.F0()) {
                    W(m, 1, "is_dma_region", Boolean.valueOf(n42.G0()));
                }
                if (n42.H0()) {
                    W(m, 1, "core_platform_services", n42.I0());
                }
                if (n42.D0()) {
                    W(m, 1, "consent_diagnostics", n42.E0());
                }
                if (n42.A0()) {
                    W(m, 1, "target_os_version", Long.valueOf(n42.B0()));
                }
                C2117a2.a();
                if (c4380f.M(n42.s(), AbstractC4427z.f52922O0)) {
                    W(m, 1, "ad_services_version", Integer.valueOf(n42.J0()));
                    if (n42.K0() && (L02 = n42.L0()) != null) {
                        Q(2, m);
                        m.append("attribution_eligibility_status {\n");
                        W(m, 2, "eligible", Boolean.valueOf(L02.s()));
                        W(m, 2, "no_access_adservices_attribution_permission", Boolean.valueOf(L02.t()));
                        W(m, 2, "pre_r", Boolean.valueOf(L02.u()));
                        W(m, 2, "r_extensions_too_old", Boolean.valueOf(L02.v()));
                        W(m, 2, "adservices_extension_too_old", Boolean.valueOf(L02.w()));
                        W(m, 2, "ad_storage_not_allowed", Boolean.valueOf(L02.x()));
                        W(m, 2, "measurement_manager_disabled", Boolean.valueOf(L02.y()));
                        Q(2, m);
                        m.append("}\n");
                    }
                }
                if (n42.O0()) {
                    C2298s4 P02 = n42.P0();
                    Q(2, m);
                    m.append("ad_campaign_info {\n");
                    if (P02.F()) {
                        W(m, 2, "deep_link_gclid", P02.G());
                    }
                    if (P02.H()) {
                        W(m, 2, "deep_link_gbraid", P02.I());
                    }
                    if (P02.J()) {
                        W(m, 2, "deep_link_gad_source", P02.K());
                    }
                    if (P02.V()) {
                        W(m, 2, "deep_link_url", P02.W());
                    }
                    if (P02.L()) {
                        W(m, 2, "deep_link_session_millis", Long.valueOf(P02.M()));
                    }
                    if (P02.N()) {
                        W(m, 2, "market_referrer_gclid", P02.O());
                    }
                    if (P02.P()) {
                        W(m, 2, "market_referrer_gbraid", P02.Q());
                    }
                    if (P02.R()) {
                        W(m, 2, "market_referrer_gad_source", P02.S());
                    }
                    if (P02.T()) {
                        W(m, 2, "market_referrer_click_millis", Long.valueOf(P02.U()));
                    }
                    Q(2, m);
                    m.append("}\n");
                }
                if (n42.T()) {
                    W(m, 1, "batching_timestamp_millis", Long.valueOf(n42.U()));
                }
                if (n42.Q0()) {
                    V4 R02 = n42.R0();
                    Q(2, m);
                    m.append("sgtm_diagnostics {\n");
                    int w6 = R02.w();
                    W(m, 2, "upload_type", w6 != 1 ? w6 != 2 ? w6 != 3 ? w6 != 4 ? "SDK_SERVICE_UPLOAD" : "PACKAGE_SERVICE_UPLOAD" : "SDK_CLIENT_UPLOAD" : "GA_UPLOAD" : "UPLOAD_TYPE_UNKNOWN");
                    W(m, 2, "client_upload_eligibility", R02.s().name());
                    int x10 = R02.x();
                    W(m, 2, "service_upload_eligibility", x10 != 1 ? x10 != 2 ? x10 != 3 ? x10 != 4 ? x10 != 5 ? "NON_PLAY_MISSING_SGTM_SERVER_URL" : "MISSING_SGTM_PROXY_INFO" : "MISSING_SGTM_SETTINGS" : "NOT_IN_ROLLOUT" : "SERVICE_UPLOAD_ELIGIBLE" : "SERVICE_UPLOAD_ELIGIBILITY_UNKNOWN");
                    Q(2, m);
                    m.append("}\n");
                }
                if (n42.V()) {
                    B4 W5 = n42.W();
                    Q(2, m);
                    m.append("consent_info_extra {\n");
                    for (A4 a42 : W5.s()) {
                        Q(3, m);
                        m.append("limited_data_modes {\n");
                        int t9 = a42.t();
                        W(m, 3, "type", t9 != 1 ? t9 != 2 ? t9 != 3 ? t9 != 4 ? "AD_PERSONALIZATION" : "AD_USER_DATA" : "ANALYTICS_STORAGE" : "AD_STORAGE" : "CONSENT_TYPE_UNSPECIFIED");
                        int u = a42.u();
                        W(m, 3, "mode", u != 1 ? u != 2 ? "NO_DATA_MODE" : "LIMITED_MODE" : "NOT_LIMITED");
                        Q(3, m);
                        m.append("}\n");
                    }
                    Q(2, m);
                    m.append("}\n");
                }
                InterfaceC2344x0<X4> Y1 = n42.Y1();
                if (Y1 != null) {
                    for (X4 x42 : Y1) {
                        if (x42 != null) {
                            Q(2, m);
                            m.append("user_property {\n");
                            W(m, 2, "set_timestamp_millis", x42.s() ? Long.valueOf(x42.t()) : null);
                            W(m, 2, "name", c4364l.c(x42.u()));
                            W(m, 2, "string_value", x42.w());
                            W(m, 2, "int_value", x42.x() ? Long.valueOf(x42.y()) : null);
                            W(m, 2, "double_value", x42.B() ? Double.valueOf(x42.C()) : null);
                            Q(2, m);
                            m.append("}\n");
                        }
                    }
                }
                InterfaceC2344x0<C2348x4> K5 = n42.K();
                if (K5 != null) {
                    for (C2348x4 c2348x4 : K5) {
                        if (c2348x4 != null) {
                            Q(2, m);
                            m.append("audience_membership {\n");
                            if (c2348x4.s()) {
                                W(m, 2, "audience_id", Integer.valueOf(c2348x4.t()));
                            }
                            if (c2348x4.x()) {
                                W(m, 2, "new_audience", Boolean.valueOf(c2348x4.y()));
                            }
                            V(m, "current_data", c2348x4.u());
                            if (c2348x4.v()) {
                                V(m, "previous_data", c2348x4.w());
                            }
                            Q(2, m);
                            m.append("}\n");
                        }
                    }
                }
                List<F4> S12 = n42.S1();
                if (S12 != null) {
                    for (F4 f42 : S12) {
                        if (f42 != null) {
                            Q(2, m);
                            m.append("event {\n");
                            W(m, 2, "name", c4364l.a(f42.x()));
                            if (f42.y()) {
                                W(m, 2, "timestamp_millis", Long.valueOf(f42.z()));
                            }
                            if (c4380f.M(null, AbstractC4427z.f52956e1) && f42.E()) {
                                W(m, 2, "corrected_timestamp_millis", Long.valueOf(f42.F()));
                            }
                            if (f42.A()) {
                                W(m, 2, "previous_timestamp_millis", Long.valueOf(f42.B()));
                            }
                            if (f42.C()) {
                                W(m, 2, "count", Integer.valueOf(f42.D()));
                            }
                            if (f42.v() != 0) {
                                O(m, 2, (InterfaceC2344x0) f42.u());
                            }
                            Q(2, m);
                            m.append("}\n");
                        }
                    }
                }
                Q(1, m);
                m.append("}\n");
            }
        }
        m.append("} // End-of-batch\n");
        return m.toString();
    }

    public final String d0(Z3 z32) {
        StringBuilder m = j0.f.m("\nproperty_filter {\n");
        if (z32.s()) {
            W(m, 0, "filter_id", Integer.valueOf(z32.t()));
        }
        W(m, 0, "property_name", ((C4390i0) this.f50144b).f52677k.c(z32.u()));
        String S6 = S(z32.w(), z32.x(), z32.z());
        if (!S6.isEmpty()) {
            W(m, 0, "filter_type", S6);
        }
        P(m, 1, z32.v());
        m.append("}\n");
        return m.toString();
    }

    public final Parcelable e0(byte[] bArr, Parcelable.Creator creator) {
        Parcelable parcelable = null;
        if (bArr == null) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        try {
            try {
                obtain.unmarshall(bArr, 0, bArr.length);
                obtain.setDataPosition(0);
                parcelable = (Parcelable) creator.createFromParcel(obtain);
            } catch (Jb.a unused) {
                S s6 = ((C4390i0) this.f50144b).f52673g;
                C4390i0.m(s6);
                s6.f52428g.b("Failed to load parcelable from buffer");
            }
            return parcelable;
        } finally {
            obtain.recycle();
        }
    }

    public final List i0(InterfaceC2334w0 interfaceC2334w0, List list) {
        int i10;
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        ArrayList arrayList = new ArrayList(interfaceC2334w0);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if (num.intValue() < 0) {
                S s6 = c4390i0.f52673g;
                C4390i0.m(s6);
                s6.f52431j.c(num, "Ignoring negative bit index to be cleared");
            } else {
                int intValue = num.intValue() / 64;
                if (intValue >= arrayList.size()) {
                    S s10 = c4390i0.f52673g;
                    C4390i0.m(s10);
                    s10.f52431j.d(num, Integer.valueOf(arrayList.size()), "Ignoring bit index greater than bitSet size");
                } else {
                    arrayList.set(intValue, Long.valueOf(((Long) arrayList.get(intValue)).longValue() & (~(1 << (num.intValue() % 64)))));
                }
            }
        }
        int size = arrayList.size();
        int size2 = arrayList.size() - 1;
        while (true) {
            int i11 = size2;
            i10 = size;
            size = i11;
            if (size < 0 || ((Long) arrayList.get(size)).longValue() != 0) {
                break;
            }
            size2 = size - 1;
        }
        return arrayList.subList(0, i10);
    }

    public final boolean j0(long j10, long j11) {
        return j10 == 0 || j11 <= 0 || Math.abs(((C4390i0) this.f50144b).f52678l.currentTimeMillis() - j10) > j11;
    }

    public final long k0(byte[] bArr) {
        Preconditions.checkNotNull(bArr);
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        K1 k12 = c4390i0.f52676j;
        C4390i0.k(k12);
        k12.B();
        MessageDigest U10 = K1.U();
        if (U10 != null) {
            return K1.V(U10.digest(bArr));
        }
        S s6 = c4390i0.f52673g;
        C4390i0.m(s6);
        s6.f52428g.b("Failed to get MD5");
        return 0L;
    }

    public final byte[] l0(byte[] bArr) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            S s6 = ((C4390i0) this.f50144b).f52673g;
            C4390i0.m(s6);
            s6.f52428g.c(e10, "Failed to gzip content");
            throw e10;
        }
    }
}
