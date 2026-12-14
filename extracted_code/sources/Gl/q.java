package Gl;

import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Build;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f5970a;

    public q(U4.j trackers) {
        Intrinsics.d(trackers, "trackers");
        int i10 = S4.l.f15021a;
        U4.e eVar = trackers.f16098b;
        U4.h hVar = trackers.f16100d;
        ArrayList f02 = CollectionsKt.f0(new T4.c(eVar, 0), new T4.c(trackers.f16099c), new T4.c(trackers.f16101e, 2));
        if (Build.VERSION.SDK_INT >= 28) {
            Context context = trackers.f16097a;
            Intrinsics.d(context, "context");
            Object systemService = context.getSystemService("connectivity");
            Intrinsics.b(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            f02.add(new S4.d((ConnectivityManager) systemService));
        } else {
            Intrinsics.checkNotNull(hVar);
            f02.addAll(CollectionsKt.listOf(new T4.e(hVar, 0), new T4.e(hVar, 1), new T4.g(hVar), new T4.f(hVar)));
        }
        this.f5970a = f02;
    }

    public void a(String name, String value) {
        Intrinsics.d(name, "name");
        Intrinsics.d(value, "value");
        Vb.c.h(name);
        Vb.c.j(value, name);
        b(name, value);
    }

    public void b(String name, String value) {
        Intrinsics.d(name, "name");
        Intrinsics.d(value, "value");
        ArrayList arrayList = this.f5970a;
        arrayList.add(name);
        arrayList.add(StringsKt.g2(value).toString());
    }

    public void c(String name, String value) {
        Intrinsics.d(name, "name");
        Intrinsics.d(value, "value");
        if (name.length() <= 0) {
            throw new IllegalArgumentException("name is empty");
        }
        int length = name.length();
        for (int i10 = 0; i10 < length; i10++) {
            char charAt = name.charAt(i10);
            if ('!' > charAt || charAt >= 127) {
                throw new IllegalArgumentException(Hl.b.i("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(charAt), Integer.valueOf(i10), name).toString());
            }
        }
        b(name, value);
    }

    public r d() {
        return new r((String[]) this.f5970a.toArray(new String[0]));
    }

    public io.sentry.I e() {
        ArrayList arrayList = this.f5970a;
        if (arrayList.isEmpty()) {
            return null;
        }
        return (io.sentry.I) j0.f.d(1, arrayList);
    }

    public boolean f() {
        if (this.f5970a.size() == 1) {
            return true;
        }
        io.sentry.I e10 = e();
        h();
        if (!(e() instanceof io.sentry.L)) {
            if (!(e() instanceof io.sentry.J)) {
                return false;
            }
            io.sentry.J j10 = (io.sentry.J) e();
            if (e10 == null || j10 == null) {
                return false;
            }
            j10.f47840a.add(e10.getValue());
            return false;
        }
        io.sentry.L l10 = (io.sentry.L) e();
        h();
        io.sentry.K k10 = (io.sentry.K) e();
        if (l10 == null || e10 == null || k10 == null) {
            return false;
        }
        k10.f47847a.put(l10.f47848a, e10.getValue());
        return false;
    }

    public boolean g(io.sentry.H h6) {
        Object c2 = h6.c();
        if (e() == null && c2 != null) {
            this.f5970a.add(new io.sentry.M(c2));
            return true;
        }
        if (e() instanceof io.sentry.L) {
            io.sentry.L l10 = (io.sentry.L) e();
            h();
            ((io.sentry.K) e()).f47847a.put(l10.f47848a, c2);
            return false;
        }
        if (!(e() instanceof io.sentry.J)) {
            return false;
        }
        ((io.sentry.J) e()).f47840a.add(c2);
        return false;
    }

    public void h() {
        ArrayList arrayList = this.f5970a;
        if (arrayList.isEmpty()) {
            return;
        }
        arrayList.remove(arrayList.size() - 1);
    }

    public void i(String str) {
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f5970a;
            if (i10 >= arrayList.size()) {
                return;
            }
            if (str.equalsIgnoreCase((String) arrayList.get(i10))) {
                arrayList.remove(i10);
                arrayList.remove(i10);
                i10 -= 2;
            }
            i10 += 2;
        }
    }

    public q(int i10) {
        switch (i10) {
            case 2:
                this.f5970a = new ArrayList();
                break;
            default:
                this.f5970a = new ArrayList(20);
                break;
        }
    }
}
