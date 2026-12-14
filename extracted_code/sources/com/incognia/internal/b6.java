package com.incognia.internal;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class b6 implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final Vl f36936W;

    /* renamed from: b, reason: collision with root package name */
    public final EGE f36937b;

    /* renamed from: f9, reason: collision with root package name */
    public final Lazy f36938f9 = LazyKt.lazy(oE.f37792b);
    public Set sVU;
    public static final String gmP = (String) wGk.Vg.getValue();

    /* renamed from: J, reason: collision with root package name */
    public static final String f36935J = (String) wGk.Fr.getValue();

    public b6(EGE ege, Vl vl2) {
        this.f36937b = ege;
        this.f36936W = vl2;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f36938f9.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0056 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0022 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.ArrayList f9() {
        /*
            r14 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.incognia.internal.Vl r1 = r14.f36936W
            java.lang.String r2 = com.incognia.internal.b6.gmP
            r3 = 0
            java.lang.Runtime r1 = r1.b()     // Catch: java.lang.Throwable -> L1b
            if (r1 == 0) goto L1b
            java.lang.Process r1 = r1.exec(r2)     // Catch: java.lang.Throwable -> L1b
            if (r1 == 0) goto L1b
            java.io.InputStream r1 = r1.getInputStream()     // Catch: java.lang.Throwable -> L1b
            goto L1c
        L1b:
            r1 = r3
        L1c:
            r2 = 6
            r4 = 0
            if (r1 != 0) goto L22
        L20:
            r6 = r3
            goto L54
        L22:
            java.util.Scanner r5 = new java.util.Scanner     // Catch: java.lang.Throwable -> L4a
            r5.<init>(r1)     // Catch: java.lang.Throwable -> L4a
            java.lang.String r6 = "\\A"
            java.util.Scanner r6 = r5.useDelimiter(r6)     // Catch: java.lang.Throwable -> L4b
            java.lang.String r6 = r6.next()     // Catch: java.lang.Throwable -> L4b
            java.lang.String r7 = "\n"
            java.lang.String[] r7 = new java.lang.String[]{r7}     // Catch: java.lang.Throwable -> L4b
            java.util.List r6 = kotlin.text.StringsKt.Q1(r6, r7, r4, r2)     // Catch: java.lang.Throwable -> L4b
            java.lang.String[] r7 = new java.lang.String[r4]     // Catch: java.lang.Throwable -> L4b
            java.lang.Object[] r6 = r6.toArray(r7)     // Catch: java.lang.Throwable -> L4b
            java.lang.String[] r6 = (java.lang.String[]) r6     // Catch: java.lang.Throwable -> L4b
            r5.close()
            r1.close()
            goto L54
        L4a:
            r5 = r3
        L4b:
            if (r5 == 0) goto L50
            r5.close()
        L50:
            r1.close()
            goto L20
        L54:
            if (r6 != 0) goto L57
            return r3
        L57:
            int r1 = r6.length
            r5 = r4
        L59:
            if (r5 >= r1) goto Lbb
            r7 = r6[r5]
            java.lang.String r8 = " "
            java.lang.String[] r8 = new java.lang.String[]{r8}
            java.util.List r7 = kotlin.text.StringsKt.Q1(r7, r8, r4, r2)
            java.lang.String[] r8 = new java.lang.String[r4]
            java.lang.Object[] r7 = r7.toArray(r8)
            java.lang.String[] r7 = (java.lang.String[]) r7
            int r8 = r7.length
            r9 = 4
            if (r8 >= r9) goto L74
            goto Lb8
        L74:
            r8 = 1
            r9 = r7[r8]
            r10 = 3
            r7 = r7[r10]
            java.lang.String r10 = ","
            java.lang.String[] r10 = new java.lang.String[]{r10}
            java.util.List r7 = kotlin.text.StringsKt.Q1(r7, r10, r4, r2)
            java.util.ArrayList r7 = kotlin.collections.CollectionsKt.I0(r7)
            java.util.Set r10 = r14.sVU
            if (r10 != 0) goto L8d
            r10 = r3
        L8d:
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.util.Iterator r10 = r10.iterator()
        L96:
            boolean r12 = r10.hasNext()
            if (r12 == 0) goto Lb5
            java.lang.Object r12 = r10.next()
            r13 = r12
            java.lang.String r13 = (java.lang.String) r13
            boolean r13 = kotlin.text.p.e1(r9, r13, r8)
            if (r13 == 0) goto L96
            java.lang.String r13 = com.incognia.internal.b6.f36935J
            boolean r13 = r7.contains(r13)
            if (r13 == 0) goto L96
            r11.add(r12)
            goto L96
        Lb5:
            r0.addAll(r11)
        Lb8:
            int r5 = r5 + 1
            goto L59
        Lbb:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.incognia.internal.b6.f9():java.util.ArrayList");
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        Object m66constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            EGE ege = this.f36937b;
            S0A s0a = ege.f35396b;
            String str = EGE.PqK;
            ArrayList arrayList = EGE.FL;
            LinkedHashSet J02 = CollectionsKt.J0(s0a.b(str, arrayList));
            S0A s0a2 = ege.f35396b;
            if (((JSONObject) s0a2.f36368b.get()).optBoolean(EGE.Qs, false)) {
                J02.addAll(arrayList);
            }
            this.sVU = J02;
            ArrayList f92 = f9();
            m66constructorimpl = Result.m66constructorimpl(new P7R((String) this.f36938f9.getValue(), f92, new QUz(new Kyl(f92))));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
