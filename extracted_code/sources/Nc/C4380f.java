package nc;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.firebase.messaging.ServiceStarter;
import java.lang.reflect.InvocationTargetException;

/* renamed from: nc.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4380f extends ji.y {

    /* renamed from: c, reason: collision with root package name */
    public Boolean f52610c;

    /* renamed from: d, reason: collision with root package name */
    public String f52611d;

    /* renamed from: e, reason: collision with root package name */
    public InterfaceC4377e f52612e;

    /* renamed from: f, reason: collision with root package name */
    public Boolean f52613f;

    public final boolean C(String str) {
        C4390i0.k(((C4390i0) this.f50144b).f52676j);
        if (K1.c0((String) AbstractC4427z.f52962g1.a(null), str) || K1.c0((String) AbstractC4427z.f52965h1.a(null), str) || K1.c0((String) AbstractC4427z.f52968i1.a(null), str)) {
            return true;
        }
        return "1".equals(this.f52612e.f(str, "gaia_collection_enabled"));
    }

    public final boolean D(String str) {
        return "1".equals(this.f52612e.f(str, "measurement.event_sampling_enabled"));
    }

    public final boolean E() {
        if (this.f52610c == null) {
            Boolean O6 = O("app_measurement_lite");
            this.f52610c = O6;
            if (O6 == null) {
                this.f52610c = Boolean.FALSE;
            }
        }
        return this.f52610c.booleanValue() || !((C4390i0) this.f50144b).f52669c;
    }

    public final String F(String str) {
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        try {
            String str2 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, "");
            Preconditions.checkNotNull(str2);
            return str2;
        } catch (ClassNotFoundException e10) {
            S s6 = c4390i0.f52673g;
            C4390i0.m(s6);
            s6.f52428g.c(e10, "Could not find SystemProperties class");
            return "";
        } catch (IllegalAccessException e11) {
            S s10 = c4390i0.f52673g;
            C4390i0.m(s10);
            s10.f52428g.c(e11, "Could not access SystemProperties.get()");
            return "";
        } catch (NoSuchMethodException e12) {
            S s11 = c4390i0.f52673g;
            C4390i0.m(s11);
            s11.f52428g.c(e12, "Could not find SystemProperties.get() method");
            return "";
        } catch (InvocationTargetException e13) {
            S s12 = c4390i0.f52673g;
            C4390i0.m(s12);
            s12.f52428g.c(e13, "SystemProperties.get() threw an exception");
            return "";
        }
    }

    public final int G(String str, boolean z5) {
        int i10 = ServiceStarter.ERROR_UNKNOWN;
        if (z5) {
            i10 = Math.max(Math.min(K(str, AbstractC4427z.f52961g0), ServiceStarter.ERROR_UNKNOWN), 100);
        }
        return Math.max(i10, 256);
    }

    public final void H() {
        ((C4390i0) this.f50144b).getClass();
    }

    public final String I(String str, C4425y c4425y) {
        return TextUtils.isEmpty(str) ? (String) c4425y.a(null) : (String) c4425y.a(this.f52612e.f(str, c4425y.f52886a));
    }

    public final long J(String str, C4425y c4425y) {
        if (TextUtils.isEmpty(str)) {
            return ((Long) c4425y.a(null)).longValue();
        }
        String f6 = this.f52612e.f(str, c4425y.f52886a);
        if (TextUtils.isEmpty(f6)) {
            return ((Long) c4425y.a(null)).longValue();
        }
        try {
            return ((Long) c4425y.a(Long.valueOf(Long.parseLong(f6)))).longValue();
        } catch (NumberFormatException unused) {
            return ((Long) c4425y.a(null)).longValue();
        }
    }

    public final int K(String str, C4425y c4425y) {
        if (TextUtils.isEmpty(str)) {
            return ((Integer) c4425y.a(null)).intValue();
        }
        String f6 = this.f52612e.f(str, c4425y.f52886a);
        if (TextUtils.isEmpty(f6)) {
            return ((Integer) c4425y.a(null)).intValue();
        }
        try {
            return ((Integer) c4425y.a(Integer.valueOf(Integer.parseInt(f6)))).intValue();
        } catch (NumberFormatException unused) {
            return ((Integer) c4425y.a(null)).intValue();
        }
    }

    public final double L(String str, C4425y c4425y) {
        if (TextUtils.isEmpty(str)) {
            return ((Double) c4425y.a(null)).doubleValue();
        }
        String f6 = this.f52612e.f(str, c4425y.f52886a);
        if (TextUtils.isEmpty(f6)) {
            return ((Double) c4425y.a(null)).doubleValue();
        }
        try {
            return ((Double) c4425y.a(Double.valueOf(Double.parseDouble(f6)))).doubleValue();
        } catch (NumberFormatException unused) {
            return ((Double) c4425y.a(null)).doubleValue();
        }
    }

    public final boolean M(String str, C4425y c4425y) {
        if (TextUtils.isEmpty(str)) {
            return ((Boolean) c4425y.a(null)).booleanValue();
        }
        String f6 = this.f52612e.f(str, c4425y.f52886a);
        return TextUtils.isEmpty(f6) ? ((Boolean) c4425y.a(null)).booleanValue() : ((Boolean) c4425y.a(Boolean.valueOf("1".equals(f6)))).booleanValue();
    }

    public final Bundle N() {
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        try {
            Context context = c4390i0.f52668b;
            Context context2 = c4390i0.f52668b;
            S s6 = c4390i0.f52673g;
            if (context.getPackageManager() == null) {
                C4390i0.m(s6);
                s6.f52428g.b("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo applicationInfo = Wrappers.packageManager(context2).getApplicationInfo(context2.getPackageName(), 128);
            if (applicationInfo != null) {
                return applicationInfo.metaData;
            }
            C4390i0.m(s6);
            s6.f52428g.b("Failed to load metadata: ApplicationInfo is null");
            return null;
        } catch (PackageManager.NameNotFoundException e10) {
            S s10 = c4390i0.f52673g;
            C4390i0.m(s10);
            s10.f52428g.c(e10, "Failed to load metadata: Package name not found");
            return null;
        }
    }

    public final Boolean O(String str) {
        Preconditions.checkNotEmpty(str);
        Bundle N4 = N();
        if (N4 != null) {
            if (N4.containsKey(str)) {
                return Boolean.valueOf(N4.getBoolean(str));
            }
            return null;
        }
        S s6 = ((C4390i0) this.f50144b).f52673g;
        C4390i0.m(s6);
        s6.f52428g.b("Failed to load metadata: Metadata bundle is null");
        return null;
    }

    public final boolean P() {
        ((C4390i0) this.f50144b).getClass();
        Boolean O6 = O("firebase_analytics_collection_deactivated");
        return O6 != null && O6.booleanValue();
    }

    public final boolean Q() {
        Boolean O6 = O("google_analytics_automatic_screen_reporting_enabled");
        return O6 == null || O6.booleanValue();
    }

    public final EnumC4411q0 R(String str, boolean z5) {
        Object obj;
        Preconditions.checkNotEmpty(str);
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        Bundle N4 = N();
        if (N4 == null) {
            S s6 = c4390i0.f52673g;
            C4390i0.m(s6);
            s6.f52428g.b("Failed to load metadata: Metadata bundle is null");
            obj = null;
        } else {
            obj = N4.get(str);
        }
        EnumC4411q0 enumC4411q0 = EnumC4411q0.UNINITIALIZED;
        if (obj == null) {
            return enumC4411q0;
        }
        if (Boolean.TRUE.equals(obj)) {
            return EnumC4411q0.GRANTED;
        }
        if (Boolean.FALSE.equals(obj)) {
            return EnumC4411q0.DENIED;
        }
        if (z5 && "eu_consent_policy".equals(obj)) {
            return EnumC4411q0.POLICY;
        }
        S s10 = c4390i0.f52673g;
        C4390i0.m(s10);
        s10.f52431j.c(str, "Invalid manifest metadata for");
        return enumC4411q0;
    }
}
