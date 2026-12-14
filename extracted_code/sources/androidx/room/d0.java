package androidx.room;

import dl.C3029F;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import xj.C5226j;

/* loaded from: classes.dex */
public final class d0 {

    /* renamed from: l, reason: collision with root package name */
    public static final String[] f22453l = {"INSERT", "UPDATE", "DELETE"};

    /* renamed from: a, reason: collision with root package name */
    public final H f22454a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f22455b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f22456c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f22457d;

    /* renamed from: e, reason: collision with root package name */
    public final C1405j f22458e;

    /* renamed from: g, reason: collision with root package name */
    public final String[] f22460g;

    /* renamed from: h, reason: collision with root package name */
    public final C1413s f22461h;

    /* renamed from: i, reason: collision with root package name */
    public final C1415u f22462i;

    /* renamed from: j, reason: collision with root package name */
    public final AtomicBoolean f22463j = new AtomicBoolean(false);

    /* renamed from: k, reason: collision with root package name */
    public Function0 f22464k = new defpackage.c(18);

    /* renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f22459f = new LinkedHashMap();

    public d0(H h6, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, String[] strArr, boolean z5, C1405j c1405j) {
        String str;
        this.f22454a = h6;
        this.f22455b = linkedHashMap;
        this.f22456c = linkedHashMap2;
        this.f22457d = z5;
        this.f22458e = c1405j;
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i10 = 0; i10 < length; i10++) {
            String str2 = strArr[i10];
            Locale locale = Locale.ROOT;
            String lowerCase = str2.toLowerCase(locale);
            Intrinsics.c(lowerCase, "toLowerCase(...)");
            this.f22459f.put(lowerCase, Integer.valueOf(i10));
            String str3 = (String) this.f22455b.get(strArr[i10]);
            if (str3 != null) {
                str = str3.toLowerCase(locale);
                Intrinsics.c(str, "toLowerCase(...)");
            } else {
                str = null;
            }
            if (str != null) {
                lowerCase = str;
            }
            strArr2[i10] = lowerCase;
        }
        this.f22460g = strArr2;
        for (Map.Entry entry : this.f22455b.entrySet()) {
            String str4 = (String) entry.getValue();
            Locale locale2 = Locale.ROOT;
            String lowerCase2 = str4.toLowerCase(locale2);
            Intrinsics.c(lowerCase2, "toLowerCase(...)");
            if (this.f22459f.containsKey(lowerCase2)) {
                String lowerCase3 = ((String) entry.getKey()).toLowerCase(locale2);
                Intrinsics.c(lowerCase3, "toLowerCase(...)");
                LinkedHashMap linkedHashMap3 = this.f22459f;
                linkedHashMap3.put(lowerCase3, kotlin.collections.y.o(lowerCase2, linkedHashMap3));
            }
        }
        this.f22461h = new C1413s(this.f22460g.length);
        this.f22462i = new C1415u(this.f22460g.length);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0054, code lost:
    
        if (r4 == r6) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(androidx.room.d0 r4, androidx.room.InterfaceC1417w r5, Cj.c r6) {
        /*
            boolean r0 = r6 instanceof androidx.room.T
            if (r0 == 0) goto L13
            r0 = r6
            androidx.room.T r0 = (androidx.room.T) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            androidx.room.T r0 = new androidx.room.T
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r4 = r0.f22392k
            java.lang.Object r6 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r0.m
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L40
            if (r1 == r3) goto L38
            if (r1 != r2) goto L30
            java.lang.Object r5 = r0.f22391j
            java.util.Set r5 = (java.util.Set) r5
            kotlin.ResultKt.a(r4)
            return r5
        L30:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L38:
            java.lang.Object r5 = r0.f22391j
            androidx.room.w r5 = (androidx.room.InterfaceC1417w) r5
            kotlin.ResultKt.a(r4)
            goto L57
        L40:
            kotlin.ResultKt.a(r4)
            He.q r4 = new He.q
            r1 = 10
            r4.<init>(r1)
            r0.f22391j = r5
            r0.m = r3
            java.lang.String r1 = "SELECT * FROM room_table_modification_log WHERE invalidated = 1"
            java.lang.Object r4 = r5.b(r1, r4, r0)
            if (r4 != r6) goto L57
            goto L6e
        L57:
            java.util.Set r4 = (java.util.Set) r4
            r1 = r4
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L6f
            r0.f22391j = r4
            r0.m = r2
            java.lang.String r1 = "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1"
            java.lang.Object r5 = androidx.room.I.W0(r5, r1, r0)
            if (r5 != r6) goto L6f
        L6e:
            return r6
        L6f:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.d0.a(androidx.room.d0, androidx.room.w, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0085 A[Catch: all -> 0x002d, TRY_LEAVE, TryCatch #1 {all -> 0x002d, blocks: (B:11:0x0029, B:12:0x007a, B:14:0x0085), top: B:10:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(androidx.room.d0 r9, Cj.c r10) {
        /*
            androidx.room.H r0 = r9.f22454a
            boolean r1 = r10 instanceof androidx.room.X
            if (r1 == 0) goto L15
            r1 = r10
            androidx.room.X r1 = (androidx.room.X) r1
            int r2 = r1.m
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.m = r2
            goto L1a
        L15:
            androidx.room.X r1 = new androidx.room.X
            r1.<init>(r9, r10)
        L1a:
            java.lang.Object r10 = r1.f22405k
            java.lang.Object r2 = Bj.h.getCOROUTINE_SUSPENDED()
            int r3 = r1.m
            r4 = 1
            if (r3 == 0) goto L37
            if (r3 != r4) goto L2f
            h4.a r0 = r1.f22404j
            kotlin.ResultKt.a(r10)     // Catch: java.lang.Throwable -> L2d
            goto L7a
        L2d:
            r9 = move-exception
            goto L95
        L2f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L37:
            kotlin.ResultKt.a(r10)
            h4.a r10 = r0.getCloseBarrier$room_runtime()
            boolean r3 = r10.a()
            kotlin.collections.u r5 = kotlin.collections.u.f50854a
            if (r3 == 0) goto L99
            java.util.concurrent.atomic.AtomicBoolean r3 = r9.f22463j     // Catch: java.lang.Throwable -> L93
            r6 = 0
            boolean r3 = r3.compareAndSet(r4, r6)     // Catch: java.lang.Throwable -> L93
            if (r3 != 0) goto L53
            r10.b()
            return r5
        L53:
            kotlin.jvm.functions.Function0 r3 = r9.f22464k     // Catch: java.lang.Throwable -> L93
            java.lang.Object r3 = r3.invoke()     // Catch: java.lang.Throwable -> L93
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch: java.lang.Throwable -> L93
            boolean r3 = r3.booleanValue()     // Catch: java.lang.Throwable -> L93
            if (r3 != 0) goto L65
            r10.b()
            return r5
        L65:
            androidx.room.Y r3 = new androidx.room.Y     // Catch: java.lang.Throwable -> L93
            r5 = 0
            r7 = 1
            r3.<init>(r9, r5, r7)     // Catch: java.lang.Throwable -> L93
            r1.f22404j = r10     // Catch: java.lang.Throwable -> L93
            r1.m = r4     // Catch: java.lang.Throwable -> L93
            java.lang.Object r0 = r0.useConnection(r6, r3, r1)     // Catch: java.lang.Throwable -> L93
            if (r0 != r2) goto L77
            return r2
        L77:
            r8 = r0
            r0 = r10
            r10 = r8
        L7a:
            java.util.Set r10 = (java.util.Set) r10     // Catch: java.lang.Throwable -> L2d
            r1 = r10
            java.util.Collection r1 = (java.util.Collection) r1     // Catch: java.lang.Throwable -> L2d
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L2d
            if (r1 != 0) goto L8f
            androidx.room.u r1 = r9.f22462i     // Catch: java.lang.Throwable -> L2d
            r1.c(r10)     // Catch: java.lang.Throwable -> L2d
            androidx.room.j r9 = r9.f22458e     // Catch: java.lang.Throwable -> L2d
            r9.invoke(r10)     // Catch: java.lang.Throwable -> L2d
        L8f:
            r0.b()
            return r10
        L93:
            r9 = move-exception
            r0 = r10
        L95:
            r0.b()
            throw r9
        L99:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.d0.b(androidx.room.d0, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x00db, code lost:
    
        if (androidx.room.I.W0(r11, r3, r4) == r5) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00dd, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007b, code lost:
    
        if (androidx.room.I.W0(r1, r3, r4) == r5) goto L27;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    /* JADX WARN: Type inference failed for: r2v6, types: [androidx.room.w] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x00db -> B:11:0x00de). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(androidx.room.d0 r17, androidx.room.S r18, int r19, Cj.c r20) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.d0.c(androidx.room.d0, androidx.room.S, int, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* JADX WARN: Type inference failed for: r4v4, types: [androidx.room.w] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0084 -> B:10:0x0087). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object d(androidx.room.d0 r8, androidx.room.S r9, int r10, Cj.c r11) {
        /*
            r8.getClass()
            boolean r0 = r11 instanceof androidx.room.a0
            if (r0 == 0) goto L16
            r0 = r11
            androidx.room.a0 r0 = (androidx.room.a0) r0
            int r1 = r0.f22441q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f22441q = r1
            goto L1b
        L16:
            androidx.room.a0 r0 = new androidx.room.a0
            r0.<init>(r8, r11)
        L1b:
            java.lang.Object r11 = r0.f22439o
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f22441q
            r3 = 1
            if (r2 == 0) goto L40
            if (r2 != r3) goto L38
            int r8 = r0.n
            int r9 = r0.m
            java.lang.String[] r10 = r0.f22438l
            java.lang.String r2 = r0.f22437k
            androidx.room.w r4 = r0.f22436j
            kotlin.ResultKt.a(r11)
            r11 = r10
            r10 = r4
            goto L87
        L38:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L40:
            kotlin.ResultKt.a(r11)
            java.lang.String[] r8 = r8.f22460g
            r8 = r8[r10]
            java.lang.String[] r10 = androidx.room.d0.f22453l
            r11 = 0
            r2 = 3
            r7 = r2
            r2 = r8
            r8 = r7
            r7 = r10
            r10 = r9
            r9 = r11
            r11 = r7
        L52:
            if (r9 >= r8) goto L89
            r4 = r11[r9]
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "room_table_modification_trigger_"
            r5.<init>(r6)
            r5.append(r2)
            r6 = 95
            r5.append(r6)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            java.lang.String r5 = "DROP TRIGGER IF EXISTS `"
            r6 = 96
            java.lang.String r4 = Rh.C.i(r6, r5, r4)
            r0.f22436j = r10
            r0.f22437k = r2
            r0.f22438l = r11
            r0.m = r9
            r0.n = r8
            r0.f22441q = r3
            java.lang.Object r4 = androidx.room.I.W0(r10, r4, r0)
            if (r4 != r1) goto L87
            return r1
        L87:
            int r9 = r9 + r3
            goto L52
        L89:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.d0.d(androidx.room.d0, androidx.room.S, int, Cj.c):java.lang.Object");
    }

    public final void e(Function0 onRefreshScheduled, Function0 onRefreshCompleted) {
        Intrinsics.d(onRefreshScheduled, "onRefreshScheduled");
        Intrinsics.d(onRefreshCompleted, "onRefreshCompleted");
        if (this.f22463j.compareAndSet(false, true)) {
            onRefreshScheduled.invoke();
            dl.J.x(this.f22454a.getCoroutineScope(), new C3029F("Room Invalidation Tracker Refresh"), null, new G4.b(this, onRefreshCompleted, null, 5), 2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(Cj.c r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof androidx.room.b0
            if (r0 == 0) goto L13
            r0 = r8
            androidx.room.b0 r0 = (androidx.room.b0) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            androidx.room.b0 r0 = new androidx.room.b0
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f22443k
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            h4.a r0 = r0.f22442j
            kotlin.ResultKt.a(r8)     // Catch: java.lang.Throwable -> L2b
            goto L58
        L2b:
            r8 = move-exception
            goto L5e
        L2d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L35:
            kotlin.ResultKt.a(r8)
            androidx.room.H r8 = r7.f22454a
            h4.a r2 = r8.getCloseBarrier$room_runtime()
            boolean r4 = r2.a()
            if (r4 == 0) goto L62
            I4.j r4 = new I4.j     // Catch: java.lang.Throwable -> L5c
            r5 = 0
            r6 = 5
            r4.<init>(r7, r5, r6)     // Catch: java.lang.Throwable -> L5c
            r0.f22442j = r2     // Catch: java.lang.Throwable -> L5c
            r0.m = r3     // Catch: java.lang.Throwable -> L5c
            r3 = 0
            java.lang.Object r8 = r8.useConnection(r3, r4, r0)     // Catch: java.lang.Throwable -> L5c
            if (r8 != r1) goto L57
            return r1
        L57:
            r0 = r2
        L58:
            r0.b()
            goto L62
        L5c:
            r8 = move-exception
            r0 = r2
        L5e:
            r0.b()
            throw r8
        L62:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.d0.f(Cj.c):java.lang.Object");
    }

    public final Pair g(String[] names) {
        Intrinsics.d(names, "names");
        C5226j c5226j = new C5226j();
        for (String str : names) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.c(lowerCase, "toLowerCase(...)");
            Set set = (Set) this.f22456c.get(lowerCase);
            if (set != null) {
                c5226j.addAll(set);
            } else {
                c5226j.add(str);
            }
        }
        String[] strArr = (String[]) kotlin.collections.o.b(c5226j).toArray(new String[0]);
        int length = strArr.length;
        int[] iArr = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            String str2 = strArr[i10];
            String lowerCase2 = str2.toLowerCase(Locale.ROOT);
            Intrinsics.c(lowerCase2, "toLowerCase(...)");
            Integer num = (Integer) this.f22459f.get(lowerCase2);
            if (num == null) {
                throw new IllegalArgumentException("There is no table with name ".concat(str2));
            }
            iArr[i10] = num.intValue();
        }
        return new Pair(strArr, iArr);
    }
}
