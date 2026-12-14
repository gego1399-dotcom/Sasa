package nc;

import android.content.pm.PackageManager;
import android.util.Pair;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.measurement.internal.zzr;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Locale;

/* renamed from: nc.l1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4400l1 extends y1 {

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f52734e;

    /* renamed from: f, reason: collision with root package name */
    public final I2.w0 f52735f;

    /* renamed from: g, reason: collision with root package name */
    public final I2.w0 f52736g;

    /* renamed from: h, reason: collision with root package name */
    public final I2.w0 f52737h;

    /* renamed from: i, reason: collision with root package name */
    public final I2.w0 f52738i;

    /* renamed from: j, reason: collision with root package name */
    public final I2.w0 f52739j;

    /* renamed from: k, reason: collision with root package name */
    public final I2.w0 f52740k;

    public C4400l1(E1 e12) {
        super(e12);
        this.f52734e = new HashMap();
        Z z5 = ((C4390i0) this.f50144b).f52672f;
        C4390i0.k(z5);
        this.f52735f = new I2.w0(z5, "last_delete_stale", 0L);
        Z z6 = ((C4390i0) this.f50144b).f52672f;
        C4390i0.k(z6);
        this.f52736g = new I2.w0(z6, "last_delete_stale_batch", 0L);
        Z z10 = ((C4390i0) this.f50144b).f52672f;
        C4390i0.k(z10);
        this.f52737h = new I2.w0(z10, "backoff", 0L);
        Z z11 = ((C4390i0) this.f50144b).f52672f;
        C4390i0.k(z11);
        this.f52738i = new I2.w0(z11, "last_upload", 0L);
        Z z12 = ((C4390i0) this.f50144b).f52672f;
        C4390i0.k(z12);
        this.f52739j = new I2.w0(z12, "last_upload_attempt", 0L);
        Z z13 = ((C4390i0) this.f50144b).f52672f;
        C4390i0.k(z13);
        this.f52740k = new I2.w0(z13, "midnight_offset", 0L);
    }

    @Override // nc.y1
    public final void E() {
    }

    public final Pair F(zzr zzrVar, C4416t0 c4416t0) {
        String str = zzrVar.f30851a;
        Preconditions.checkNotEmpty(str);
        return (c4416t0.i(EnumC4414s0.AD_STORAGE) && zzrVar.n) ? G(str) : new Pair("", Boolean.FALSE);
    }

    public final Pair G(String str) {
        C4397k1 c4397k1;
        AdvertisingIdClient.Info info;
        B();
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        Clock clock = c4390i0.f52678l;
        C4380f c4380f = c4390i0.f52671e;
        long elapsedRealtime = clock.elapsedRealtime();
        HashMap hashMap = this.f52734e;
        C4397k1 c4397k12 = (C4397k1) hashMap.get(str);
        if (c4397k12 != null && elapsedRealtime < c4397k12.f52724c) {
            return new Pair(c4397k12.f52722a, Boolean.valueOf(c4397k12.f52723b));
        }
        AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(true);
        long J10 = c4380f.J(str, AbstractC4427z.f52947b) + elapsedRealtime;
        try {
            try {
                info = AdvertisingIdClient.getAdvertisingIdInfo(c4390i0.f52668b);
            } catch (PackageManager.NameNotFoundException unused) {
                if (c4397k12 != null && elapsedRealtime < c4397k12.f52724c + c4380f.J(str, AbstractC4427z.f52949c)) {
                    return new Pair(c4397k12.f52722a, Boolean.valueOf(c4397k12.f52723b));
                }
                info = null;
            }
        } catch (Exception e10) {
            S s6 = c4390i0.f52673g;
            C4390i0.m(s6);
            s6.n.c(e10, "Unable to get advertising id");
            c4397k1 = new C4397k1("", J10, false);
        }
        if (info == null) {
            return new Pair("00000000-0000-0000-0000-000000000000", Boolean.FALSE);
        }
        String id2 = info.getId();
        c4397k1 = id2 != null ? new C4397k1(id2, J10, info.isLimitAdTrackingEnabled()) : new C4397k1("", J10, info.isLimitAdTrackingEnabled());
        hashMap.put(str, c4397k1);
        AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(false);
        return new Pair(c4397k1.f52722a, Boolean.valueOf(c4397k1.f52723b));
    }

    public final String H(zzr zzrVar, C4416t0 c4416t0) {
        String str = zzrVar.f30851a;
        Preconditions.checkNotEmpty(str);
        if (!c4416t0.i(EnumC4414s0.AD_STORAGE) || !zzrVar.n) {
            return "";
        }
        B();
        String str2 = (String) G(str).first;
        MessageDigest U10 = K1.U();
        if (U10 == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, U10.digest(str2.getBytes())));
    }
}
