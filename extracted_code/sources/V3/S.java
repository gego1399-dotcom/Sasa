package V3;

import android.net.Uri;
import android.os.Bundle;
import com.adjust.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class S extends W {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f16621q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ S(boolean z5, int i10) {
        super(z5);
        this.f16621q = i10;
    }

    @Override // V3.W
    public final Object a(Bundle bundle, String str) {
        switch (this.f16621q) {
            case 0:
                return (Boolean) Re.j.n(bundle, "bundle", str, "key", str);
            case 1:
                Object n = Re.j.n(bundle, "bundle", str, "key", str);
                Intrinsics.b(n, "null cannot be cast to non-null type kotlin.Float");
                return (Float) n;
            case 2:
                Object n3 = Re.j.n(bundle, "bundle", str, "key", str);
                Intrinsics.b(n3, "null cannot be cast to non-null type kotlin.Int");
                return (Integer) n3;
            case 3:
                Object n10 = Re.j.n(bundle, "bundle", str, "key", str);
                Intrinsics.b(n10, "null cannot be cast to non-null type kotlin.Long");
                return (Long) n10;
            default:
                return (String) Re.j.n(bundle, "bundle", str, "key", str);
        }
    }

    @Override // V3.W
    public final String b() {
        switch (this.f16621q) {
            case 0:
                return "boolean";
            case 1:
                return "float";
            case 2:
                return "integer";
            case 3:
                return Constants.LONG;
            default:
                return "string";
        }
    }

    @Override // V3.W
    public final Object d(String str) {
        boolean z5;
        int parseInt;
        String str2;
        long parseLong;
        switch (this.f16621q) {
            case 0:
                if (Intrinsics.areEqual(str, "true")) {
                    z5 = true;
                } else {
                    if (!Intrinsics.areEqual(str, "false")) {
                        throw new IllegalArgumentException("A boolean NavType only accepts \"true\" or \"false\" values.");
                    }
                    z5 = false;
                }
                return Boolean.valueOf(z5);
            case 1:
                return Float.valueOf(Float.parseFloat(str));
            case 2:
                if (kotlin.text.p.m1(str, "0x", false)) {
                    String substring = str.substring(2);
                    Intrinsics.c(substring, "substring(...)");
                    androidx.room.I.P(16);
                    parseInt = Integer.parseInt(substring, 16);
                } else {
                    parseInt = Integer.parseInt(str);
                }
                return Integer.valueOf(parseInt);
            case 3:
                if (kotlin.text.p.d1(str, "L", false)) {
                    str2 = str.substring(0, str.length() - 1);
                    Intrinsics.c(str2, "substring(...)");
                } else {
                    str2 = str;
                }
                if (kotlin.text.p.m1(str, "0x", false)) {
                    String substring2 = str2.substring(2);
                    Intrinsics.c(substring2, "substring(...)");
                    androidx.room.I.P(16);
                    parseLong = Long.parseLong(substring2, 16);
                } else {
                    parseLong = Long.parseLong(str2);
                }
                return Long.valueOf(parseLong);
            default:
                if (Intrinsics.areEqual(str, "null")) {
                    return null;
                }
                return str;
        }
    }

    @Override // V3.W
    public final void e(String key, Bundle bundle, Object obj) {
        switch (this.f16621q) {
            case 0:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                Intrinsics.d(key, "key");
                bundle.putBoolean(key, booleanValue);
                break;
            case 1:
                float floatValue = ((Number) obj).floatValue();
                Intrinsics.d(key, "key");
                bundle.putFloat(key, floatValue);
                break;
            case 2:
                int intValue = ((Number) obj).intValue();
                Intrinsics.d(key, "key");
                bundle.putInt(key, intValue);
                break;
            case 3:
                long longValue = ((Number) obj).longValue();
                Intrinsics.d(key, "key");
                bundle.putLong(key, longValue);
                break;
            default:
                Intrinsics.d(key, "key");
                bundle.putString(key, (String) obj);
                break;
        }
    }

    @Override // V3.W
    public String f(Object obj) {
        switch (this.f16621q) {
            case 4:
                String str = (String) obj;
                String encode = str != null ? Uri.encode(str) : null;
                return encode == null ? "null" : encode;
            default:
                return super.f(obj);
        }
    }
}
