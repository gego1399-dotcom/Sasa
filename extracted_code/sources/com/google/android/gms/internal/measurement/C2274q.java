package com.google.android.gms.internal.measurement;

import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.logging.Level;

/* renamed from: com.google.android.gms.internal.measurement.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2274q extends AbstractC2146d1 {

    /* renamed from: f, reason: collision with root package name */
    public static final Set f30367f;

    /* renamed from: g, reason: collision with root package name */
    public static final i9 f30368g;

    /* renamed from: h, reason: collision with root package name */
    public static final C2254o f30369h;

    /* renamed from: b, reason: collision with root package name */
    public final String f30370b;

    /* renamed from: c, reason: collision with root package name */
    public final Level f30371c;

    /* renamed from: d, reason: collision with root package name */
    public final Set f30372d;

    /* renamed from: e, reason: collision with root package name */
    public final i9 f30373e;

    static {
        Set unmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(G8.f29700a, X8.f30080a, Y8.f30104a)));
        f30367f = unmodifiableSet;
        i9 i9Var = new i9(AbstractC2339w5.b(unmodifiableSet));
        f30368g = i9Var;
        f30369h = new C2254o(Level.ALL, unmodifiableSet, i9Var);
    }

    public /* synthetic */ C2274q(String str, Level level, Set set, i9 i9Var) {
        super(str);
        this.f30370b = A8.b(str);
        this.f30371c = level;
        this.f30372d = set;
        this.f30373e = i9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01a7, code lost:
    
        if (r3 != 0) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01a9, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01ac, code lost:
    
        r18 = com.google.android.gms.internal.measurement.b9.f30159e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01ae, code lost:
    
        if (r12 != r6) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01b0, code lost:
    
        if (r7 == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01b4, code lost:
    
        r7 = com.google.android.gms.internal.measurement.b9.f30159e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01b6, code lost:
    
        r24 = r3;
        r25 = r13;
        r26 = r14;
        r18 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x024c, code lost:
    
        r2 = com.google.android.gms.internal.measurement.a9.f30140f[(r0 | ' ') - 97];
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0255, code lost:
    
        if (r24 != 0) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0257, code lost:
    
        if (r2 == null) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x025e, code lost:
    
        if ((r2.f30144c & 128) == 0) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0261, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0262, code lost:
    
        r12 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0264, code lost:
    
        if (r2 == null) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0266, code lost:
    
        r7.getClass();
        r0 = r2.f30144c;
        r6 = r2.f30143b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x026e, code lost:
    
        if (r6 == 1) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0271, code lost:
    
        if (r6 == 2) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0275, code lost:
    
        if (r6 == r17) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0278, code lost:
    
        if (r6 == 4) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x027b, code lost:
    
        if (r6 != 5) goto L302;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x027f, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0280, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0285, code lost:
    
        if (r7.b(r0, r3) == false) goto L303;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0289, code lost:
    
        if (r8 >= 10) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x028b, code lost:
    
        r0 = com.google.android.gms.internal.measurement.C2363z.f30511d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0291, code lost:
    
        if (r7.a() == false) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0293, code lost:
    
        r0 = (com.google.android.gms.internal.measurement.C2363z[]) com.google.android.gms.internal.measurement.C2363z.f30511d.get(r2);
        com.google.android.gms.internal.measurement.AbstractC2280q5.a(r0, "default parameter");
        r0 = r0[r8];
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x02fc, code lost:
    
        r2 = r0.f1952a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0300, code lost:
    
        if (r2 >= 32) goto L204;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0302, code lost:
    
        r10.f30123b |= 1 << r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x030b, code lost:
    
        r10.f30124c = java.lang.Math.max(r10.f30124c, r2);
        r11.f(r10.f30127f, r5, r4, r9);
        r2 = r0.f1952a;
        r3 = r10.f30125d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x031d, code lost:
    
        if (r2 >= r3.length) goto L210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x031f, code lost:
    
        r2 = r3[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0321, code lost:
    
        if (r2 == null) goto L209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0323, code lost:
    
        r0.z(r10, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0327, code lost:
    
        r9.append("null");
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x032d, code lost:
    
        r9.append("[ERROR: MISSING LOG ARGUMENT]");
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x02a3, code lost:
    
        r0 = new com.google.android.gms.internal.measurement.C2363z(r8, r2, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x02af, code lost:
    
        throw com.google.android.gms.internal.measurement.C.a(r5, "invalid format specifier", r12, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x027d, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x02b6, code lost:
    
        if (r0 == 't') goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x02ba, code lost:
    
        if (r0 != 'T') goto L182;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x02c0, code lost:
    
        if (r0 == 'h') goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x02c4, code lost:
    
        if (r0 != 'H') goto L305;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x02cc, code lost:
    
        throw com.google.android.gms.internal.measurement.C.a(r5, "invalid format specification", r12, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x02d1, code lost:
    
        if (r7.b(160, false) == false) goto L306;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x02d3, code lost:
    
        r0 = new com.google.android.gms.internal.measurement.A(r7, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x02de, code lost:
    
        throw com.google.android.gms.internal.measurement.C.a(r5, "invalid format specification", r12, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x02e3, code lost:
    
        if (r7.b(160, false) == false) goto L307;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x02e5, code lost:
    
        r6 = r6 + 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x02eb, code lost:
    
        if (r6 > r4.length()) goto L308;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x02ed, code lost:
    
        r0 = com.google.android.gms.internal.measurement.EnumC2343x.a(r4.charAt(r12));
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x02f5, code lost:
    
        if (r0 == null) goto L309;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x02f7, code lost:
    
        r0 = com.google.android.gms.internal.measurement.C2353y.A(r8, r0, r7);
        r12 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x034b, code lost:
    
        throw com.google.android.gms.internal.measurement.C.b(r12, "illegal date/time conversion", r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0352, code lost:
    
        throw com.google.android.gms.internal.measurement.C.b(r5, "truncated format specifier", r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x0357, code lost:
    
        throw com.google.android.gms.internal.measurement.C.a(r5, "invalid format specification", r12, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x01c0, code lost:
    
        if (true == r7) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x01c2, code lost:
    
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x01c6, code lost:
    
        if (r12 != r6) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x01cf, code lost:
    
        r7 = r12 + 1;
        r24 = r3;
        r3 = r4.charAt(r12);
        r25 = r13;
        r26 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x01df, code lost:
    
        if (r3 < ' ') goto L320;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x01e3, code lost:
    
        if (r3 <= '0') goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x01e8, code lost:
    
        r18 = r15;
        r14 = ((int) ((com.google.android.gms.internal.measurement.b9.f30158d >>> ((r3 - ' ') * 3)) & 7)) - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x01f9, code lost:
    
        if (r14 >= 0) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x0210, code lost:
    
        r3 = 1 << r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x0216, code lost:
    
        if ((r2 & r3) != 0) goto L292;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x0218, code lost:
    
        r2 = r2 | r3;
        r12 = r7;
        r15 = r18;
        r3 = r24;
        r13 = r25;
        r14 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x0229, code lost:
    
        throw com.google.android.gms.internal.measurement.C.b(r12, "repeated flag", r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x01fd, code lost:
    
        if (r3 != '.') goto L311;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x01ff, code lost:
    
        r7 = new com.google.android.gms.internal.measurement.b9(r2, -1, com.google.android.gms.internal.measurement.b9.e(r7, r6, r4));
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x020f, code lost:
    
        throw com.google.android.gms.internal.measurement.C.b(r12, "invalid flag", r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x01e5, code lost:
    
        r18 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x022c, code lost:
    
        if (r3 > '9') goto L294;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x022e, code lost:
    
        r3 = r3 - '0';
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x0230, code lost:
    
        if (r7 != r6) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x0239, code lost:
    
        r13 = r7 + 1;
        r14 = r4.charAt(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x0241, code lost:
    
        if (r14 != '.') goto L218;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x0358, code lost:
    
        r14 = (char) (r14 - '0');
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x0361, code lost:
    
        if (r14 >= '\n') goto L298;
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0363, code lost:
    
        r3 = (r3 * 10) + r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x0369, code lost:
    
        if (r3 > 999999) goto L299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x036b, code lost:
    
        r7 = r13;
        r17 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x0376, code lost:
    
        throw com.google.android.gms.internal.measurement.C.a(r12, "width too large", r6, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x037d, code lost:
    
        throw com.google.android.gms.internal.measurement.C.b(r7, "invalid width character", r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x0243, code lost:
    
        r7 = new com.google.android.gms.internal.measurement.b9(r2, r3, com.google.android.gms.internal.measurement.b9.e(r13, r6, r4));
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x0232, code lost:
    
        r7 = new com.google.android.gms.internal.measurement.b9(r2, r3, -1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x0382, code lost:
    
        throw com.google.android.gms.internal.measurement.C.b(r12, "invalid flag", r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x01c8, code lost:
    
        r7 = new com.google.android.gms.internal.measurement.b9(r2, -1, -1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x01c4, code lost:
    
        r2 = 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x01ab, code lost:
    
        r7 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x0399, code lost:
    
        throw com.google.android.gms.internal.measurement.C.c(r5, "unterminated parameter", r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x0156, code lost:
    
        throw com.google.android.gms.internal.measurement.C.c(r5, "unterminated parameter", r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x015d, code lost:
    
        throw com.google.android.gms.internal.measurement.C.a(r5, "index has leading zero", r6, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x0164, code lost:
    
        throw com.google.android.gms.internal.measurement.C.a(r5, "missing index", r6, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x0167, code lost:
    
        if (r0 != '<') goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x016a, code lost:
    
        if (r8 == (-1)) goto L300;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x0170, code lost:
    
        if (r6 == r4.length()) goto L301;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x0172, code lost:
    
        r4.charAt(r6);
        r12 = r6;
        r6 = r21 + 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x017e, code lost:
    
        throw com.google.android.gms.internal.measurement.C.c(r5, "unterminated parameter", r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x0185, code lost:
    
        throw com.google.android.gms.internal.measurement.C.a(r5, "invalid relative parameter", r6, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x0186, code lost:
    
        r8 = r16;
        r16 = r16 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0133, code lost:
    
        if (r0 != '$') goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0137, code lost:
    
        if ((r21 - r12) == 0) goto L295;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x013d, code lost:
    
        if (r4.charAt(r12) == '0') goto L296;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x013f, code lost:
    
        r18 = r18 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0145, code lost:
    
        if (r6 == r4.length()) goto L297;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0147, code lost:
    
        r4.charAt(r6);
        r12 = r6;
        r6 = r21 + 2;
        r8 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x018d, code lost:
    
        r6 = r6 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0192, code lost:
    
        if (r6 >= r4.length()) goto L304;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x019f, code lost:
    
        if (((char) ((r4.charAt(r6) & 65503) - 65)) >= 26) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0383, code lost:
    
        r6 = r6 + 1;
        r15 = r15;
        r17 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01a1, code lost:
    
        r0 = r4.charAt(r6);
        r3 = r0 & ' ';
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void k(com.google.android.gms.internal.measurement.d9 r31, java.lang.String r32, java.util.logging.Level r33, java.util.Set r34, com.google.android.gms.internal.measurement.i9 r35) {
        /*
            Method dump skipped, instructions count: 1165
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C2274q.k(com.google.android.gms.internal.measurement.d9, java.lang.String, java.util.logging.Level, java.util.Set, com.google.android.gms.internal.measurement.i9):void");
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2146d1
    public final boolean c(Level level) {
        int d7 = A8.d(level);
        return Log.isLoggable(this.f30370b, d7) || Log.isLoggable("all", d7);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2146d1
    public final void d(d9 d9Var) {
        k(d9Var, this.f30370b, this.f30371c, this.f30372d, this.f30373e);
    }
}
