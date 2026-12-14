package xe;

import Aj.l;
import Mg.k;
import Rh.C;
import android.content.Context;
import androidx.room.I;
import dl.J;
import f2.C3252b;
import f2.C3255e;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: b, reason: collision with root package name */
    public static final C3255e f57532b = za.f.m0("fire-global");

    /* renamed from: c, reason: collision with root package name */
    public static final C3255e f57533c = za.f.m0("fire-count");

    /* renamed from: d, reason: collision with root package name */
    public static final C3255e f57534d = za.f.y0("last-used-date");

    /* renamed from: a, reason: collision with root package name */
    public final oe.b f57535a;

    public g(Context context, String str) {
        this.f57535a = new oe.b(context, C.p("FirebaseHeartBeat", str));
    }

    public final synchronized ArrayList a() {
        try {
            ArrayList arrayList = new ArrayList();
            String b7 = b(System.currentTimeMillis());
            oe.b bVar = this.f57535a;
            bVar.getClass();
            for (Map.Entry entry : ((Map) J.y(l.f841a, new k(bVar, null, 6))).entrySet()) {
                if (entry.getValue() instanceof Set) {
                    HashSet hashSet = new HashSet((Set) entry.getValue());
                    hashSet.remove(b7);
                    if (!hashSet.isEmpty()) {
                        arrayList.add(C5197a.a(((C3255e) entry.getKey()).f44413a, new ArrayList(hashSet)));
                    }
                }
            }
            long currentTimeMillis = System.currentTimeMillis();
            synchronized (this) {
                this.f57535a.a(new ua.b(currentTimeMillis, 1));
            }
            return arrayList;
        } catch (Throwable th2) {
            throw th2;
        }
        return arrayList;
    }

    public final synchronized String b(long j10) {
        return new Date(j10).toInstant().atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE);
    }

    public final synchronized C3255e c(C3252b c3252b, String str) {
        for (Map.Entry entry : c3252b.a().entrySet()) {
            if (entry.getValue() instanceof Set) {
                Iterator it = ((Set) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (str.equals((String) it.next())) {
                        return za.f.z0(((C3255e) entry.getKey()).f44413a);
                    }
                }
            }
        }
        return null;
    }

    public final synchronized void d(C3252b c3252b, String str) {
        try {
            C3255e c2 = c(c3252b, str);
            if (c2 == null) {
                return;
            }
            HashSet hashSet = new HashSet((Collection) I.h1(c3252b, c2, new HashSet()));
            hashSet.remove(str);
            if (hashSet.isEmpty()) {
                c3252b.e(c2);
            } else {
                c3252b.g(c2, hashSet);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized boolean e(C3255e key, long j10) {
        Continuation continuation;
        l lVar;
        long longValue;
        oe.b bVar = this.f57535a;
        bVar.getClass();
        Intrinsics.d(key, "key");
        continuation = null;
        G4.b bVar2 = new G4.b(bVar, key, continuation, 15);
        lVar = l.f841a;
        longValue = ((Long) J.y(lVar, bVar2)).longValue();
        synchronized (this) {
        }
        if (b(longValue).equals(b(j10))) {
            return false;
        }
        oe.b bVar3 = this.f57535a;
        Long valueOf = Long.valueOf(j10);
        bVar3.getClass();
        return true;
    }
}
