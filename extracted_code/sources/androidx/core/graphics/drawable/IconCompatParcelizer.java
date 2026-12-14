package androidx.core.graphics.drawable;

import A4.a;
import A4.b;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import java.nio.charset.Charset;

/* loaded from: classes3.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(a aVar) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f21159a = aVar.f(iconCompat.f21159a, 1);
        byte[] bArr = iconCompat.f21161c;
        if (aVar.e(2)) {
            Parcel parcel = ((b) aVar).f634e;
            int readInt = parcel.readInt();
            if (readInt < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[readInt];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.f21161c = bArr;
        iconCompat.f21162d = aVar.g(iconCompat.f21162d, 3);
        iconCompat.f21163e = aVar.f(iconCompat.f21163e, 4);
        iconCompat.f21164f = aVar.f(iconCompat.f21164f, 5);
        iconCompat.f21165g = (ColorStateList) aVar.g(iconCompat.f21165g, 6);
        String str = iconCompat.f21167i;
        if (aVar.e(7)) {
            str = ((b) aVar).f634e.readString();
        }
        iconCompat.f21167i = str;
        String str2 = iconCompat.f21168j;
        if (aVar.e(8)) {
            str2 = ((b) aVar).f634e.readString();
        }
        iconCompat.f21168j = str2;
        iconCompat.f21166h = PorterDuff.Mode.valueOf(iconCompat.f21167i);
        switch (iconCompat.f21159a) {
            case -1:
                Parcelable parcelable = iconCompat.f21162d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.f21160b = parcelable;
                return iconCompat;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.f21162d;
                if (parcelable2 != null) {
                    iconCompat.f21160b = parcelable2;
                    return iconCompat;
                }
                byte[] bArr3 = iconCompat.f21161c;
                iconCompat.f21160b = bArr3;
                iconCompat.f21159a = 3;
                iconCompat.f21163e = 0;
                iconCompat.f21164f = bArr3.length;
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str3 = new String(iconCompat.f21161c, Charset.forName("UTF-16"));
                iconCompat.f21160b = str3;
                if (iconCompat.f21159a == 2 && iconCompat.f21168j == null) {
                    iconCompat.f21168j = str3.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.f21160b = iconCompat.f21161c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, a aVar) {
        aVar.getClass();
        iconCompat.f21167i = iconCompat.f21166h.name();
        switch (iconCompat.f21159a) {
            case -1:
                iconCompat.f21162d = (Parcelable) iconCompat.f21160b;
                break;
            case 1:
            case 5:
                iconCompat.f21162d = (Parcelable) iconCompat.f21160b;
                break;
            case 2:
                iconCompat.f21161c = ((String) iconCompat.f21160b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.f21161c = (byte[]) iconCompat.f21160b;
                break;
            case 4:
            case 6:
                iconCompat.f21161c = iconCompat.f21160b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i10 = iconCompat.f21159a;
        if (-1 != i10) {
            aVar.j(i10, 1);
        }
        byte[] bArr = iconCompat.f21161c;
        if (bArr != null) {
            aVar.i(2);
            Parcel parcel = ((b) aVar).f634e;
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.f21162d;
        if (parcelable != null) {
            aVar.i(3);
            ((b) aVar).f634e.writeParcelable(parcelable, 0);
        }
        int i11 = iconCompat.f21163e;
        if (i11 != 0) {
            aVar.j(i11, 4);
        }
        int i12 = iconCompat.f21164f;
        if (i12 != 0) {
            aVar.j(i12, 5);
        }
        ColorStateList colorStateList = iconCompat.f21165g;
        if (colorStateList != null) {
            aVar.i(6);
            ((b) aVar).f634e.writeParcelable(colorStateList, 0);
        }
        String str = iconCompat.f21167i;
        if (str != null) {
            aVar.i(7);
            ((b) aVar).f634e.writeString(str);
        }
        String str2 = iconCompat.f21168j;
        if (str2 != null) {
            aVar.i(8);
            ((b) aVar).f634e.writeString(str2);
        }
    }
}
