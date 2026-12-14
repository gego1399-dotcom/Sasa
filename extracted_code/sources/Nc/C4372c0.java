package nc;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.C2120a5;
import com.google.android.gms.internal.measurement.C2129b4;
import com.google.android.gms.internal.measurement.C2159e4;
import com.google.android.gms.internal.measurement.C2169f4;
import com.google.android.gms.internal.measurement.C2179g4;
import com.google.android.gms.internal.measurement.C2189h4;
import com.google.android.gms.internal.measurement.C2199i4;
import com.google.android.gms.internal.measurement.C2209j4;
import com.google.android.gms.internal.measurement.C2238m3;
import com.google.android.gms.internal.measurement.C2249n4;
import com.google.android.gms.internal.measurement.C2364z0;
import com.google.android.gms.internal.measurement.V2;
import com.google.android.gms.internal.measurement.W2;
import com.google.android.gms.internal.measurement.Z4;
import dc.C2914i0;
import h5.C3550e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import y.C5263f;

/* renamed from: nc.c0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4372c0 extends y1 implements InterfaceC4377e {

    /* renamed from: e, reason: collision with root package name */
    public final C5263f f52582e;

    /* renamed from: f, reason: collision with root package name */
    public final C5263f f52583f;

    /* renamed from: g, reason: collision with root package name */
    public final C5263f f52584g;

    /* renamed from: h, reason: collision with root package name */
    public final C5263f f52585h;

    /* renamed from: i, reason: collision with root package name */
    public final C5263f f52586i;

    /* renamed from: j, reason: collision with root package name */
    public final C5263f f52587j;

    /* renamed from: k, reason: collision with root package name */
    public final C5263f f52588k;

    /* renamed from: l, reason: collision with root package name */
    public final C3550e f52589l;
    public final io.flutter.plugin.platform.y m;
    public final C5263f n;

    /* renamed from: o, reason: collision with root package name */
    public final C5263f f52590o;

    /* renamed from: p, reason: collision with root package name */
    public final C5263f f52591p;

    public C4372c0(E1 e12) {
        super(e12);
        this.f52582e = new C5263f(0);
        this.f52583f = new C5263f(0);
        this.f52584g = new C5263f(0);
        this.f52585h = new C5263f(0);
        this.f52586i = new C5263f(0);
        this.f52587j = new C5263f(0);
        this.n = new C5263f(0);
        this.f52590o = new C5263f(0);
        this.f52591p = new C5263f(0);
        this.f52588k = new C5263f(0);
        this.f52589l = new C3550e(this);
        this.m = new io.flutter.plugin.platform.y(26, this);
    }

    public static final C5263f L(C2209j4 c2209j4) {
        C5263f c5263f = new C5263f(0);
        for (C2249n4 c2249n4 : c2209j4.w()) {
            c5263f.put(c2249n4.s(), c2249n4.t());
        }
        return c5263f;
    }

    public static final EnumC4414s0 M(int i10) {
        int i11 = i10 - 1;
        if (i11 == 1) {
            return EnumC4414s0.AD_STORAGE;
        }
        if (i11 == 2) {
            return EnumC4414s0.ANALYTICS_STORAGE;
        }
        if (i11 == 3) {
            return EnumC4414s0.AD_USER_DATA;
        }
        if (i11 != 4) {
            return null;
        }
        return EnumC4414s0.AD_PERSONALIZATION;
    }

    @Override // nc.y1
    public final void E() {
    }

    public final EnumC4411q0 F(String str, EnumC4414s0 enumC4414s0) {
        B();
        H(str);
        C2159e4 X10 = X(str);
        if (X10 != null) {
            Iterator it = X10.x().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C2129b4 c2129b4 = (C2129b4) it.next();
                if (M(c2129b4.s()) == enumC4414s0) {
                    int t9 = c2129b4.t() - 1;
                    if (t9 == 1) {
                        return EnumC4411q0.GRANTED;
                    }
                    if (t9 == 2) {
                        return EnumC4411q0.DENIED;
                    }
                }
            }
        }
        return EnumC4411q0.UNINITIALIZED;
    }

    public final boolean G(String str) {
        B();
        H(str);
        C2159e4 X10 = X(str);
        if (X10 == null) {
            return false;
        }
        for (C2129b4 c2129b4 : X10.s()) {
            if (c2129b4.s() == 3 && c2129b4.u() == 3) {
                return true;
            }
        }
        return false;
    }

    public final void H(String str) {
        C();
        B();
        Preconditions.checkNotEmpty(str);
        C5263f c5263f = this.f52587j;
        if (c5263f.get(str) == null) {
            C4395k c4395k = this.f52883c.f52282d;
            E1.U(c4395k);
            C2914i0 J02 = c4395k.J0(str);
            C5263f c5263f2 = this.f52591p;
            C5263f c5263f3 = this.f52590o;
            C5263f c5263f4 = this.n;
            C5263f c5263f5 = this.f52582e;
            if (J02 != null) {
                C2199i4 c2199i4 = (C2199i4) K(str, (byte[]) J02.f42130b).j();
                I(str, c2199i4);
                c5263f5.put(str, L((C2209j4) c2199i4.f()));
                c5263f.put(str, (C2209j4) c2199i4.f());
                J(str, (C2209j4) c2199i4.f());
                c5263f4.put(str, ((C2209j4) c2199i4.f30299b).D());
                c5263f3.put(str, (String) J02.f42131c);
                c5263f2.put(str, (String) J02.f42132d);
                return;
            }
            c5263f5.put(str, null);
            this.f52584g.put(str, null);
            this.f52583f.put(str, null);
            this.f52585h.put(str, null);
            this.f52586i.put(str, null);
            c5263f.put(str, null);
            c5263f4.put(str, null);
            c5263f3.put(str, null);
            c5263f2.put(str, null);
            this.f52588k.put(str, null);
        }
    }

    public final void I(String str, C2199i4 c2199i4) {
        ArrayList arrayList;
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int i10 = 0;
        C5263f c5263f = new C5263f(0);
        C5263f c5263f2 = new C5263f(0);
        C5263f c5263f3 = new C5263f(0);
        Iterator it = Collections.unmodifiableList(((C2209j4) c2199i4.f30299b).C()).iterator();
        while (it.hasNext()) {
            hashSet.add(((C2169f4) it.next()).s());
        }
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        C4380f c4380f = c4390i0.f52671e;
        S s6 = c4390i0.f52673g;
        C4425y c4425y = AbstractC4427z.V0;
        if (c4380f.M(null, c4425y)) {
            arrayList2.addAll(Collections.unmodifiableList(((C2209j4) c2199i4.f30299b).I()));
        }
        while (i10 < ((C2209j4) c2199i4.f30299b).x()) {
            C2179g4 c2179g4 = (C2179g4) ((C2209j4) c2199i4.f30299b).y(i10).j();
            if (c2179g4.i().isEmpty()) {
                C4390i0.m(s6);
                s6.f52431j.b("EventConfig contained null event name");
                arrayList = arrayList2;
            } else {
                String i11 = c2179g4.i();
                arrayList = arrayList2;
                String f6 = AbstractC4418u0.f(c2179g4.i(), AbstractC4418u0.f52846a, AbstractC4418u0.f52851f);
                if (!TextUtils.isEmpty(f6)) {
                    c2179g4.c();
                    ((C2189h4) c2179g4.f30299b).z(f6);
                    c2199i4.c();
                    ((C2209j4) c2199i4.f30299b).L(i10, (C2189h4) c2179g4.f());
                }
                if (((C2189h4) c2179g4.f30299b).t() && ((C2189h4) c2179g4.f30299b).u()) {
                    c5263f.put(i11, Boolean.TRUE);
                }
                if (((C2189h4) c2179g4.f30299b).v() && ((C2189h4) c2179g4.f30299b).w()) {
                    c5263f2.put(c2179g4.i(), Boolean.TRUE);
                }
                if (((C2189h4) c2179g4.f30299b).x()) {
                    if (((C2189h4) c2179g4.f30299b).y() < 2 || ((C2189h4) c2179g4.f30299b).y() > 65535) {
                        C4390i0.m(s6);
                        s6.f52431j.d(c2179g4.i(), Integer.valueOf(((C2189h4) c2179g4.f30299b).y()), "Invalid sampling rate. Event name, sample rate");
                    } else {
                        c5263f3.put(c2179g4.i(), Integer.valueOf(((C2189h4) c2179g4.f30299b).y()));
                    }
                }
            }
            i10++;
            arrayList2 = arrayList;
        }
        ArrayList arrayList3 = arrayList2;
        this.f52583f.put(str, hashSet);
        if (c4390i0.f52671e.M(null, c4425y)) {
            this.f52586i.put(str, arrayList3);
        }
        this.f52584g.put(str, c5263f);
        this.f52585h.put(str, c5263f2);
        this.f52588k.put(str, c5263f3);
    }

    public final void J(String str, C2209j4 c2209j4) {
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        int B10 = c2209j4.B();
        C3550e c3550e = this.f52589l;
        if (B10 == 0) {
            c3550e.e(str);
            return;
        }
        S s6 = c4390i0.f52673g;
        C4390i0.m(s6);
        s6.f52434o.c(Integer.valueOf(c2209j4.B()), "EES programs found");
        C2120a5 c2120a5 = (C2120a5) c2209j4.A().get(0);
        try {
            W2 w22 = new W2();
            B.V0 v02 = w22.f30040a;
            ((HashMap) ((V2) v02.f1079d).f30021b).put("internal.remoteConfig", new CallableC4369b0(this, str, 2));
            ((HashMap) ((V2) v02.f1079d).f30021b).put("internal.appMetadata", new CallableC4369b0(this, str, 0));
            ((HashMap) ((V2) v02.f1079d).f30021b).put("internal.logger", new A6.a(3, this));
            w22.b(c2120a5);
            c3550e.d(str, w22);
            C4390i0.m(s6);
            Kl.b bVar = s6.f52434o;
            bVar.d(str, Integer.valueOf(c2120a5.t().t()), "EES program loaded for appId, activities");
            for (Z4 z42 : c2120a5.t().s()) {
                C4390i0.m(s6);
                bVar.c(z42.s(), "EES program activity");
            }
        } catch (C2238m3 unused) {
            S s10 = c4390i0.f52673g;
            C4390i0.m(s10);
            s10.f52428g.c(str, "Failed to load EES program. appId");
        }
    }

    public final C2209j4 K(String str, byte[] bArr) {
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        if (bArr == null) {
            return C2209j4.K();
        }
        try {
            C2209j4 c2209j4 = (C2209j4) ((C2199i4) H1.m0(C2209j4.J(), bArr)).f();
            S s6 = c4390i0.f52673g;
            C4390i0.m(s6);
            s6.f52434o.d(c2209j4.s() ? Long.valueOf(c2209j4.t()) : null, c2209j4.u() ? c2209j4.v() : null, "Parsed config. version, gmp_app_id");
            return c2209j4;
        } catch (C2364z0 e10) {
            S s10 = c4390i0.f52673g;
            C4390i0.m(s10);
            s10.f52431j.d(S.J(str), e10, "Unable to merge remote config. appId");
            return C2209j4.K();
        } catch (RuntimeException e11) {
            S s11 = c4390i0.f52673g;
            C4390i0.m(s11);
            s11.f52431j.d(S.J(str), e11, "Unable to merge remote config. appId");
            return C2209j4.K();
        }
    }

    public final C2209j4 N(String str) {
        C();
        B();
        Preconditions.checkNotEmpty(str);
        H(str);
        return (C2209j4) this.f52587j.get(str);
    }

    public final String O(String str) {
        B();
        H(str);
        return (String) this.n.get(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0468, code lost:
    
        r9.C();
        r9.B();
        com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r29);
        r0 = r9.s0();
        r0.delete("property_filters", "app_id=? and audience_id=?", new java.lang.String[]{r29, java.lang.String.valueOf(r26)});
        r0.delete("event_filters", "app_id=? and audience_id=?", new java.lang.String[]{r29, java.lang.String.valueOf(r26)});
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x048b, code lost:
    
        r1 = r24;
        r3 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x034c, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0330, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x02d4, code lost:
    
        r0 = r14.f52673g;
        nc.C4390i0.m(r0);
        r0 = r0.f52431j;
        r4 = nc.S.J(r29);
        r6 = java.lang.Integer.valueOf(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x02e9, code lost:
    
        if (r7.s() == false) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x02eb, code lost:
    
        r21 = java.lang.Integer.valueOf(r7.t());
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x02fd, code lost:
    
        r0.e("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", r4, r6, java.lang.String.valueOf(r21));
        r25 = r3;
        r26 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x02fb, code lost:
    
        r21 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x02f6, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0390, code lost:
    
        r25 = r3;
        r26 = r5;
        r3 = r23.u().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x03a0, code lost:
    
        if (r3.hasNext() == false) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x03a2, code lost:
    
        r5 = (com.google.android.gms.internal.measurement.Z3) r3.next();
        r9.C();
        r9.B();
        com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r29);
        com.google.android.gms.common.internal.Preconditions.checkNotNull(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x03bc, code lost:
    
        if (r5.u().isEmpty() == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x03e8, code lost:
    
        r6 = r5.a();
        r7 = new android.content.ContentValues();
        r7.put(r1, r29);
        r23 = r1;
        r7.put(r0, java.lang.Integer.valueOf(r26));
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0401, code lost:
    
        if (r5.s() == false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0403, code lost:
    
        r1 = java.lang.Integer.valueOf(r5.t());
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x040d, code lost:
    
        r7.put("filter_id", r1);
        r27 = r0;
        r7.put("property_name", r5.u());
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x041f, code lost:
    
        if (r5.y() == false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0421, code lost:
    
        r0 = java.lang.Boolean.valueOf(r5.z());
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x042b, code lost:
    
        r7.put("session_scoped", r0);
        r7.put("data", r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x043d, code lost:
    
        if (r9.s0().insertWithOnConflict("property_filters", null, r7, 5) != (-1)) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0452, code lost:
    
        r1 = r23;
        r0 = r27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x043f, code lost:
    
        r0 = r14.f52673g;
        nc.C4390i0.m(r0);
        r0.f52428g.c(nc.S.J(r29), "Failed to insert property filter (got -1). appId");
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0450, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0458, code lost:
    
        r1 = r14.f52673g;
        nc.C4390i0.m(r1);
        r1.f52428g.d(nc.S.J(r29), r0, "Error storing property filter. appId");
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x042a, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x040c, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x03be, code lost:
    
        r0 = r14.f52673g;
        nc.C4390i0.m(r0);
        r0 = r0.f52431j;
        r3 = nc.S.J(r29);
        r4 = java.lang.Integer.valueOf(r26);
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x03d3, code lost:
    
        if (r5.s() == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x03d5, code lost:
    
        r5 = java.lang.Integer.valueOf(r5.t());
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x03df, code lost:
    
        r0.e("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", r3, r4, java.lang.String.valueOf(r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x03de, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x026a, code lost:
    
        r6 = r0.u().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0276, code lost:
    
        if (r6.hasNext() == false) goto L200;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0282, code lost:
    
        if (((com.google.android.gms.internal.measurement.Z3) r6.next()).s() != false) goto L208;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0284, code lost:
    
        r0 = r14.f52673g;
        nc.C4390i0.m(r0);
        r0.f52431j.d(nc.S.J(r29), java.lang.Integer.valueOf(r5), "Property filter with no ID. Audience definition ignored. appId, audienceId");
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x029a, code lost:
    
        r6 = r0.x().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x02a2, code lost:
    
        r7 = r6.hasNext();
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x02a6, code lost:
    
        r23 = r0;
        r0 = "audience_id";
        r24 = r1;
        r1 = com.huawei.hms.support.hianalytics.HiAnalyticsConstant.BI_KEY_APP_ID;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x02b6, code lost:
    
        if (r7 == false) goto L210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x02b8, code lost:
    
        r7 = (com.google.android.gms.internal.measurement.S3) r6.next();
        r9.C();
        r9.B();
        com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r29);
        com.google.android.gms.common.internal.Preconditions.checkNotNull(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x02d2, code lost:
    
        if (r7.u().isEmpty() == false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x030a, code lost:
    
        r25 = r3;
        r3 = r7.a();
        r26 = r5;
        r5 = new android.content.ContentValues();
        r5.put(com.huawei.hms.support.hianalytics.HiAnalyticsConstant.BI_KEY_APP_ID, r29);
        r5.put("audience_id", java.lang.Integer.valueOf(r26));
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0325, code lost:
    
        if (r7.s() == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0327, code lost:
    
        r0 = java.lang.Integer.valueOf(r7.t());
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0331, code lost:
    
        r5.put("filter_id", r0);
        r5.put("event_name", r7.u());
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0341, code lost:
    
        if (r7.C() == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0343, code lost:
    
        r0 = java.lang.Boolean.valueOf(r7.D());
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x034d, code lost:
    
        r5.put("session_scoped", r0);
        r5.put("data", r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x035f, code lost:
    
        if (r9.s0().insertWithOnConflict("event_filters", null, r5, 5) != (-1)) goto L211;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0361, code lost:
    
        r0 = r14.f52673g;
        nc.C4390i0.m(r0);
        r0.f52428g.c(nc.S.J(r29), "Failed to insert event filter (got -1). appId");
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0374, code lost:
    
        r0 = r23;
        r1 = r24;
        r3 = r25;
        r5 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0372, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x037e, code lost:
    
        r1 = r14.f52673g;
        nc.C4390i0.m(r1);
        r1.f52428g.d(nc.S.J(r29), r0, "Error storing event filter. appId");
     */
    /* JADX WARN: Removed duplicated region for block: B:184:0x05f7 A[Catch: SQLiteException -> 0x0608, TRY_LEAVE, TryCatch #0 {SQLiteException -> 0x0608, blocks: (B:182:0x05e0, B:184:0x05f7), top: B:181:0x05e0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void P(java.lang.String r29, java.lang.String r30, java.lang.String r31, byte[] r32) {
        /*
            Method dump skipped, instructions count: 1587
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nc.C4372c0.P(java.lang.String, java.lang.String, java.lang.String, byte[]):void");
    }

    public final boolean Q(String str, String str2) {
        Boolean bool;
        B();
        H(str);
        if ("1".equals(f(str, "measurement.upload.blacklist_internal")) && K1.e0(str2)) {
            return true;
        }
        if ("1".equals(f(str, "measurement.upload.blacklist_public")) && K1.A0(str2)) {
            return true;
        }
        Map map = (Map) this.f52584g.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final boolean R(String str, String str2) {
        Boolean bool;
        B();
        H(str);
        if ("ecommerce_purchase".equals(str2) || "purchase".equals(str2) || "refund".equals(str2)) {
            return true;
        }
        Map map = (Map) this.f52585h.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final List S(String str) {
        B();
        H(str);
        return (List) this.f52586i.get(str);
    }

    public final int T(String str, String str2) {
        Integer num;
        B();
        H(str);
        Map map = (Map) this.f52588k.get(str);
        if (map == null || (num = (Integer) map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    public final boolean U(String str) {
        B();
        H(str);
        C5263f c5263f = this.f52583f;
        if (c5263f.get(str) != null) {
            return ((Set) c5263f.get(str)).contains("os_version") || ((Set) c5263f.get(str)).contains("device_info");
        }
        return false;
    }

    public final boolean V(String str) {
        B();
        H(str);
        C5263f c5263f = this.f52583f;
        return c5263f.get(str) != null && ((Set) c5263f.get(str)).contains("app_instance_id");
    }

    public final boolean W(String str, EnumC4414s0 enumC4414s0) {
        B();
        H(str);
        C2159e4 X10 = X(str);
        if (X10 == null) {
            return false;
        }
        for (C2129b4 c2129b4 : X10.s()) {
            if (enumC4414s0 == M(c2129b4.s())) {
                return c2129b4.t() == 2;
            }
        }
        return false;
    }

    public final C2159e4 X(String str) {
        B();
        H(str);
        C2209j4 N4 = N(str);
        if (N4 == null || !N4.E()) {
            return null;
        }
        return N4.F();
    }

    @Override // nc.InterfaceC4377e
    public final String f(String str, String str2) {
        B();
        H(str);
        Map map = (Map) this.f52582e.get(str);
        if (map != null) {
            return (String) map.get(str2);
        }
        return null;
    }
}
