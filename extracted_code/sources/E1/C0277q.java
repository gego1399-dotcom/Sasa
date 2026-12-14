package E1;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;

/* renamed from: E1.q, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0277q {

    /* renamed from: a, reason: collision with root package name */
    public final Bundle f3718a;

    /* renamed from: b, reason: collision with root package name */
    public IconCompat f3719b;

    /* renamed from: c, reason: collision with root package name */
    public final c0[] f3720c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f3721d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f3722e;

    /* renamed from: f, reason: collision with root package name */
    public final int f3723f;

    /* renamed from: g, reason: collision with root package name */
    public final CharSequence f3724g;

    /* renamed from: h, reason: collision with root package name */
    public final PendingIntent f3725h;

    public C0277q(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, c0[] c0VarArr, boolean z5, boolean z6) {
        this.f3722e = true;
        this.f3719b = iconCompat;
        if (iconCompat != null) {
            int i10 = iconCompat.f21159a;
            if ((i10 == -1 ? com.bumptech.glide.c.B(iconCompat.f21160b) : i10) == 2) {
                this.f3723f = iconCompat.d();
            }
        }
        this.f3724g = C0280u.c(charSequence);
        this.f3725h = pendingIntent;
        this.f3718a = bundle == null ? new Bundle() : bundle;
        this.f3720c = c0VarArr;
        this.f3721d = z5;
        this.f3722e = z6;
    }

    public final IconCompat a() {
        int i10;
        if (this.f3719b == null && (i10 = this.f3723f) != 0) {
            this.f3719b = IconCompat.c(null, "", i10);
        }
        return this.f3719b;
    }
}
