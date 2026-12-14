package C2;

import Gl.C0404a;
import I2.C0504w;
import android.content.SharedPreferences;
import android.os.Looper;
import android.preference.PreferenceManager;
import java.net.Proxy;
import java.net.URI;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.UUID;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: C2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0210c {

    /* renamed from: a, reason: collision with root package name */
    public int f2322a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f2323b;

    /* renamed from: c, reason: collision with root package name */
    public Object f2324c;

    /* renamed from: d, reason: collision with root package name */
    public Object f2325d;

    /* renamed from: e, reason: collision with root package name */
    public Object f2326e;

    /* renamed from: f, reason: collision with root package name */
    public Object f2327f;

    public C0210c(Long l10, Long l11) {
        UUID randomUUID = UUID.randomUUID();
        Intrinsics.c(randomUUID, "randomUUID()");
        this.f2323b = l10;
        this.f2324c = l11;
        this.f2325d = randomUUID;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002c, code lost:
    
        if (r9 < r2.f3231b) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(long r9, C2.y r11) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.f2325d
            java.util.ArrayDeque r0 = (java.util.ArrayDeque) r0
            java.lang.Object r1 = r8.f2326e
            java.util.PriorityQueue r1 = (java.util.PriorityQueue) r1
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r2 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r2 == 0) goto L8e
            int r2 = r8.f2322a
            if (r2 == 0) goto L8e
            r3 = -1
            if (r2 == r3) goto L2f
            int r2 = r1.size()
            int r4 = r8.f2322a
            if (r2 < r4) goto L2f
            java.lang.Object r2 = r1.peek()
            D2.s r2 = (D2.s) r2
            java.lang.String r4 = C2.P.f2293a
            long r4 = r2.f3231b
            int r2 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r2 >= 0) goto L2f
            goto L8e
        L2f:
            java.lang.Object r2 = r8.f2324c
            java.util.ArrayDeque r2 = (java.util.ArrayDeque) r2
            boolean r4 = r2.isEmpty()
            if (r4 == 0) goto L3f
            C2.y r2 = new C2.y
            r2.<init>()
            goto L45
        L3f:
            java.lang.Object r2 = r2.pop()
            C2.y r2 = (C2.y) r2
        L45:
            int r4 = r11.a()
            r2.J(r4)
            byte[] r4 = r11.f2399a
            int r11 = r11.f2400b
            byte[] r5 = r2.f2399a
            r6 = 0
            int r7 = r2.a()
            java.lang.System.arraycopy(r4, r11, r5, r6, r7)
            java.lang.Object r11 = r8.f2327f
            D2.s r11 = (D2.s) r11
            if (r11 == 0) goto L6c
            long r4 = r11.f3231b
            int r4 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r4 != 0) goto L6c
            java.util.ArrayList r9 = r11.f3230a
            r9.add(r2)
            return
        L6c:
            boolean r11 = r0.isEmpty()
            if (r11 == 0) goto L78
            D2.s r11 = new D2.s
            r11.<init>()
            goto L7e
        L78:
            java.lang.Object r11 = r0.pop()
            D2.s r11 = (D2.s) r11
        L7e:
            r11.a(r9, r2)
            r1.add(r11)
            r8.f2327f = r11
            int r9 = r8.f2322a
            if (r9 == r3) goto L8d
            r8.b(r9)
        L8d:
            return
        L8e:
            java.lang.Object r0 = r8.f2323b
            D2.t r0 = (D2.t) r0
            r0.c(r9, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: C2.C0210c.a(long, C2.y):void");
    }

    public void b(int i10) {
        ArrayList arrayList;
        PriorityQueue priorityQueue = (PriorityQueue) this.f2326e;
        while (priorityQueue.size() > i10) {
            D2.s sVar = (D2.s) priorityQueue.poll();
            String str = P.f2293a;
            int i11 = 0;
            while (true) {
                arrayList = sVar.f3230a;
                if (i11 >= arrayList.size()) {
                    break;
                }
                ((D2.t) this.f2323b).c(sVar.f3231b, (y) arrayList.get(i11));
                ((ArrayDeque) this.f2324c).push((y) arrayList.get(i11));
                i11++;
            }
            arrayList.clear();
            D2.s sVar2 = (D2.s) this.f2327f;
            if (sVar2 != null && sVar2.f3231b == sVar.f3231b) {
                this.f2327f = null;
            }
            ((ArrayDeque) this.f2325d).push(sVar);
        }
    }

    public boolean c() {
        return this.f2322a < ((List) this.f2325d).size() || !((ArrayList) this.f2327f).isEmpty();
    }

    public void d(Runnable runnable) {
        K k10 = (K) this.f2323b;
        if (k10.f2281a.getLooper().getThread().isAlive()) {
            k10.c(runnable);
        }
    }

    public void e(int i10) {
        P4.y.x(i10 >= 0);
        this.f2322a = i10;
        b(i10);
    }

    public void f(Object obj) {
        Object obj2 = this.f2326e;
        this.f2326e = obj;
        if (obj2.equals(obj)) {
            return;
        }
        I2.I i10 = ((C0504w) this.f2325d).f7371a;
        ((Integer) obj2).getClass();
        Integer num = (Integer) obj;
        final int intValue = num.intValue();
        i10.m0();
        i10.W(1, 10, num);
        i10.W(2, 10, num);
        i10.n.e(21, new InterfaceC0220m() { // from class: I2.x
            @Override // C2.InterfaceC0220m
            public final void invoke(Object obj3) {
                ((z2.K) obj3).onAudioSessionIdChanged(intValue);
            }
        });
    }

    public void g() {
        SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(ya.o.a()).edit();
        Long l10 = (Long) this.f2323b;
        edit.putLong("com.facebook.appevents.SessionInfo.sessionStartTime", l10 == null ? 0L : l10.longValue());
        Long l11 = (Long) this.f2324c;
        edit.putLong("com.facebook.appevents.SessionInfo.sessionEndTime", l11 != null ? l11.longValue() : 0L);
        edit.putInt("com.facebook.appevents.SessionInfo.interruptionCount", this.f2322a);
        edit.putString("com.facebook.appevents.SessionInfo.sessionId", ((UUID) this.f2325d).toString());
        edit.apply();
        Ha.l lVar = (Ha.l) this.f2327f;
        if (lVar == null || lVar == null) {
            return;
        }
        SharedPreferences.Editor edit2 = PreferenceManager.getDefaultSharedPreferences(ya.o.a()).edit();
        edit2.putString("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage", lVar.f6318c);
        edit2.putBoolean("com.facebook.appevents.SourceApplicationInfo.openedByApplink", lVar.f6317b);
        edit2.apply();
    }

    public C0210c(C0404a c0404a, C3.c routeDatabase, Kl.j jVar) {
        List l10;
        Intrinsics.d(routeDatabase, "routeDatabase");
        this.f2323b = c0404a;
        this.f2324c = routeDatabase;
        this.f2325d = CollectionsKt.emptyList();
        this.f2326e = CollectionsKt.emptyList();
        this.f2327f = new ArrayList();
        Gl.t url = c0404a.f5890h;
        Intrinsics.d(url, "url");
        URI i10 = url.i();
        if (i10.getHost() == null) {
            l10 = Hl.b.l(Proxy.NO_PROXY);
        } else {
            List<Proxy> proxiesOrNull = c0404a.f5889g.select(i10);
            List<Proxy> list = proxiesOrNull;
            if (list != null && !list.isEmpty()) {
                Intrinsics.c(proxiesOrNull, "proxiesOrNull");
                l10 = Hl.b.x(proxiesOrNull);
            } else {
                l10 = Hl.b.l(Proxy.NO_PROXY);
            }
        }
        this.f2325d = l10;
        this.f2322a = 0;
    }

    public C0210c(D2.t tVar) {
        this.f2323b = tVar;
        this.f2324c = new ArrayDeque();
        this.f2325d = new ArrayDeque();
        this.f2326e = new PriorityQueue();
        this.f2322a = -1;
    }

    public C0210c(Object obj, Looper looper, Looper looper2, I i10, C0504w c0504w) {
        this.f2323b = i10.a(looper, null);
        this.f2324c = i10.a(looper2, null);
        this.f2326e = obj;
        this.f2327f = obj;
        this.f2325d = c0504w;
    }
}
