package E1;

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.core.graphics.drawable.IconCompat;
import com.huawei.hms.flutter.map.constants.Param;
import io.sentry.protocol.User;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class M extends N {

    /* renamed from: d, reason: collision with root package name */
    public boolean f3645d;

    /* renamed from: f, reason: collision with root package name */
    public IconCompat f3647f;

    /* renamed from: g, reason: collision with root package name */
    public IconCompat f3648g;

    /* renamed from: h, reason: collision with root package name */
    public IconCompat f3649h;

    /* renamed from: a, reason: collision with root package name */
    public ArrayList f3642a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public ArrayList f3643b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public int f3644c = 0;

    /* renamed from: e, reason: collision with root package name */
    public boolean f3646e = true;

    public static IconCompat a(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        if (parcelable instanceof Icon) {
            return IconCompat.b((Icon) parcelable);
        }
        if (!(parcelable instanceof Bitmap)) {
            return null;
        }
        IconCompat iconCompat = new IconCompat(1);
        iconCompat.f21160b = (Bitmap) parcelable;
        return iconCompat;
    }

    @Override // E1.N
    public final void addCompatExtras(Bundle bundle) {
        super.addCompatExtras(bundle);
        if (Build.VERSION.SDK_INT < 36) {
            ArrayList arrayList = this.f3642a;
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
            if (arrayList != null && !arrayList.isEmpty()) {
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    L l10 = (L) arrayList.get(i10);
                    if (l10.f3639a > 0) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putInt("length", l10.f3639a);
                        bundle2.putInt(User.JsonKeys.ID, l10.f3640b);
                        bundle2.putInt("colorInt", l10.f3641c);
                        arrayList2.add(bundle2);
                    }
                }
            }
            bundle.putParcelableArrayList("android.progressSegments", arrayList2);
            ArrayList arrayList3 = this.f3643b;
            ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>();
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                for (int i11 = 0; i11 < arrayList3.size(); i11++) {
                    K k10 = (K) arrayList3.get(i11);
                    if (k10.f3636a >= 0) {
                        Bundle bundle3 = new Bundle();
                        bundle3.putInt(Param.POSITION, k10.f3636a);
                        bundle3.putInt(User.JsonKeys.ID, k10.f3637b);
                        bundle3.putInt("colorInt", k10.f3638c);
                        arrayList4.add(bundle3);
                    }
                }
            }
            bundle.putParcelableArrayList("android.progressPoints", arrayList4);
            bundle.putInt("android.progress", this.f3644c);
            bundle.putBoolean("android.progressIndeterminate", this.f3645d);
            bundle.putInt("android.progressMax", b());
            bundle.putBoolean("android.styledByProgress", this.f3646e);
            C0280u c0280u = this.mBuilder;
            Context context = c0280u != null ? c0280u.f3733a : null;
            if (context == null) {
                return;
            }
            IconCompat iconCompat = this.f3647f;
            if (iconCompat != null) {
                bundle.putParcelable("android.progressTrackerIcon", iconCompat.f(context));
            } else {
                bundle.remove("android.progressTrackerIcon");
            }
            IconCompat iconCompat2 = this.f3648g;
            if (iconCompat2 != null) {
                bundle.putParcelable("android.progressStartIcon", iconCompat2.f(context));
            } else {
                bundle.remove("android.progressStartIcon");
            }
            IconCompat iconCompat3 = this.f3649h;
            if (iconCompat3 != null) {
                bundle.putParcelable("android.progressEndIcon", iconCompat3.f(context));
            } else {
                bundle.remove("android.progressEndIcon");
            }
        }
    }

    @Override // E1.N
    public final void apply(InterfaceC0271k interfaceC0271k) {
        Notification.Builder builder = ((Q) interfaceC0271k).f3651b;
        if (Build.VERSION.SDK_INT < 36) {
            int b7 = b();
            builder.setProgress(b7, Math.min(this.f3644c, b7), this.f3645d);
            return;
        }
        Context context = interfaceC0271k instanceof Q ? ((Q) interfaceC0271k).f3650a : null;
        Notification.ProgressStyle b8 = I.b();
        J.h(b8, this.f3646e);
        J.a(b8, this.f3644c);
        J.c(b8, this.f3645d);
        IconCompat iconCompat = this.f3648g;
        J.f(b8, iconCompat != null ? iconCompat.f(context) : null);
        IconCompat iconCompat2 = this.f3649h;
        J.b(b8, iconCompat2 != null ? iconCompat2.f(context) : null);
        IconCompat iconCompat3 = this.f3647f;
        J.g(b8, iconCompat3 != null ? iconCompat3.f(context) : null);
        J.d(b8, this.f3643b);
        J.e(b8, this.f3642a);
        builder.setStyle(b8);
    }

    public final int b() {
        ArrayList arrayList = this.f3642a;
        if (arrayList != null && !arrayList.isEmpty()) {
            int i10 = 0;
            int i11 = 0;
            for (int i12 = 0; i12 < arrayList.size(); i12++) {
                int i13 = ((L) arrayList.get(i12)).f3639a;
                if (i13 > 0) {
                    try {
                        i11 = Math.addExact(i11, i13);
                        i10++;
                    } catch (ArithmeticException unused) {
                        return 100;
                    }
                }
            }
            if (i10 != 0) {
                return i11;
            }
        }
        return 100;
    }

    @Override // E1.N
    public final String getClassName() {
        return "androidx.core.app.NotificationCompat$ProgressStyle";
    }

    @Override // E1.N
    public final void restoreFromCompatExtras(Bundle bundle) {
        super.restoreFromCompatExtras(bundle);
        ArrayList e10 = Build.VERSION.SDK_INT >= 34 ? A5.e.e(bundle, "android.progressSegments") : bundle.getParcelableArrayList("android.progressSegments");
        ArrayList arrayList = new ArrayList();
        if (e10 != null && !e10.isEmpty()) {
            for (int i10 = 0; i10 < e10.size(); i10++) {
                Bundle bundle2 = (Bundle) e10.get(i10);
                int i11 = bundle2.getInt("length");
                if (i11 > 0) {
                    int i12 = bundle2.getInt(User.JsonKeys.ID);
                    int i13 = bundle2.getInt("colorInt", 0);
                    L l10 = new L();
                    l10.f3639a = i11;
                    l10.f3640b = i12;
                    l10.f3641c = i13;
                    arrayList.add(l10);
                }
            }
        }
        this.f3642a = arrayList;
        this.f3644c = bundle.getInt("android.progress", 0);
        this.f3645d = bundle.getBoolean("android.progressIndeterminate", false);
        this.f3646e = bundle.getBoolean("android.styledByProgress", true);
        ArrayList e11 = Build.VERSION.SDK_INT >= 34 ? A5.e.e(bundle, "android.progressPoints") : bundle.getParcelableArrayList("android.progressPoints");
        ArrayList arrayList2 = new ArrayList();
        if (e11 != null && !e11.isEmpty()) {
            for (int i14 = 0; i14 < e11.size(); i14++) {
                Bundle bundle3 = (Bundle) e11.get(i14);
                int i15 = bundle3.getInt(Param.POSITION);
                if (i15 >= 0) {
                    int i16 = bundle3.getInt(User.JsonKeys.ID);
                    int i17 = bundle3.getInt("colorInt", 0);
                    K k10 = new K();
                    k10.f3636a = i15;
                    k10.f3637b = i16;
                    k10.f3638c = i17;
                    arrayList2.add(k10);
                }
            }
        }
        this.f3643b = arrayList2;
        this.f3647f = a((Parcelable) za.f.b0(bundle, "android.progressTrackerIcon", Icon.class));
        this.f3648g = a((Parcelable) za.f.b0(bundle, "android.progressStartIcon", Icon.class));
        this.f3649h = a((Parcelable) za.f.b0(bundle, "android.progressEndIcon", Icon.class));
    }
}
