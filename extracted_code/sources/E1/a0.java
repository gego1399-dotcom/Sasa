package E1;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.core.graphics.drawable.IconCompat;
import com.huawei.hms.flutter.map.constants.Param;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    public CharSequence f3669a;

    /* renamed from: b, reason: collision with root package name */
    public IconCompat f3670b;

    /* renamed from: c, reason: collision with root package name */
    public String f3671c;

    /* renamed from: d, reason: collision with root package name */
    public String f3672d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f3673e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f3674f;

    public static a0 a(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("icon");
        CharSequence charSequence = bundle.getCharSequence("name");
        IconCompat a2 = bundle2 != null ? IconCompat.a(bundle2) : null;
        String string = bundle.getString(Param.URI);
        String string2 = bundle.getString("key");
        boolean z5 = bundle.getBoolean("isBot");
        boolean z6 = bundle.getBoolean("isImportant");
        a0 a0Var = new a0();
        a0Var.f3669a = charSequence;
        a0Var.f3670b = a2;
        a0Var.f3671c = string;
        a0Var.f3672d = string2;
        a0Var.f3673e = z5;
        a0Var.f3674f = z6;
        return a0Var;
    }

    public final Bundle b() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        bundle2.putCharSequence("name", this.f3669a);
        IconCompat iconCompat = this.f3670b;
        if (iconCompat != null) {
            iconCompat.getClass();
            bundle = new Bundle();
            switch (iconCompat.f21159a) {
                case -1:
                    bundle.putParcelable("obj", (Parcelable) iconCompat.f21160b);
                    break;
                case 0:
                default:
                    throw new IllegalArgumentException("Invalid icon");
                case 1:
                case 5:
                    bundle.putParcelable("obj", (Bitmap) iconCompat.f21160b);
                    break;
                case 2:
                case 4:
                case 6:
                    bundle.putString("obj", (String) iconCompat.f21160b);
                    break;
                case 3:
                    bundle.putByteArray("obj", (byte[]) iconCompat.f21160b);
                    break;
            }
            bundle.putInt("type", iconCompat.f21159a);
            bundle.putInt("int1", iconCompat.f21163e);
            bundle.putInt("int2", iconCompat.f21164f);
            bundle.putString("string1", iconCompat.f21168j);
            ColorStateList colorStateList = iconCompat.f21165g;
            if (colorStateList != null) {
                bundle.putParcelable("tint_list", colorStateList);
            }
            PorterDuff.Mode mode = iconCompat.f21166h;
            if (mode != IconCompat.f21158k) {
                bundle.putString("tint_mode", mode.name());
            }
        } else {
            bundle = null;
        }
        bundle2.putBundle("icon", bundle);
        bundle2.putString(Param.URI, this.f3671c);
        bundle2.putString("key", this.f3672d);
        bundle2.putBoolean("isBot", this.f3673e);
        bundle2.putBoolean("isImportant", this.f3674f);
        return bundle2;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        String str = this.f3672d;
        String str2 = a0Var.f3672d;
        return (str == null && str2 == null) ? Objects.equals(Objects.toString(this.f3669a), Objects.toString(a0Var.f3669a)) && Objects.equals(this.f3671c, a0Var.f3671c) && Boolean.valueOf(this.f3673e).equals(Boolean.valueOf(a0Var.f3673e)) && Boolean.valueOf(this.f3674f).equals(Boolean.valueOf(a0Var.f3674f)) : Objects.equals(str, str2);
    }

    public final int hashCode() {
        String str = this.f3672d;
        return str != null ? str.hashCode() : Objects.hash(this.f3669a, this.f3671c, Boolean.valueOf(this.f3673e), Boolean.valueOf(this.f3674f));
    }
}
