package com.incognia.internal;

import android.content.Context;
import dg.C2973d;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* loaded from: classes.dex */
public abstract class EDm {

    /* renamed from: b, reason: collision with root package name */
    public static final String f35381b = (String) wGk.zT.getValue();

    /* renamed from: W, reason: collision with root package name */
    public static final List f35380W = CollectionsKt.listOf(new Cj(), new AL(), new CmI(), new dtP(), new wib(), new H9w(), new qSV(), new sH8(), new VVw(), new Zy(), new iS());

    public static final void W(Context context) {
        List list = f35380W;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!((M1) obj).W()) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            M1 m12 = (M1) obj2;
            if (m12.b() > b()) {
                try {
                    m12.b(context);
                } catch (Throwable unused) {
                }
            }
        }
        QHn.sVU.b(f35381b, 8);
    }

    public static void b(Context context) {
        if (8 > b()) {
            List list = f35380W;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((M1) obj).W()) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj2 = arrayList.get(i10);
                i10++;
                M1 m12 = (M1) obj2;
                if (m12.b() > b()) {
                    try {
                        m12.b(context);
                    } catch (Throwable unused) {
                    }
                }
            }
            new pl2(G6.f35550b, true).b(new C2973d(context, 0));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004e A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int b() {
        /*
            com.incognia.internal.Nk6 r0 = com.incognia.internal.QHn.sVU
            java.lang.String r1 = com.incognia.internal.EDm.f35381b
            r0.getClass()
            r2 = 0
            kotlin.Result$Companion r3 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L29
            java.lang.String r3 = r0.f9(r1)     // Catch: java.lang.Throwable -> L29
            android.content.SharedPreferences r4 = r0.f36035b     // Catch: java.lang.Throwable -> L29
            java.lang.String r3 = r4.getString(r3, r2)     // Catch: java.lang.Throwable -> L29
            if (r3 != 0) goto L17
            goto L45
        L17:
            java.lang.String r4 = com.incognia.internal.ICR.b(r3)     // Catch: java.lang.Throwable -> L29
            if (r4 != 0) goto L1e
            goto L1f
        L1e:
            r3 = r4
        L1f:
            java.lang.Integer r3 = kotlin.text.p.o1(r3)     // Catch: java.lang.Throwable -> L29
            if (r3 != 0) goto L2b
            r0.b(r1)     // Catch: java.lang.Throwable -> L29
            goto L2b
        L29:
            r3 = move-exception
            goto L30
        L2b:
            java.lang.Object r3 = kotlin.Result.m66constructorimpl(r3)     // Catch: java.lang.Throwable -> L29
            goto L3a
        L30:
            kotlin.Result$Companion r4 = kotlin.Result.INSTANCE
            java.lang.Object r3 = kotlin.ResultKt.createFailure(r3)
            java.lang.Object r3 = kotlin.Result.m66constructorimpl(r3)
        L3a:
            java.lang.Throwable r4 = kotlin.Result.m69exceptionOrNullimpl(r3)
            if (r4 != 0) goto L42
            r2 = r3
            goto L45
        L42:
            r0.b(r1)
        L45:
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 == 0) goto L4e
            int r0 = r2.intValue()
            goto L4f
        L4e:
            r0 = 0
        L4f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.incognia.internal.EDm.b():int");
    }
}
