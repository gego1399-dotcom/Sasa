package io.sentry;

import io.sentry.protocol.SentryException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class X0 {

    /* renamed from: a, reason: collision with root package name */
    public final Zg.a f48061a;

    public /* synthetic */ X0(Zg.a aVar) {
        this.f48061a = aVar;
    }

    public static SentryException c(Throwable th2, io.sentry.protocol.k kVar, Long l10, List list, boolean z5) {
        Package r02 = th2.getClass().getPackage();
        String name = th2.getClass().getName();
        SentryException sentryException = new SentryException();
        String message = th2.getMessage();
        if (r02 != null) {
            name = name.replace(r02.getName() + ".", "");
        }
        String name2 = r02 != null ? r02.getName() : null;
        if (list != null && !list.isEmpty()) {
            io.sentry.protocol.t tVar = new io.sentry.protocol.t(list);
            if (z5) {
                tVar.f49439c = Boolean.TRUE;
            }
            sentryException.f49275e = tVar;
        }
        sentryException.f49274d = l10;
        sentryException.f49271a = name;
        sentryException.f49276f = kVar;
        sentryException.f49273c = name2;
        sentryException.f49272b = message;
        return sentryException;
    }

    public void a(Throwable th2, AtomicInteger atomicInteger, HashSet hashSet, ArrayDeque arrayDeque, String str) {
        Thread currentThread;
        io.sentry.protocol.k kVar;
        boolean z5;
        int i10 = atomicInteger.get();
        String str2 = str;
        while (th2 != null && hashSet.add(th2)) {
            if (str2 == null) {
                str2 = "chained";
            }
            if (th2 instanceof io.sentry.exception.a) {
                io.sentry.exception.a aVar = (io.sentry.exception.a) th2;
                io.sentry.protocol.k a2 = aVar.a();
                Throwable c2 = aVar.c();
                currentThread = aVar.b();
                z5 = aVar.d();
                th2 = c2;
                kVar = a2;
            } else {
                io.sentry.protocol.k kVar2 = new io.sentry.protocol.k();
                currentThread = Thread.currentThread();
                kVar = kVar2;
                z5 = false;
            }
            SentryException c4 = c(th2, kVar, currentThread != null ? Long.valueOf(currentThread.getId()) : null, this.f48061a.p(th2.getStackTrace(), Boolean.FALSE.equals(kVar.f49364d)), z5);
            ArrayDeque arrayDeque2 = arrayDeque;
            arrayDeque2.addFirst(c4);
            if (kVar.f49361a == null) {
                kVar.f49361a = str2;
            }
            if (atomicInteger.get() >= 0) {
                kVar.f49369i = Integer.valueOf(i10);
            }
            i10 = atomicInteger.incrementAndGet();
            kVar.f49368h = Integer.valueOf(i10);
            Throwable[] suppressed = th2.getSuppressed();
            if (suppressed != null && suppressed.length > 0) {
                int length = suppressed.length;
                int i11 = 0;
                while (i11 < length) {
                    a(suppressed[i11], atomicInteger, hashSet, arrayDeque2, "suppressed");
                    i11++;
                    arrayDeque2 = arrayDeque;
                }
            }
            th2 = th2.getCause();
            str2 = null;
        }
    }

    public ArrayList b(Map map, ArrayList arrayList, boolean z5, boolean z6) {
        ArrayList p10;
        Thread currentThread = Thread.currentThread();
        if (map.isEmpty()) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        if (!map.containsKey(currentThread)) {
            map.put(currentThread, currentThread.getStackTrace());
        }
        for (Map.Entry entry : map.entrySet()) {
            Thread thread = (Thread) entry.getKey();
            boolean z10 = (thread == currentThread && !z5) || !(arrayList == null || !arrayList.contains(Long.valueOf(thread.getId())) || z5);
            StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) entry.getValue();
            Thread thread2 = (Thread) entry.getKey();
            io.sentry.protocol.u uVar = new io.sentry.protocol.u();
            uVar.f49444c = thread2.getName();
            uVar.f49443b = Integer.valueOf(thread2.getPriority());
            uVar.f49442a = Long.valueOf(thread2.getId());
            uVar.f49448g = Boolean.valueOf(thread2.isDaemon());
            uVar.f49445d = thread2.getState().name();
            uVar.f49446e = Boolean.valueOf(z10);
            if (z6 && (p10 = this.f48061a.p(stackTraceElementArr, false)) != null && !p10.isEmpty()) {
                io.sentry.protocol.t tVar = new io.sentry.protocol.t(p10);
                tVar.f49439c = Boolean.TRUE;
                uVar.f49450i = tVar;
            }
            arrayList2.add(uVar);
        }
        return arrayList2;
    }
}
