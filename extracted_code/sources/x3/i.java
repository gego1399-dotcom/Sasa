package X3;

import Re.j;
import V3.W;
import android.net.Uri;
import android.os.Bundle;
import com.huawei.hms.android.SystemUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class i extends W {

    /* renamed from: r, reason: collision with root package name */
    public static final i f18266r = new i(false, 0);

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f18267q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(boolean z5, int i10) {
        super(z5);
        this.f18267q = i10;
    }

    @Override // V3.W
    public final Object a(Bundle bundle, String key) {
        switch (this.f18267q) {
            case 0:
                Intrinsics.d(bundle, "bundle");
                Intrinsics.d(key, "key");
                return null;
            case 1:
                Object n = j.n(bundle, "bundle", key, "key", key);
                if (n instanceof Boolean) {
                    return (Boolean) n;
                }
                return null;
            case 2:
                Object n3 = j.n(bundle, "bundle", key, "key", key);
                if (n3 instanceof Double) {
                    return (Double) n3;
                }
                return null;
            case 3:
                Object n10 = j.n(bundle, "bundle", key, "key", key);
                Intrinsics.b(n10, "null cannot be cast to non-null type kotlin.Double");
                return (Double) n10;
            case 4:
                Object n11 = j.n(bundle, "bundle", key, "key", key);
                if (n11 instanceof Float) {
                    return (Float) n11;
                }
                return null;
            case 5:
                Object n12 = j.n(bundle, "bundle", key, "key", key);
                if (n12 instanceof Integer) {
                    return (Integer) n12;
                }
                return null;
            case 6:
                Object n13 = j.n(bundle, "bundle", key, "key", key);
                if (n13 instanceof Long) {
                    return (Long) n13;
                }
                return null;
            default:
                Intrinsics.d(bundle, "bundle");
                Intrinsics.d(key, "key");
                String string = bundle.getString(key);
                return string == null ? "null" : string;
        }
    }

    @Override // V3.W
    public final String b() {
        switch (this.f18267q) {
            case 0:
                return SystemUtils.UNKNOWN;
            case 1:
                return "boolean_nullable";
            case 2:
                return "double_nullable";
            case 3:
                return "double";
            case 4:
                return "float_nullable";
            case 5:
                return "integer_nullable";
            case 6:
                return "long_nullable";
            default:
                return "string_non_nullable";
        }
    }

    @Override // V3.W
    public final Object d(String str) {
        switch (this.f18267q) {
            case 0:
                return "null";
            case 1:
                if (Intrinsics.areEqual(str, "null")) {
                    return null;
                }
                return (Boolean) W.f16634k.d(str);
            case 2:
                if (Intrinsics.areEqual(str, "null")) {
                    return null;
                }
                return Double.valueOf(Double.parseDouble(str));
            case 3:
                return Double.valueOf(Double.parseDouble(str));
            case 4:
                if (Intrinsics.areEqual(str, "null")) {
                    return null;
                }
                return Float.valueOf(Float.parseFloat(str));
            case 5:
                if (Intrinsics.areEqual(str, "null")) {
                    return null;
                }
                return (Integer) W.f16625b.d(str);
            case 6:
                if (Intrinsics.areEqual(str, "null")) {
                    return null;
                }
                return (Long) W.f16628e.d(str);
            default:
                return str;
        }
    }

    @Override // V3.W
    public final void e(String key, Bundle bundle, Object obj) {
        switch (this.f18267q) {
            case 0:
                Intrinsics.d(key, "key");
                Intrinsics.d((String) obj, "value");
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                Intrinsics.d(key, "key");
                if (bool != null) {
                    W.f16634k.e(key, bundle, bool);
                    break;
                } else {
                    bundle.putSerializable(key, null);
                    break;
                }
            case 2:
                Double d7 = (Double) obj;
                Intrinsics.d(key, "key");
                if (d7 != null) {
                    bundle.putDouble(key, d7.doubleValue());
                    break;
                } else {
                    bundle.putSerializable(key, null);
                    break;
                }
            case 3:
                double doubleValue = ((Number) obj).doubleValue();
                Intrinsics.d(key, "key");
                bundle.putDouble(key, doubleValue);
                break;
            case 4:
                Float f6 = (Float) obj;
                Intrinsics.d(key, "key");
                if (f6 != null) {
                    W.f16631h.e(key, bundle, f6);
                    break;
                } else {
                    bundle.putSerializable(key, null);
                    break;
                }
            case 5:
                Integer num = (Integer) obj;
                Intrinsics.d(key, "key");
                if (num != null) {
                    W.f16625b.e(key, bundle, num);
                    break;
                } else {
                    bundle.putSerializable(key, null);
                    break;
                }
            case 6:
                Long l10 = (Long) obj;
                Intrinsics.d(key, "key");
                if (l10 != null) {
                    W.f16628e.e(key, bundle, l10);
                    break;
                } else {
                    bundle.putSerializable(key, null);
                    break;
                }
            default:
                String value = (String) obj;
                Intrinsics.d(key, "key");
                Intrinsics.d(value, "value");
                bundle.putString(key, value);
                break;
        }
    }

    @Override // V3.W
    public String f(Object obj) {
        switch (this.f18267q) {
            case 7:
                String value = (String) obj;
                Intrinsics.d(value, "value");
                String encode = Uri.encode(value);
                Intrinsics.c(encode, "encode(value)");
                return encode;
            default:
                return super.f(obj);
        }
    }
}
