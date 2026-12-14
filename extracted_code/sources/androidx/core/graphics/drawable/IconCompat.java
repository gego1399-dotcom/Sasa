package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import com.bumptech.glide.c;
import com.huawei.hms.flutter.map.constants.Param;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* loaded from: classes3.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* renamed from: k, reason: collision with root package name */
    public static final PorterDuff.Mode f21158k = PorterDuff.Mode.SRC_IN;

    /* renamed from: a, reason: collision with root package name */
    public int f21159a;

    /* renamed from: b, reason: collision with root package name */
    public Object f21160b;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f21161c;

    /* renamed from: d, reason: collision with root package name */
    public Parcelable f21162d;

    /* renamed from: e, reason: collision with root package name */
    public int f21163e;

    /* renamed from: f, reason: collision with root package name */
    public int f21164f;

    /* renamed from: g, reason: collision with root package name */
    public ColorStateList f21165g;

    /* renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f21166h;

    /* renamed from: i, reason: collision with root package name */
    public String f21167i;

    /* renamed from: j, reason: collision with root package name */
    public String f21168j;

    public IconCompat() {
        this.f21159a = -1;
        this.f21161c = null;
        this.f21162d = null;
        this.f21163e = 0;
        this.f21164f = 0;
        this.f21165g = null;
        this.f21166h = f21158k;
        this.f21167i = null;
    }

    public static IconCompat a(Bundle bundle) {
        int i10 = bundle.getInt("type");
        IconCompat iconCompat = new IconCompat(i10);
        iconCompat.f21163e = bundle.getInt("int1");
        iconCompat.f21164f = bundle.getInt("int2");
        iconCompat.f21168j = bundle.getString("string1");
        if (bundle.containsKey("tint_list")) {
            iconCompat.f21165g = (ColorStateList) bundle.getParcelable("tint_list");
        }
        if (bundle.containsKey("tint_mode")) {
            iconCompat.f21166h = PorterDuff.Mode.valueOf(bundle.getString("tint_mode"));
        }
        switch (i10) {
            case -1:
            case 1:
            case 5:
                iconCompat.f21160b = bundle.getParcelable("obj");
                return iconCompat;
            case 0:
            default:
                Log.w("IconCompat", "Unknown type " + i10);
                return null;
            case 2:
            case 4:
            case 6:
                iconCompat.f21160b = bundle.getString("obj");
                return iconCompat;
            case 3:
                iconCompat.f21160b = bundle.getByteArray("obj");
                return iconCompat;
        }
    }

    public static IconCompat b(Icon icon) {
        icon.getClass();
        int B10 = c.B(icon);
        if (B10 == 2) {
            return c(null, c.A(icon), c.z(icon));
        }
        if (B10 == 4) {
            Uri C9 = c.C(icon);
            C9.getClass();
            String uri = C9.toString();
            uri.getClass();
            IconCompat iconCompat = new IconCompat(4);
            iconCompat.f21160b = uri;
            return iconCompat;
        }
        if (B10 != 6) {
            IconCompat iconCompat2 = new IconCompat(-1);
            iconCompat2.f21160b = icon;
            return iconCompat2;
        }
        Uri C10 = c.C(icon);
        C10.getClass();
        String uri2 = C10.toString();
        uri2.getClass();
        IconCompat iconCompat3 = new IconCompat(6);
        iconCompat3.f21160b = uri2;
        return iconCompat3;
    }

    public static IconCompat c(Resources resources, String str, int i10) {
        str.getClass();
        if (i10 == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.f21163e = i10;
        if (resources != null) {
            try {
                iconCompat.f21160b = resources.getResourceName(i10);
            } catch (Resources.NotFoundException unused) {
                throw new IllegalArgumentException("Icon resource cannot be found");
            }
        } else {
            iconCompat.f21160b = str;
        }
        iconCompat.f21168j = str;
        return iconCompat;
    }

    public final int d() {
        int i10 = this.f21159a;
        if (i10 == -1) {
            return c.z(this.f21160b);
        }
        if (i10 == 2) {
            return this.f21163e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    public final Uri e() {
        int i10 = this.f21159a;
        if (i10 == -1) {
            return c.C(this.f21160b);
        }
        if (i10 == 4 || i10 == 6) {
            return Uri.parse((String) this.f21160b);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.drawable.Icon f(android.content.Context r5) {
        /*
            Method dump skipped, instructions count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.drawable.IconCompat.f(android.content.Context):android.graphics.drawable.Icon");
    }

    public final String toString() {
        String str;
        if (this.f21159a == -1) {
            return String.valueOf(this.f21160b);
        }
        StringBuilder sb2 = new StringBuilder("Icon(typ=");
        switch (this.f21159a) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case 5:
                str = "BITMAP_MASKABLE";
                break;
            case 6:
                str = "URI_MASKABLE";
                break;
            default:
                str = GrsBaseInfo.CountryCodeSource.UNKNOWN;
                break;
        }
        sb2.append(str);
        switch (this.f21159a) {
            case 1:
            case 5:
                sb2.append(" size=");
                sb2.append(((Bitmap) this.f21160b).getWidth());
                sb2.append(Param.f34045X);
                sb2.append(((Bitmap) this.f21160b).getHeight());
                break;
            case 2:
                sb2.append(" pkg=");
                sb2.append(this.f21168j);
                sb2.append(" id=");
                sb2.append(String.format("0x%08x", Integer.valueOf(d())));
                break;
            case 3:
                sb2.append(" len=");
                sb2.append(this.f21163e);
                if (this.f21164f != 0) {
                    sb2.append(" off=");
                    sb2.append(this.f21164f);
                    break;
                }
                break;
            case 4:
            case 6:
                sb2.append(" uri=");
                sb2.append(this.f21160b);
                break;
        }
        if (this.f21165g != null) {
            sb2.append(" tint=");
            sb2.append(this.f21165g);
        }
        if (this.f21166h != f21158k) {
            sb2.append(" mode=");
            sb2.append(this.f21166h);
        }
        sb2.append(")");
        return sb2.toString();
    }

    public IconCompat(int i10) {
        this.f21161c = null;
        this.f21162d = null;
        this.f21163e = 0;
        this.f21164f = 0;
        this.f21165g = null;
        this.f21166h = f21158k;
        this.f21167i = null;
        this.f21159a = i10;
    }
}
