package com.braze.requests.framework;

import A.B;
import B5.C0192s;
import P.C0655c;
import Rh.C;
import com.braze.requests.m;
import com.braze.requests.n;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.l;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: j, reason: collision with root package name */
    public static final String f25013j = BrazeLogger.getBrazeLogTag((Class<?>) b.class);

    /* renamed from: a, reason: collision with root package name */
    public final m f25014a;

    /* renamed from: b, reason: collision with root package name */
    public final com.braze.dispatch.h f25015b;

    /* renamed from: c, reason: collision with root package name */
    public long f25016c;

    /* renamed from: d, reason: collision with root package name */
    public long f25017d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f25018e;

    /* renamed from: f, reason: collision with root package name */
    public long f25019f;

    /* renamed from: g, reason: collision with root package name */
    public final long f25020g;

    /* renamed from: h, reason: collision with root package name */
    public final com.braze.requests.util.b f25021h;

    /* renamed from: i, reason: collision with root package name */
    public com.braze.requests.util.f f25022i;

    public b(m destination, com.braze.dispatch.h dispatchDataProvider) {
        Intrinsics.d(destination, "destination");
        Intrinsics.d(dispatchDataProvider, "dispatchDataProvider");
        this.f25014a = destination;
        this.f25015b = dispatchDataProvider;
        this.f25018e = new ArrayList();
        int ordinal = destination.ordinal();
        this.f25020g = ordinal != 0 ? ordinal != 2 ? 0L : 75L : 25L;
        this.f25021h = new com.braze.requests.util.b(dispatchDataProvider.f24408a.f24709o.j(), com.braze.requests.util.b.f25097g, dispatchDataProvider.f24408a.f24709o.k(), dispatchDataProvider.f24408a.f24709o.l());
    }

    public static final String d(b bVar, long j10) {
        return C.p("New state after request success\n", bVar.d(j10));
    }

    public abstract void a(long j10);

    public final void a(long j10, n request) {
        Intrinsics.d(request, "request");
        request.a(this.f25015b.f24408a.n);
        this.f25018e.add(new h(request, j10 + this.f25020g, j10));
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, c(), new Y5.a(this, j10, 1), 3, (Object) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.braze.requests.util.f b() {
        /*
            r6 = this;
            com.braze.dispatch.h r0 = r6.f25015b
            com.braze.managers.j1 r0 = r0.f24408a
            com.braze.storage.k2 r0 = r0.f24709o
            java.util.concurrent.locks.ReentrantLock r1 = r0.f25209c
            r1.lock()
            com.braze.models.response.m r2 = r0.f25211e     // Catch: java.lang.Throwable -> L14
            if (r2 == 0) goto L16
            java.util.Map r2 = r2.f24929E     // Catch: java.lang.Throwable -> L14
            if (r2 != 0) goto L1a
            goto L16
        L14:
            r0 = move-exception
            goto L53
        L16:
            java.util.LinkedHashMap r2 = r0.w()     // Catch: java.lang.Throwable -> L14
        L1a:
            r1.unlock()
            com.braze.requests.m r0 = r6.f25014a
            java.lang.Object r0 = r2.get(r0)
            com.braze.models.response.j r0 = (com.braze.models.response.j) r0
            if (r0 != 0) goto L2b
            r0 = 0
            r6.f25022i = r0
            return r0
        L2b:
            com.braze.requests.util.f r1 = r6.f25022i
            int r2 = r0.f24922b
            int r0 = r0.f24921a
            if (r1 != 0) goto L4d
            com.braze.requests.util.f r1 = new com.braze.requests.util.f
            com.braze.dispatch.h r3 = r6.f25015b
            com.braze.requests.m r4 = r6.f25014a
            java.lang.String r4 = r4.f25078a
            int r4 = r4.hashCode()
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.String r5 = "com.braze.endpointqueue.tokenbucket"
            android.content.SharedPreferences r3 = com.braze.requests.util.e.a(r3, r5, r4)
            r1.<init>(r0, r2, r3)
            goto L50
        L4d:
            r1.a(r0, r2)
        L50:
            r6.f25022i = r1
            return r1
        L53:
            r1.unlock()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.braze.requests.framework.b.b():com.braze.requests.util.f");
    }

    public boolean c() {
        return false;
    }

    public final void c(long j10) {
        ArrayList arrayList = this.f25018e;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((h) next).f25046d.a()) {
                arrayList2.add(next);
            }
        }
        List w02 = CollectionsKt.w0(arrayList2, new a());
        if (w02.size() >= 2) {
            int size = w02.size();
            for (int i10 = 1; i10 < size; i10++) {
                h hVar = (h) w02.get(i10);
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f25013j, (BrazeLogger.Priority) null, (Throwable) null, c(), (Function0) new U.m(17, hVar), 6, (Object) null);
                hVar.a(j10, i.f25054d);
            }
        }
    }

    public final String d(long j10) {
        String str;
        String T7 = CollectionsKt.T(this.f25018e, "\n\n", null, null, new C0655c(j10, 3), 30);
        m mVar = this.f25014a;
        long j11 = this.f25016c - j10;
        long j12 = this.f25017d - j10;
        long j13 = this.f25019f - j10;
        long j14 = this.f25020g;
        com.braze.requests.util.f fVar = this.f25022i;
        if (fVar == null || (str = fVar.toString()) == null) {
            str = "unset";
        }
        StringBuilder sb2 = new StringBuilder("\n            |EndpointQueue: ");
        sb2.append(mVar);
        sb2.append("\n            |   lastFailureAt = ");
        sb2.append(j11);
        B.y(sb2, "\n            |   lastSuccessAt = ", j12, "\n            |   failureBackoffUntil = ");
        sb2.append(j13);
        B.y(sb2, "\n            |   pendingWaitDuration = ", j14, "\n            |   endpointRateLimiter = ");
        sb2.append(str);
        sb2.append("\n            |   requestInfoQueue: \n            |");
        sb2.append(T7);
        sb2.append("\n        ");
        return l.Z0(sb2.toString());
    }

    public com.braze.requests.util.b a() {
        return this.f25021h;
    }

    public static final String a(b bVar, long j10) {
        return C.p("Added request now to queue ", bVar.d(j10));
    }

    public static final String c(b bVar, long j10) {
        return C.p("New state after request error ", bVar.d(j10));
    }

    public static final String a(h hVar, long j10, int i10) {
        return "Set retry count for " + hVar.a(j10) + " to " + i10;
    }

    public static final String a(h hVar, long j10) {
        return C.p("Marking request as framework complete \n", hVar.a(j10));
    }

    public final void a(long j10, h requestInfo) {
        Intrinsics.d(requestInfo, "requestInfo");
        com.braze.requests.util.f b7 = b();
        if (b7 == null) {
            return;
        }
        b7.a();
        com.braze.requests.util.f b8 = b();
        if (b8 != null && b8.a(j10) < 1.0d) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, c(), new Y5.d(requestInfo, j10, b7.b(), b7, 0), 3, (Object) null);
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new Y5.a(this, j10, 2), 7, (Object) null);
    }

    public final void b(final long j10) {
        a(j10);
        ArrayList arrayList = this.f25018e;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((h) next).f25046d == i.f25054d) {
                arrayList2.add(next);
            }
        }
        if (!arrayList2.isEmpty()) {
            Iterator it2 = arrayList2.iterator();
            if (it2.hasNext()) {
                final int i10 = ((h) it2.next()).f25050h;
                while (it2.hasNext()) {
                    int i11 = ((h) it2.next()).f25050h;
                    if (i10 < i11) {
                        i10 = i11;
                    }
                }
                ArrayList arrayList3 = this.f25018e;
                ArrayList arrayList4 = new ArrayList();
                Iterator it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    Object next2 = it3.next();
                    if (((h) next2).f25046d.a()) {
                        arrayList4.add(next2);
                    }
                }
                Iterator it4 = arrayList4.iterator();
                while (it4.hasNext()) {
                    final h hVar = (h) it4.next();
                    hVar.f25050h = i10;
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, c(), new Function0() { // from class: Y5.b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return com.braze.requests.framework.b.a(com.braze.requests.framework.h.this, j10, i10);
                        }
                    }, 3, (Object) null);
                }
            } else {
                throw new NoSuchElementException();
            }
        }
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = this.f25018e;
        ArrayList arrayList7 = new ArrayList();
        Iterator it5 = arrayList6.iterator();
        while (it5.hasNext()) {
            Object next3 = it5.next();
            i iVar = ((h) next3).f25046d;
            if (iVar == i.f25054d || iVar == i.f25055e) {
                arrayList7.add(next3);
            }
        }
        arrayList5.addAll(arrayList7);
        ArrayList arrayList8 = this.f25018e;
        ArrayList arrayList9 = new ArrayList();
        Iterator it6 = arrayList8.iterator();
        while (it6.hasNext()) {
            Object next4 = it6.next();
            h hVar2 = (h) next4;
            if (hVar2.f25050h >= 15 && hVar2.f25046d.a()) {
                arrayList9.add(next4);
            }
        }
        arrayList5.addAll(arrayList9);
        Iterator it7 = arrayList5.iterator();
        while (it7.hasNext()) {
            h hVar3 = (h) it7.next();
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f25013j, (BrazeLogger.Priority) null, (Throwable) null, c(), (Function0) new Y5.c(hVar3, j10, 0), 6, (Object) null);
            hVar3.f25043a.a((com.braze.events.e) this.f25015b.f24408a.n);
        }
        this.f25018e.removeAll(arrayList5);
    }

    public static final String a(h hVar, long j10, long j11, com.braze.requests.util.f fVar) {
        return "Delaying next request after '" + hVar.a(j10) + "' until next token is available in " + j11 + "ms - '" + DateTimeUtils.formatDateFromMillis$default(j10 + j11, null, null, 3, null) + "'\n" + fVar;
    }

    public static final String a(h hVar) {
        return "About to batch request " + hVar;
    }

    public void a(long j10, h requestInfo, com.braze.models.response.a apiResponse) {
        Intrinsics.d(requestInfo, "requestInfo");
        Intrinsics.d(apiResponse, "apiResponse");
        com.braze.models.response.g gVar = apiResponse instanceof com.braze.models.response.g ? (com.braze.models.response.g) apiResponse : null;
        com.braze.models.response.d dVar = gVar != null ? gVar.f24902d : null;
        Long l10 = apiResponse.f24890b;
        long longValue = l10 != null ? l10.longValue() : 0L;
        this.f25016c = j10;
        if (!(dVar instanceof com.braze.models.response.h)) {
            com.braze.requests.util.b a2 = a();
            this.f25019f = longValue + j10 + a2.a(a2.f25099b);
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f25013j, (BrazeLogger.Priority) null, (Throwable) null, c(), (Function0) new C0192s(this, j10, 3), 6, (Object) null);
    }

    public void a(long j10, h requestInfo, com.braze.models.response.g apiResponse) {
        Intrinsics.d(requestInfo, "requestInfo");
        Intrinsics.d(apiResponse, "apiResponse");
        a().f25103f = 0;
        this.f25017d = j10;
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f25013j, (BrazeLogger.Priority) null, (Throwable) null, c(), (Function0) new Y5.a(this, j10, 0), 6, (Object) null);
    }

    public static final String b(b bVar, long j10) {
        return bVar.d(j10);
    }

    public static final CharSequence b(long j10, h it) {
        Intrinsics.d(it, "it");
        return it.a(j10);
    }
}
