package d2;

import I4.i;
import Kj.n;
import android.content.Context;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: d2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2847c {

    /* renamed from: a, reason: collision with root package name */
    public final Function2 f41731a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f41732b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f41733c;

    /* renamed from: d, reason: collision with root package name */
    public final String f41734d;

    /* renamed from: e, reason: collision with root package name */
    public final Lazy f41735e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedHashSet f41736f;

    public C2847c(Context context, String sharedPreferencesName, Set keysToMigrate, Function2 shouldRunMigration, n nVar) {
        Intrinsics.d(context, "context");
        Intrinsics.d(sharedPreferencesName, "sharedPreferencesName");
        Intrinsics.d(keysToMigrate, "keysToMigrate");
        Intrinsics.d(shouldRunMigration, "shouldRunMigration");
        i iVar = new i(1, context, sharedPreferencesName);
        this.f41731a = shouldRunMigration;
        this.f41732b = nVar;
        this.f41733c = context;
        this.f41734d = sharedPreferencesName;
        this.f41735e = LazyKt.lazy(iVar);
        this.f41736f = keysToMigrate == AbstractC2848d.f41737a ? null : CollectionsKt.J0(keysToMigrate);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0069, code lost:
    
        if (r5.isEmpty() == false) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.Object r5, Cj.c r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof d2.C2846b
            if (r0 == 0) goto L13
            r0 = r6
            d2.b r0 = (d2.C2846b) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            d2.b r0 = new d2.b
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f41729k
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            d2.c r5 = r0.f41728j
            kotlin.ResultKt.a(r6)
            goto L44
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            kotlin.ResultKt.a(r6)
            r0.f41728j = r4
            r0.m = r3
            kotlin.jvm.functions.Function2 r6 = r4.f41731a
            java.lang.Object r6 = r6.invoke(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            r5 = r4
        L44:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 != 0) goto L4f
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            return r5
        L4f:
            java.util.LinkedHashSet r6 = r5.f41736f
            kotlin.Lazy r5 = r5.f41735e
            r0 = 0
            if (r6 != 0) goto L6e
            java.lang.Object r5 = r5.getValue()
            android.content.SharedPreferences r5 = (android.content.SharedPreferences) r5
            java.util.Map r5 = r5.getAll()
            java.lang.String r6 = "sharedPrefs.all"
            kotlin.jvm.internal.Intrinsics.c(r5, r6)
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto L6c
            goto L91
        L6c:
            r3 = r0
            goto L91
        L6e:
            java.lang.Object r5 = r5.getValue()
            android.content.SharedPreferences r5 = (android.content.SharedPreferences) r5
            boolean r1 = r6.isEmpty()
            if (r1 == 0) goto L7b
            goto L6c
        L7b:
            java.util.Iterator r6 = r6.iterator()
        L7f:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L6c
            java.lang.Object r1 = r6.next()
            java.lang.String r1 = (java.lang.String) r1
            boolean r1 = r5.contains(r1)
            if (r1 == 0) goto L7f
        L91:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: d2.C2847c.a(java.lang.Object, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C2847c(android.content.Context r7, java.lang.String r8, Mg.r r9, Kj.n r10, int r11) {
        /*
            r6 = this;
            java.util.LinkedHashSet r3 = d2.AbstractC2848d.f41737a
            r11 = r11 & 8
            if (r11 == 0) goto Le
            b2.i0 r9 = new b2.i0
            r11 = 2
            r0 = 1
            r1 = 0
            r9.<init>(r11, r1, r0)
        Le:
            r0 = r6
            r1 = r7
            r2 = r8
            r4 = r9
            r5 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: d2.C2847c.<init>(android.content.Context, java.lang.String, Mg.r, Kj.n, int):void");
    }
}
