package O1;

import android.net.Uri;
import com.adjust.sdk.Constants;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final Uri f11037a;

    /* renamed from: b, reason: collision with root package name */
    public final int f11038b;

    /* renamed from: c, reason: collision with root package name */
    public final int f11039c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f11040d;

    /* renamed from: e, reason: collision with root package name */
    public final String f11041e;

    /* renamed from: f, reason: collision with root package name */
    public final int f11042f;

    public k(Uri uri, int i10, int i11, boolean z5, String str, int i12) {
        uri.getClass();
        this.f11037a = uri;
        this.f11038b = i10;
        this.f11039c = i11;
        this.f11040d = z5;
        this.f11041e = str;
        this.f11042f = i12;
    }

    public k(String str, String str2) {
        this.f11037a = new Uri.Builder().scheme("systemfont").authority(str).build();
        this.f11038b = 0;
        this.f11039c = Constants.MINIMAL_ERROR_STATUS_CODE;
        this.f11040d = false;
        this.f11041e = str2;
        this.f11042f = 0;
    }
}
