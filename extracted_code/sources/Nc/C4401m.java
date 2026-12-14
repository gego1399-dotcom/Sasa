package nc;

import android.os.Bundle;
import com.huawei.hms.framework.common.ContainerUtils;
import java.util.EnumMap;
import java.util.Objects;

/* renamed from: nc.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4401m {

    /* renamed from: f, reason: collision with root package name */
    public static final C4401m f52741f = new C4401m((Boolean) null, 100, (Boolean) null, (String) null);

    /* renamed from: a, reason: collision with root package name */
    public final int f52742a;

    /* renamed from: b, reason: collision with root package name */
    public final String f52743b;

    /* renamed from: c, reason: collision with root package name */
    public final Boolean f52744c;

    /* renamed from: d, reason: collision with root package name */
    public final String f52745d;

    /* renamed from: e, reason: collision with root package name */
    public final EnumMap f52746e;

    public C4401m(Boolean bool, int i10, Boolean bool2, String str) {
        EnumMap enumMap = new EnumMap(EnumC4414s0.class);
        this.f52746e = enumMap;
        enumMap.put((EnumMap) EnumC4414s0.AD_USER_DATA, (EnumC4414s0) (bool == null ? EnumC4411q0.UNINITIALIZED : bool.booleanValue() ? EnumC4411q0.GRANTED : EnumC4411q0.DENIED));
        this.f52742a = i10;
        this.f52743b = d();
        this.f52744c = bool2;
        this.f52745d = str;
    }

    public static C4401m b(String str) {
        if (str == null || str.length() <= 0) {
            return f52741f;
        }
        String[] split = str.split(":");
        int parseInt = Integer.parseInt(split[0]);
        EnumMap enumMap = new EnumMap(EnumC4414s0.class);
        EnumC4414s0[] enumC4414s0Arr = EnumC4412r0.DMA.f52802a;
        int length = enumC4414s0Arr.length;
        int i10 = 1;
        int i11 = 0;
        while (i11 < length) {
            enumMap.put((EnumMap) enumC4414s0Arr[i11], (EnumC4414s0) C4416t0.e(split[i10].charAt(0)));
            i11++;
            i10++;
        }
        return new C4401m(enumMap, parseInt, (Boolean) null, (String) null);
    }

    public static C4401m c(int i10, Bundle bundle) {
        if (bundle == null) {
            return new C4401m((Boolean) null, i10, (Boolean) null, (String) null);
        }
        EnumMap enumMap = new EnumMap(EnumC4414s0.class);
        for (EnumC4414s0 enumC4414s0 : EnumC4412r0.DMA.f52802a) {
            enumMap.put((EnumMap) enumC4414s0, (EnumC4414s0) C4416t0.d(bundle.getString(enumC4414s0.f52819a)));
        }
        return new C4401m(enumMap, i10, bundle.containsKey("is_dma_region") ? Boolean.valueOf(bundle.getString("is_dma_region")) : null, bundle.getString("cps_display_str"));
    }

    public final EnumC4411q0 a() {
        EnumC4411q0 enumC4411q0 = (EnumC4411q0) this.f52746e.get(EnumC4414s0.AD_USER_DATA);
        return enumC4411q0 == null ? EnumC4411q0.UNINITIALIZED : enumC4411q0;
    }

    public final String d() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f52742a);
        for (EnumC4414s0 enumC4414s0 : EnumC4412r0.DMA.f52802a) {
            sb2.append(":");
            sb2.append(C4416t0.h((EnumC4411q0) this.f52746e.get(enumC4414s0)));
        }
        return sb2.toString();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C4401m)) {
            return false;
        }
        C4401m c4401m = (C4401m) obj;
        if (this.f52743b.equalsIgnoreCase(c4401m.f52743b) && Objects.equals(this.f52744c, c4401m.f52744c)) {
            return Objects.equals(this.f52745d, c4401m.f52745d);
        }
        return false;
    }

    public final int hashCode() {
        Boolean bool = this.f52744c;
        int i10 = bool == null ? 3 : true != bool.booleanValue() ? 13 : 7;
        String str = this.f52745d;
        return ((str == null ? 17 : str.hashCode()) * 137) + this.f52743b.hashCode() + (i10 * 29);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("source=");
        sb2.append(C4416t0.a(this.f52742a));
        for (EnumC4414s0 enumC4414s0 : EnumC4412r0.DMA.f52802a) {
            sb2.append(",");
            sb2.append(enumC4414s0.f52819a);
            sb2.append(ContainerUtils.KEY_VALUE_DELIMITER);
            EnumC4411q0 enumC4411q0 = (EnumC4411q0) this.f52746e.get(enumC4414s0);
            if (enumC4411q0 == null) {
                sb2.append("uninitialized");
            } else {
                int ordinal = enumC4411q0.ordinal();
                if (ordinal == 0) {
                    sb2.append("uninitialized");
                } else if (ordinal == 1) {
                    sb2.append("eu_consent_policy");
                } else if (ordinal == 2) {
                    sb2.append("denied");
                } else if (ordinal == 3) {
                    sb2.append("granted");
                }
            }
        }
        Boolean bool = this.f52744c;
        if (bool != null) {
            sb2.append(",isDmaRegion=");
            sb2.append(bool);
        }
        String str = this.f52745d;
        if (str != null) {
            sb2.append(",cpsDisplayStr=");
            sb2.append(str);
        }
        return sb2.toString();
    }

    public C4401m(EnumMap enumMap, int i10, Boolean bool, String str) {
        EnumMap enumMap2 = new EnumMap(EnumC4414s0.class);
        this.f52746e = enumMap2;
        enumMap2.putAll(enumMap);
        this.f52742a = i10;
        this.f52743b = d();
        this.f52744c = bool;
        this.f52745d = str;
    }
}
