package com.braze.storage;

import A.B;
import B5.C0182h;
import android.content.Context;
import b6.C1479c;
import com.braze.enums.DataStoreKey;
import com.braze.enums.DataStoreValueType;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import nl.AbstractC4453d;
import nl.InterfaceC4450a;
import org.json.JSONObject;
import wl.C5146e;
import xl.AbstractC5236d;
import xl.C5235c;

/* loaded from: classes.dex */
public final class k2 {

    /* renamed from: f, reason: collision with root package name */
    public static final int f25205f = (int) TimeUnit.SECONDS.toMillis(10);

    /* renamed from: g, reason: collision with root package name */
    public static final int f25206g = (int) TimeUnit.MINUTES.toMillis(5);

    /* renamed from: a, reason: collision with root package name */
    public final com.braze.events.d f25207a;

    /* renamed from: b, reason: collision with root package name */
    public final j2 f25208b;

    /* renamed from: c, reason: collision with root package name */
    public final ReentrantLock f25209c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC4450a f25210d;

    /* renamed from: e, reason: collision with root package name */
    public com.braze.models.response.m f25211e;

    public k2(Context context, String apiKey, com.braze.events.d internalEventPublisher) {
        k2 k2Var;
        Map w6;
        Intrinsics.d(context, "context");
        Intrinsics.d(apiKey, "apiKey");
        Intrinsics.d(internalEventPublisher, "internalEventPublisher");
        this.f25207a = internalEventPublisher;
        j2 j2Var = new j2(context, apiKey);
        this.f25208b = j2Var;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f25209c = reentrantLock;
        this.f25210d = AbstractC4453d.a();
        DataStoreKey dataStoreKey = DataStoreKey.LAST_ACCESSED_SDK_VERSION;
        String readString = j2Var.readString(dataStoreKey, "");
        if (Intrinsics.areEqual("40.1.1", readString)) {
            k2Var = this;
        } else {
            k2Var = this;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) k2Var, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new C0182h(readString, 21), 6, (Object) null);
            j2Var.writeData(DataStoreKey.CONFIG_TIME, 0L);
            j2Var.writeData(dataStoreKey, "40.1.1");
        }
        com.braze.models.response.m mVar = new com.braze.models.response.m();
        mVar.f24934c = e();
        mVar.f24933b = f();
        mVar.f24935d = g();
        mVar.f24932a = i();
        mVar.f24942k = r();
        mVar.f24936e = t();
        mVar.f24937f = s();
        mVar.f24938g = q();
        mVar.f24940i = H();
        mVar.f24939h = I();
        mVar.f24941j = D();
        mVar.f24943l = F();
        mVar.m = G();
        mVar.n = m();
        mVar.f24944o = K();
        mVar.f24945p = u();
        mVar.f24949t = E();
        mVar.f24946q = J();
        mVar.f24947r = o();
        mVar.f24948s = n();
        mVar.u = v();
        mVar.f24952x = l();
        mVar.f24950v = k();
        mVar.f24951w = j();
        mVar.f24953y = L();
        mVar.f24954z = y();
        mVar.f24926B = A();
        mVar.f24927C = B();
        mVar.f24928D = C();
        mVar.f24925A = Long.valueOf(z());
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar2 = k2Var.f25211e;
            try {
                if (mVar2 != null) {
                    w6 = mVar2.f24929E;
                    if (w6 == null) {
                    }
                    reentrantLock.unlock();
                    mVar.f24929E = w6;
                    mVar.f24930F = d();
                    mVar.f24931G = p();
                    reentrantLock.lock();
                    k2Var.f25211e = mVar;
                    Unit unit = Unit.INSTANCE;
                    return;
                }
                k2Var.f25211e = mVar;
                Unit unit2 = Unit.INSTANCE;
                return;
            } finally {
                reentrantLock.unlock();
            }
            w6 = w();
            reentrantLock.unlock();
            mVar.f24929E = w6;
            mVar.f24930F = d();
            mVar.f24931G = p();
            reentrantLock.lock();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static final String N() {
        return "Attempting to unlock server config info";
    }

    public static final String O() {
        return "Unlocking config info lock.";
    }

    public static final String P() {
        return "Tried to unlock server config info when not locked.";
    }

    public static final String Q() {
        return "Could not persist server config to DataStore.";
    }

    public static final String R() {
        return "Could not persist server config to DataStore.";
    }

    public static final String S() {
        return "Server config is older than previous config time. Not sending out ConfigChangeEvent.";
    }

    public static final String a(String str, String str2) {
        return B.o("Detected SDK update from '", str, "' -> '", str2, "'. Clearing config update time.");
    }

    public static final String b(com.braze.models.response.m mVar) {
        return "Finishing updating server config to " + mVar;
    }

    public static final String c() {
        return "Not allowing server config info unlock. Returning null.";
    }

    public static final String h() {
        return "Experienced exception retrieving blocklisted strings from local storage. Returning empty set.";
    }

    public static final String x() {
        return "Failed to parse endpoint override from storage";
    }

    public final long A() {
        long j10;
        long longValue;
        ReentrantLock reentrantLock = this.f25209c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f25211e;
            if (mVar == null) {
                j10 = 0;
                Long readLong = this.f25208b.readLong(DataStoreKey.SDK_DEBUGGER_FLUSH_INTERVAL_BYTES, 0L);
                if (readLong != null) {
                    longValue = readLong.longValue();
                }
                reentrantLock.unlock();
                return j10;
            }
            longValue = mVar.f24926B;
            j10 = longValue;
            reentrantLock.unlock();
            return j10;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final long B() {
        long j10;
        long longValue;
        ReentrantLock reentrantLock = this.f25209c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f25211e;
            if (mVar == null) {
                j10 = 0;
                Long readLong = this.f25208b.readLong(DataStoreKey.SDK_DEBUGGER_FLUSH_INTERVAL_SECONDS, 0L);
                if (readLong != null) {
                    longValue = readLong.longValue();
                }
                reentrantLock.unlock();
                return j10;
            }
            longValue = mVar.f24927C;
            j10 = longValue;
            reentrantLock.unlock();
            return j10;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final long C() {
        long j10;
        long longValue;
        ReentrantLock reentrantLock = this.f25209c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f25211e;
            if (mVar == null) {
                j10 = 0;
                Long readLong = this.f25208b.readLong(DataStoreKey.SDK_DEBUGGER_MAX_PAYLOAD_BYTES, 0L);
                if (readLong != null) {
                    longValue = readLong.longValue();
                }
                reentrantLock.unlock();
                return j10;
            }
            longValue = mVar.f24928D;
            j10 = longValue;
            reentrantLock.unlock();
            return j10;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final boolean D() {
        boolean booleanValue;
        ReentrantLock reentrantLock = this.f25209c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f25211e;
            if (mVar != null) {
                booleanValue = mVar.f24941j;
            } else {
                Boolean readBoolean = this.f25208b.readBoolean(DataStoreKey.CONTENT_CARDS_ENABLED, Boolean.FALSE);
                booleanValue = readBoolean != null ? readBoolean.booleanValue() : false;
            }
            reentrantLock.unlock();
            return booleanValue;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final boolean E() {
        boolean booleanValue;
        ReentrantLock reentrantLock = this.f25209c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f25211e;
            if (mVar != null) {
                booleanValue = mVar.f24949t;
            } else {
                Boolean readBoolean = this.f25208b.readBoolean(DataStoreKey.DUST_ENABLED, Boolean.FALSE);
                booleanValue = readBoolean != null ? readBoolean.booleanValue() : false;
            }
            reentrantLock.unlock();
            return booleanValue;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final boolean F() {
        boolean booleanValue;
        ReentrantLock reentrantLock = this.f25209c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f25211e;
            if (mVar != null) {
                booleanValue = mVar.f24943l;
            } else {
                Boolean readBoolean = this.f25208b.readBoolean(DataStoreKey.EPHEMERAL_EVENTS_ENABLED, Boolean.FALSE);
                booleanValue = readBoolean != null ? readBoolean.booleanValue() : false;
            }
            reentrantLock.unlock();
            return booleanValue;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final boolean G() {
        boolean booleanValue;
        ReentrantLock reentrantLock = this.f25209c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f25211e;
            if (mVar != null) {
                booleanValue = mVar.m;
            } else {
                Boolean readBoolean = this.f25208b.readBoolean(DataStoreKey.FEATURE_FLAGS_ENABLED, Boolean.FALSE);
                booleanValue = readBoolean != null ? readBoolean.booleanValue() : false;
            }
            reentrantLock.unlock();
            return booleanValue;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final boolean H() {
        boolean booleanValue;
        ReentrantLock reentrantLock = this.f25209c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f25211e;
            if (mVar != null) {
                booleanValue = mVar.f24940i;
            } else {
                Boolean readBoolean = this.f25208b.readBoolean(DataStoreKey.GEOFENCES_ENABLED, Boolean.FALSE);
                booleanValue = readBoolean != null ? readBoolean.booleanValue() : false;
            }
            reentrantLock.unlock();
            return booleanValue;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final boolean I() {
        boolean booleanValue;
        ReentrantLock reentrantLock = this.f25209c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f25211e;
            if (mVar != null) {
                booleanValue = mVar.f24939h;
            } else {
                Boolean readBoolean = this.f25208b.readBoolean(DataStoreKey.GEOFENCES_ENABLED_SET, Boolean.FALSE);
                booleanValue = readBoolean != null ? readBoolean.booleanValue() : false;
            }
            reentrantLock.unlock();
            return booleanValue;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final boolean J() {
        boolean booleanValue;
        ReentrantLock reentrantLock = this.f25209c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f25211e;
            if (mVar != null) {
                booleanValue = mVar.f24946q;
            } else {
                Boolean readBoolean = this.f25208b.readBoolean(DataStoreKey.GLOBAL_REQUEST_RATE_LIMITING_ENABLED, Boolean.TRUE);
                booleanValue = readBoolean != null ? readBoolean.booleanValue() : true;
            }
            reentrantLock.unlock();
            return booleanValue;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final boolean K() {
        boolean booleanValue;
        ReentrantLock reentrantLock = this.f25209c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f25211e;
            if (mVar != null) {
                booleanValue = mVar.f24944o;
            } else {
                Boolean readBoolean = this.f25208b.readBoolean(DataStoreKey.PUSH_MAX_ENABLED, Boolean.FALSE);
                booleanValue = readBoolean != null ? readBoolean.booleanValue() : false;
            }
            reentrantLock.unlock();
            return booleanValue;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final boolean L() {
        boolean booleanValue;
        ReentrantLock reentrantLock = this.f25209c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f25211e;
            if (mVar != null) {
                booleanValue = mVar.f24953y;
            } else {
                Boolean readBoolean = this.f25208b.readBoolean(DataStoreKey.SDK_DEBUGGER_ENABLED, Boolean.FALSE);
                booleanValue = readBoolean != null ? readBoolean.booleanValue() : false;
            }
            reentrantLock.unlock();
            return booleanValue;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final void M() {
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new defpackage.c(25), 6, (Object) null);
        if (this.f25210d.b()) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new defpackage.c(26), 7, (Object) null);
            try {
                this.f25210d.c(null);
            } catch (IllegalStateException e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new defpackage.c(27), 4, (Object) null);
            }
        }
    }

    public final boolean d() {
        boolean booleanValue;
        ReentrantLock reentrantLock = this.f25209c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f25211e;
            if (mVar != null) {
                booleanValue = mVar.f24930F;
            } else {
                Boolean readBoolean = this.f25208b.readBoolean(DataStoreKey.BANNERS_ENABLED, Boolean.FALSE);
                booleanValue = readBoolean != null ? readBoolean.booleanValue() : false;
            }
            reentrantLock.unlock();
            return booleanValue;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final Set e() {
        Set a2;
        ReentrantLock reentrantLock = this.f25209c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f25211e;
            if (mVar != null) {
                a2 = mVar.f24934c;
                if (a2 == null) {
                }
                reentrantLock.unlock();
                return a2;
            }
            a2 = a(DataStoreKey.BLOCKLISTED_ATTRIBUTES);
            reentrantLock.unlock();
            return a2;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final Set f() {
        Set a2;
        ReentrantLock reentrantLock = this.f25209c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f25211e;
            if (mVar != null) {
                a2 = mVar.f24933b;
                if (a2 == null) {
                }
                reentrantLock.unlock();
                return a2;
            }
            a2 = a(DataStoreKey.BLOCKLISTED_EVENTS);
            reentrantLock.unlock();
            return a2;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final Set g() {
        Set a2;
        ReentrantLock reentrantLock = this.f25209c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f25211e;
            if (mVar != null) {
                a2 = mVar.f24935d;
                if (a2 == null) {
                }
                reentrantLock.unlock();
                return a2;
            }
            a2 = a(DataStoreKey.BLOCKLISTED_PURCHASES);
            reentrantLock.unlock();
            return a2;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final long i() {
        long j10;
        long longValue;
        ReentrantLock reentrantLock = this.f25209c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f25211e;
            if (mVar == null) {
                j10 = 0;
                Long readLong = this.f25208b.readLong(DataStoreKey.CONFIG_TIME, 0L);
                if (readLong != null) {
                    longValue = readLong.longValue();
                }
                reentrantLock.unlock();
                return j10;
            }
            longValue = mVar.f24932a;
            j10 = longValue;
            reentrantLock.unlock();
            return j10;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final int j() {
        int i10;
        int intValue;
        ReentrantLock reentrantLock = this.f25209c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f25211e;
            if (mVar == null) {
                j2 j2Var = this.f25208b;
                DataStoreKey dataStoreKey = DataStoreKey.DEFAULT_REQUEST_BACKOFF_MAX_SLEEP_DURATION_MS;
                i10 = f25206g;
                Integer readInt = j2Var.readInt(dataStoreKey, Integer.valueOf(i10));
                if (readInt != null) {
                    intValue = readInt.intValue();
                }
                reentrantLock.unlock();
                return i10;
            }
            intValue = mVar.f24951w;
            i10 = intValue;
            reentrantLock.unlock();
            return i10;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final int k() {
        int i10;
        int intValue;
        ReentrantLock reentrantLock = this.f25209c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f25211e;
            if (mVar == null) {
                j2 j2Var = this.f25208b;
                DataStoreKey dataStoreKey = DataStoreKey.DEFAULT_REQUEST_BACKOFF_MIN_SLEEP_DURATION_MS;
                i10 = f25205f;
                Integer readInt = j2Var.readInt(dataStoreKey, Integer.valueOf(i10));
                if (readInt != null) {
                    intValue = readInt.intValue();
                }
                reentrantLock.unlock();
                return i10;
            }
            intValue = mVar.f24950v;
            i10 = intValue;
            reentrantLock.unlock();
            return i10;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final int l() {
        int i10;
        int intValue;
        ReentrantLock reentrantLock = this.f25209c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f25211e;
            if (mVar == null) {
                i10 = 3;
                Integer readInt = this.f25208b.readInt(DataStoreKey.DEFAULT_REQUEST_BACKOFF_SCALE_FACTOR, 3);
                if (readInt != null) {
                    intValue = readInt.intValue();
                }
                reentrantLock.unlock();
                return i10;
            }
            intValue = mVar.f24952x;
            i10 = intValue;
            reentrantLock.unlock();
            return i10;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final int m() {
        int i10;
        int intValue;
        ReentrantLock reentrantLock = this.f25209c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f25211e;
            if (mVar == null) {
                i10 = -1;
                Integer readInt = this.f25208b.readInt(DataStoreKey.FEATURE_FLAGS_RATE_REFRESH_RATE_LIMIT, -1);
                if (readInt != null) {
                    intValue = readInt.intValue();
                }
                reentrantLock.unlock();
                return i10;
            }
            intValue = mVar.n;
            i10 = intValue;
            reentrantLock.unlock();
            return i10;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final int n() {
        int i10;
        int intValue;
        ReentrantLock reentrantLock = this.f25209c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f25211e;
            if (mVar == null) {
                i10 = 30;
                Integer readInt = this.f25208b.readInt(DataStoreKey.GLOBAL_REQUEST_RATE_LIMITING_CAPACITY, 30);
                if (readInt != null) {
                    intValue = readInt.intValue();
                }
                reentrantLock.unlock();
                return i10;
            }
            intValue = mVar.f24948s;
            i10 = intValue;
            reentrantLock.unlock();
            return i10;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final int o() {
        int i10;
        int intValue;
        ReentrantLock reentrantLock = this.f25209c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f25211e;
            if (mVar == null) {
                i10 = 30;
                Integer readInt = this.f25208b.readInt(DataStoreKey.GLOBAL_REQUEST_RATE_LIMITING_REFILL_RATE, 30);
                if (readInt != null) {
                    intValue = readInt.intValue();
                }
                reentrantLock.unlock();
                return i10;
            }
            intValue = mVar.f24947r;
            i10 = intValue;
            reentrantLock.unlock();
            return i10;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final int p() {
        int i10;
        int intValue;
        ReentrantLock reentrantLock = this.f25209c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f25211e;
            if (mVar == null) {
                i10 = 0;
                Integer readInt = this.f25208b.readInt(DataStoreKey.MAX_BANNER_PLACEMENTS, 0);
                if (readInt != null) {
                    intValue = readInt.intValue();
                }
                reentrantLock.unlock();
                return i10;
            }
            intValue = mVar.f24931G;
            i10 = intValue;
            reentrantLock.unlock();
            return i10;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final int q() {
        int i10;
        int intValue;
        ReentrantLock reentrantLock = this.f25209c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f25211e;
            if (mVar == null) {
                i10 = -1;
                Integer readInt = this.f25208b.readInt(DataStoreKey.GEOFENCES_MAX_NUM_TO_REGISTER, -1);
                if (readInt != null) {
                    intValue = readInt.intValue();
                }
                reentrantLock.unlock();
                return i10;
            }
            intValue = mVar.f24938g;
            i10 = intValue;
            reentrantLock.unlock();
            return i10;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final long r() {
        long j10;
        long longValue;
        ReentrantLock reentrantLock = this.f25209c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f25211e;
            if (mVar == null) {
                j10 = -1;
                Long readLong = this.f25208b.readLong(DataStoreKey.MESSAGING_SESSION_TIMEOUT, -1L);
                if (readLong != null) {
                    longValue = readLong.longValue();
                }
                reentrantLock.unlock();
                return j10;
            }
            longValue = mVar.f24942k;
            j10 = longValue;
            reentrantLock.unlock();
            return j10;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final int s() {
        int i10;
        int intValue;
        ReentrantLock reentrantLock = this.f25209c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f25211e;
            if (mVar == null) {
                i10 = -1;
                Integer readInt = this.f25208b.readInt(DataStoreKey.GEOFENCES_MIN_TIME_REPORT, -1);
                if (readInt != null) {
                    intValue = readInt.intValue();
                }
                reentrantLock.unlock();
                return i10;
            }
            intValue = mVar.f24937f;
            i10 = intValue;
            reentrantLock.unlock();
            return i10;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final int t() {
        int i10;
        int intValue;
        ReentrantLock reentrantLock = this.f25209c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f25211e;
            if (mVar == null) {
                i10 = -1;
                Integer readInt = this.f25208b.readInt(DataStoreKey.GEOFENCES_MIN_TIME_REQUEST, -1);
                if (readInt != null) {
                    intValue = readInt.intValue();
                }
                reentrantLock.unlock();
                return i10;
            }
            intValue = mVar.f24936e;
            i10 = intValue;
            reentrantLock.unlock();
            return i10;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final long u() {
        long j10;
        long longValue;
        ReentrantLock reentrantLock = this.f25209c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f25211e;
            if (mVar == null) {
                j10 = 86400;
                Long readLong = this.f25208b.readLong(DataStoreKey.PUSH_MAX_REDELIVER_BUFFER, 86400L);
                if (readLong != null) {
                    longValue = readLong.longValue();
                }
                reentrantLock.unlock();
                return j10;
            }
            longValue = mVar.f24945p;
            j10 = longValue;
            reentrantLock.unlock();
            return j10;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final long v() {
        long j10;
        long longValue;
        ReentrantLock reentrantLock = this.f25209c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f25211e;
            if (mVar == null) {
                j10 = -1;
                Long readLong = this.f25208b.readLong(DataStoreKey.PUSH_MAX_REDELIVER_DEDUPE_BUFFER, -1L);
                if (readLong != null) {
                    longValue = readLong.longValue();
                }
                reentrantLock.unlock();
                return j10;
            }
            longValue = mVar.u;
            j10 = longValue;
            reentrantLock.unlock();
            return j10;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final LinkedHashMap w() {
        String str = "";
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            String readString = this.f25208b.readString(DataStoreKey.GLOBAL_REQUEST_RATE_LIMIT_ENDPOINT_OVERRIDES, "");
            if (readString != null) {
                str = readString;
            }
            if (str.length() != 0) {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> keys = jSONObject.keys();
                Intrinsics.c(keys, "keys(...)");
                while (keys.hasNext()) {
                    String next = keys.next();
                    com.braze.requests.l lVar = com.braze.requests.m.f25065b;
                    Intrinsics.checkNotNull(next);
                    com.braze.requests.m a2 = lVar.a(next);
                    if (a2 != null) {
                        JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                        linkedHashMap.put(a2, new com.braze.models.response.j(jSONObject2.getInt("capacity"), jSONObject2.getInt("refill")));
                    }
                }
            }
            return linkedHashMap;
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new b6.l(2), 4, (Object) null);
            return linkedHashMap;
        }
    }

    public final String y() {
        String readString;
        ReentrantLock reentrantLock = this.f25209c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f25211e;
            if (mVar != null) {
                readString = mVar.f24954z;
                if (readString == null) {
                }
                reentrantLock.unlock();
                return readString;
            }
            readString = this.f25208b.readString(DataStoreKey.SDK_DEBUGGER_AUTHORIZATION_CODE, null);
            reentrantLock.unlock();
            return readString;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final long z() {
        long j10;
        long longValue;
        Long l10;
        ReentrantLock reentrantLock = this.f25209c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f25211e;
            if (mVar == null || (l10 = mVar.f24925A) == null) {
                j10 = -1;
                Long readLong = this.f25208b.readLong(DataStoreKey.SDK_DEBUGGER_EXPIRATION_TIME, -1L);
                if (readLong != null) {
                    longValue = readLong.longValue();
                }
                reentrantLock.unlock();
                return j10;
            }
            longValue = l10.longValue();
            j10 = longValue;
            reentrantLock.unlock();
            return j10;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public static final String b() {
        return "Attempting to acquire server config lock";
    }

    public final void a(com.braze.models.response.m serverConfig) {
        String str;
        String str2;
        Intrinsics.d(serverConfig, "serverConfig");
        ReentrantLock reentrantLock = this.f25209c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f25211e;
            this.f25211e = serverConfig;
            Unit unit = Unit.INSTANCE;
            try {
                Set set = serverConfig.f24933b;
                String str3 = "[]";
                if (set != null) {
                    j2 j2Var = this.f25208b;
                    DataStoreKey dataStoreKey = DataStoreKey.BLOCKLISTED_EVENTS;
                    List G02 = CollectionsKt.G0(set);
                    if (dataStoreKey.getType() != DataStoreValueType.LIST) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) new p0(dataStoreKey), 12, (Object) null);
                    } else {
                        try {
                            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                            try {
                                C5235c c5235c = AbstractC5236d.f57785d;
                                c5235c.getClass();
                                str2 = c5235c.b(G02, new C5146e(wl.y0.f57262a));
                            } catch (Exception e10) {
                                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) com.braze.support.e.f25337a, 4, (Object) null);
                                str2 = (!(G02 instanceof Map) && (G02 instanceof List)) ? "[]" : "{}";
                            }
                            j2Var.writeData(dataStoreKey, str2);
                        } catch (Exception e11) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e11, false, (Function0) new q0(dataStoreKey), 8, (Object) null);
                        }
                    }
                }
                Set set2 = serverConfig.f24934c;
                if (set2 != null) {
                    j2 j2Var2 = this.f25208b;
                    DataStoreKey dataStoreKey2 = DataStoreKey.BLOCKLISTED_ATTRIBUTES;
                    List G03 = CollectionsKt.G0(set2);
                    if (dataStoreKey2.getType() != DataStoreValueType.LIST) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) new p0(dataStoreKey2), 12, (Object) null);
                    } else {
                        try {
                            DataStoreUtils dataStoreUtils2 = DataStoreUtils.INSTANCE;
                            try {
                                C5235c c5235c2 = AbstractC5236d.f57785d;
                                c5235c2.getClass();
                                str = c5235c2.b(G03, new C5146e(wl.y0.f57262a));
                            } catch (Exception e12) {
                                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils2, BrazeLogger.Priority.f25326E, (Throwable) e12, false, (Function0) com.braze.support.e.f25337a, 4, (Object) null);
                                str = (!(G03 instanceof Map) && (G03 instanceof List)) ? "[]" : "{}";
                            }
                            j2Var2.writeData(dataStoreKey2, str);
                        } catch (Exception e13) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e13, false, (Function0) new q0(dataStoreKey2), 8, (Object) null);
                        }
                    }
                }
                Set set3 = serverConfig.f24935d;
                if (set3 != null) {
                    j2 j2Var3 = this.f25208b;
                    DataStoreKey dataStoreKey3 = DataStoreKey.BLOCKLISTED_PURCHASES;
                    List G04 = CollectionsKt.G0(set3);
                    if (dataStoreKey3.getType() != DataStoreValueType.LIST) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) new p0(dataStoreKey3), 12, (Object) null);
                    } else {
                        try {
                            DataStoreUtils dataStoreUtils3 = DataStoreUtils.INSTANCE;
                            try {
                                C5235c c5235c3 = AbstractC5236d.f57785d;
                                c5235c3.getClass();
                                str3 = c5235c3.b(G04, new C5146e(wl.y0.f57262a));
                            } catch (Exception e14) {
                                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils3, BrazeLogger.Priority.f25326E, (Throwable) e14, false, (Function0) com.braze.support.e.f25337a, 4, (Object) null);
                                if ((G04 instanceof Map) || !(G04 instanceof List)) {
                                    str3 = "{}";
                                }
                            }
                            j2Var3.writeData(dataStoreKey3, str3);
                        } catch (Exception e15) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e15, false, (Function0) new q0(dataStoreKey3), 8, (Object) null);
                        }
                    }
                }
                Map map = serverConfig.f24929E;
                if (map != null) {
                    JSONObject jSONObject = new JSONObject();
                    for (com.braze.requests.m mVar2 : map.keySet()) {
                        com.braze.models.response.j jVar = (com.braze.models.response.j) map.get(mVar2);
                        if (jVar != null) {
                            jSONObject.put(mVar2.name(), new JSONObject().put("refill", jVar.f24922b).put("capacity", jVar.f24921a));
                        }
                    }
                    j2 j2Var4 = this.f25208b;
                    DataStoreKey dataStoreKey4 = DataStoreKey.GLOBAL_REQUEST_RATE_LIMIT_ENDPOINT_OVERRIDES;
                    String jSONObject2 = jSONObject.toString();
                    Intrinsics.c(jSONObject2, "toString(...)");
                    j2Var4.writeData(dataStoreKey4, jSONObject2);
                }
                this.f25208b.writeData(DataStoreKey.CONFIG_TIME, Long.valueOf(serverConfig.f24932a));
                this.f25208b.writeData(DataStoreKey.EPHEMERAL_EVENTS_ENABLED, Boolean.valueOf(serverConfig.f24943l));
                this.f25208b.writeData(DataStoreKey.GEOFENCES_ENABLED_SET, Boolean.valueOf(serverConfig.f24939h));
                this.f25208b.writeData(DataStoreKey.GEOFENCES_ENABLED, Boolean.valueOf(serverConfig.f24940i));
                this.f25208b.writeData(DataStoreKey.GEOFENCES_MIN_TIME_REQUEST, Integer.valueOf(serverConfig.f24936e));
                this.f25208b.writeData(DataStoreKey.GEOFENCES_MIN_TIME_REPORT, Integer.valueOf(serverConfig.f24937f));
                this.f25208b.writeData(DataStoreKey.GEOFENCES_MAX_NUM_TO_REGISTER, Integer.valueOf(serverConfig.f24938g));
                this.f25208b.writeData(DataStoreKey.MESSAGING_SESSION_TIMEOUT, Long.valueOf(serverConfig.f24942k));
                this.f25208b.writeData(DataStoreKey.DUST_ENABLED, Boolean.valueOf(serverConfig.f24949t));
                this.f25208b.writeData(DataStoreKey.CONTENT_CARDS_ENABLED, Boolean.valueOf(serverConfig.f24941j));
                this.f25208b.writeData(DataStoreKey.FEATURE_FLAGS_ENABLED, Boolean.valueOf(serverConfig.m));
                this.f25208b.writeData(DataStoreKey.FEATURE_FLAGS_RATE_REFRESH_RATE_LIMIT, Integer.valueOf(serverConfig.n));
                this.f25208b.writeData(DataStoreKey.PUSH_MAX_ENABLED, Boolean.valueOf(serverConfig.f24944o));
                this.f25208b.writeData(DataStoreKey.PUSH_MAX_REDELIVER_BUFFER, Long.valueOf(serverConfig.f24945p));
                this.f25208b.writeData(DataStoreKey.PUSH_MAX_REDELIVER_DEDUPE_BUFFER, Long.valueOf(serverConfig.u));
                this.f25208b.writeData(DataStoreKey.GLOBAL_REQUEST_RATE_LIMITING_ENABLED, Boolean.valueOf(serverConfig.f24946q));
                this.f25208b.writeData(DataStoreKey.GLOBAL_REQUEST_RATE_LIMITING_CAPACITY, Integer.valueOf(serverConfig.f24948s));
                this.f25208b.writeData(DataStoreKey.GLOBAL_REQUEST_RATE_LIMITING_REFILL_RATE, Integer.valueOf(serverConfig.f24947r));
                this.f25208b.writeData(DataStoreKey.DEFAULT_REQUEST_BACKOFF_MIN_SLEEP_DURATION_MS, Integer.valueOf(serverConfig.f24950v));
                this.f25208b.writeData(DataStoreKey.DEFAULT_REQUEST_BACKOFF_MAX_SLEEP_DURATION_MS, Integer.valueOf(serverConfig.f24951w));
                this.f25208b.writeData(DataStoreKey.DEFAULT_REQUEST_BACKOFF_SCALE_FACTOR, Integer.valueOf(serverConfig.f24952x));
                this.f25208b.writeData(DataStoreKey.SDK_DEBUGGER_ENABLED, Boolean.valueOf(serverConfig.f24953y));
                Long l10 = serverConfig.f24925A;
                if (l10 != null) {
                    this.f25208b.writeData(DataStoreKey.SDK_DEBUGGER_EXPIRATION_TIME, Long.valueOf(l10.longValue()));
                }
                String str4 = serverConfig.f24954z;
                if (str4 != null) {
                    this.f25208b.writeData(DataStoreKey.SDK_DEBUGGER_AUTHORIZATION_CODE, str4);
                }
                this.f25208b.writeData(DataStoreKey.SDK_DEBUGGER_FLUSH_INTERVAL_BYTES, Long.valueOf(serverConfig.f24926B));
                this.f25208b.writeData(DataStoreKey.SDK_DEBUGGER_FLUSH_INTERVAL_SECONDS, Long.valueOf(serverConfig.f24927C));
                this.f25208b.writeData(DataStoreKey.SDK_DEBUGGER_MAX_PAYLOAD_BYTES, Long.valueOf(serverConfig.f24928D));
                this.f25208b.writeData(DataStoreKey.BANNERS_ENABLED, Boolean.valueOf(serverConfig.f24930F));
                this.f25208b.writeData(DataStoreKey.MAX_BANNER_PLACEMENTS, Integer.valueOf(serverConfig.f24931G));
            } catch (Exception e16) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e16, false, (Function0) new defpackage.c(24), 4, (Object) null);
            }
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new U5.c(serverConfig, 1), 6, (Object) null);
            if (mVar != null) {
                if (serverConfig.f24932a > mVar.f24932a) {
                    this.f25207a.b(new com.braze.events.internal.d(mVar, serverConfig), com.braze.events.internal.d.class);
                } else {
                    BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new defpackage.c(28), 7, (Object) null);
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void a(com.braze.managers.d1 sdkDebugConfig) {
        Intrinsics.d(sdkDebugConfig, "sdkDebugConfig");
        ReentrantLock reentrantLock = this.f25209c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f25211e;
            if (mVar != null) {
                mVar.f24953y = sdkDebugConfig.f24637a;
            }
            if (mVar != null) {
                mVar.f24926B = sdkDebugConfig.f24640d;
            }
            if (mVar != null) {
                mVar.f24927C = sdkDebugConfig.f24641e;
            }
            if (mVar != null) {
                mVar.f24928D = sdkDebugConfig.f24642f;
            }
            String str = sdkDebugConfig.f24639c;
            if (str != null && mVar != null) {
                mVar.f24954z = str;
            }
            Long l10 = sdkDebugConfig.f24638b;
            if (l10 != null) {
                long longValue = l10.longValue();
                com.braze.models.response.m mVar2 = this.f25211e;
                if (mVar2 != null) {
                    mVar2.f24925A = Long.valueOf(longValue);
                }
                Unit unit = Unit.INSTANCE;
            }
            reentrantLock.unlock();
            try {
                com.braze.models.response.m mVar3 = this.f25211e;
                if (mVar3 != null) {
                    this.f25208b.writeData(DataStoreKey.SDK_DEBUGGER_ENABLED, Boolean.valueOf(mVar3.f24953y));
                    Long l11 = mVar3.f24925A;
                    if (l11 != null) {
                        this.f25208b.writeData(DataStoreKey.SDK_DEBUGGER_EXPIRATION_TIME, Long.valueOf(l11.longValue()));
                    }
                    String str2 = mVar3.f24954z;
                    if (str2 != null) {
                        this.f25208b.writeData(DataStoreKey.SDK_DEBUGGER_AUTHORIZATION_CODE, str2);
                    }
                    this.f25208b.writeData(DataStoreKey.SDK_DEBUGGER_FLUSH_INTERVAL_BYTES, Long.valueOf(mVar3.f24926B));
                    this.f25208b.writeData(DataStoreKey.SDK_DEBUGGER_FLUSH_INTERVAL_SECONDS, Long.valueOf(mVar3.f24927C));
                    this.f25208b.writeData(DataStoreKey.SDK_DEBUGGER_MAX_PAYLOAD_BYTES, Long.valueOf(mVar3.f24928D));
                }
            } catch (Exception e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new C1479c(28), 4, (Object) null);
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new U.m(26, this), 6, (Object) null);
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public static final String a(k2 k2Var) {
        return "Finishing updating server config to " + k2Var.f25211e;
    }

    public final Pair a() {
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.Priority priority = BrazeLogger.Priority.f25328V;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, (Function0) new b6.l(0), 6, (Object) null);
        if (!this.f25210d.tryLock()) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, (Function0) new b6.l(1), 6, (Object) null);
            return null;
        }
        return new Pair(Long.valueOf(i()), Boolean.valueOf(i() <= 0));
    }

    public final HashSet a(DataStoreKey dataStoreKey) {
        ArrayList arrayList;
        List emptyList;
        try {
            j2 j2Var = this.f25208b;
            if (dataStoreKey.getType() != DataStoreValueType.LIST) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) new i0(dataStoreKey), 12, (Object) null);
                arrayList = new ArrayList();
            } else {
                try {
                    Object readData = j2Var.readData(dataStoreKey, "");
                    Intrinsics.b(readData, "null cannot be cast to non-null type kotlin.String");
                    String str = (String) readData;
                    if (StringsKt.G1(str)) {
                        arrayList = new ArrayList();
                    } else {
                        DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                        if (StringsKt.G1(str)) {
                            emptyList = CollectionsKt.emptyList();
                        } else if (Intrinsics.areEqual(StringsKt.g2(str).toString(), "null")) {
                            emptyList = CollectionsKt.emptyList();
                        } else {
                            try {
                                C5235c c5235c = AbstractC5236d.f57785d;
                                c5235c.getClass();
                                emptyList = (List) c5235c.a(str, new C5146e(wl.y0.f57262a));
                            } catch (Exception e10) {
                                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new com.braze.support.f(str), 4, (Object) null);
                                emptyList = CollectionsKt.emptyList();
                            }
                        }
                        arrayList = CollectionsKt.I0(emptyList);
                    }
                } catch (Exception e11) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e11, false, (Function0) new j0(dataStoreKey), 8, (Object) null);
                    arrayList = new ArrayList();
                }
            }
            return CollectionsKt.E0(arrayList);
        } catch (Exception e12) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e12, false, (Function0) new defpackage.c(29), 4, (Object) null);
            return new HashSet();
        }
    }
}
