package E1;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Build;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import com.talabat.R;
import java.util.ArrayList;

/* renamed from: E1.u, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0280u {

    /* renamed from: A, reason: collision with root package name */
    public final Notification f3731A;

    /* renamed from: B, reason: collision with root package name */
    public final ArrayList f3732B;

    /* renamed from: a, reason: collision with root package name */
    public final Context f3733a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f3734b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f3735c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f3736d;

    /* renamed from: e, reason: collision with root package name */
    public CharSequence f3737e;

    /* renamed from: f, reason: collision with root package name */
    public CharSequence f3738f;

    /* renamed from: g, reason: collision with root package name */
    public PendingIntent f3739g;

    /* renamed from: h, reason: collision with root package name */
    public IconCompat f3740h;

    /* renamed from: i, reason: collision with root package name */
    public int f3741i;

    /* renamed from: j, reason: collision with root package name */
    public int f3742j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f3743k;

    /* renamed from: l, reason: collision with root package name */
    public N f3744l;
    public CharSequence m;
    public boolean n;

    /* renamed from: o, reason: collision with root package name */
    public String f3745o;

    /* renamed from: p, reason: collision with root package name */
    public Bundle f3746p;

    /* renamed from: q, reason: collision with root package name */
    public int f3747q;

    /* renamed from: r, reason: collision with root package name */
    public int f3748r;

    /* renamed from: s, reason: collision with root package name */
    public Notification f3749s;

    /* renamed from: t, reason: collision with root package name */
    public RemoteViews f3750t;
    public RemoteViews u;

    /* renamed from: v, reason: collision with root package name */
    public String f3751v;

    /* renamed from: w, reason: collision with root package name */
    public String f3752w;

    /* renamed from: x, reason: collision with root package name */
    public long f3753x;

    /* renamed from: y, reason: collision with root package name */
    public int f3754y;

    /* renamed from: z, reason: collision with root package name */
    public final boolean f3755z;

    public C0280u(Context context, String str) {
        this.f3734b = new ArrayList();
        this.f3735c = new ArrayList();
        this.f3736d = new ArrayList();
        this.f3743k = true;
        this.n = false;
        this.f3747q = 0;
        this.f3748r = 0;
        this.f3754y = 0;
        Notification notification = new Notification();
        this.f3731A = notification;
        this.f3733a = context;
        this.f3751v = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.f3742j = 0;
        this.f3732B = new ArrayList();
        this.f3755z = true;
    }

    public static CharSequence c(CharSequence charSequence) {
        return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
    }

    public final void a(String str, PendingIntent pendingIntent) {
        this.f3734b.add(new C0277q(IconCompat.c(null, "", 2131230953), str, pendingIntent, new Bundle(), null, true, true));
    }

    public final Notification b() {
        Bundle bundle;
        RemoteViews makeHeadsUpContentView;
        RemoteViews makeBigContentView;
        Q q5 = new Q(this);
        C0280u c0280u = q5.f3652c;
        N n = c0280u.f3744l;
        if (n != null) {
            n.apply(q5);
        }
        RemoteViews makeContentView = n != null ? n.makeContentView(q5) : null;
        Notification build = q5.f3651b.build();
        if (makeContentView != null) {
            build.contentView = makeContentView;
        } else {
            RemoteViews remoteViews = c0280u.f3750t;
            if (remoteViews != null) {
                build.contentView = remoteViews;
            }
        }
        if (n != null && (makeBigContentView = n.makeBigContentView(q5)) != null) {
            build.bigContentView = makeBigContentView;
        }
        if (n != null && (makeHeadsUpContentView = c0280u.f3744l.makeHeadsUpContentView(q5)) != null) {
            build.headsUpContentView = makeHeadsUpContentView;
        }
        if (n != null && (bundle = build.extras) != null) {
            n.addCompatExtras(bundle);
        }
        return build;
    }

    public final void d(boolean z5) {
        k(16, z5);
    }

    public final void e(String str) {
        this.f3751v = str;
    }

    public final void f(int i10) {
        this.f3747q = i10;
    }

    public final void g(PendingIntent pendingIntent) {
        this.f3739g = pendingIntent;
    }

    public final void h(CharSequence charSequence) {
        this.f3738f = c(charSequence);
    }

    public final void i(CharSequence charSequence) {
        this.f3737e = c(charSequence);
    }

    public final void j(int i10) {
        Notification notification = this.f3731A;
        notification.defaults = i10;
        if ((i10 & 4) != 0) {
            notification.flags |= 1;
        }
    }

    public final void k(int i10, boolean z5) {
        Notification notification = this.f3731A;
        if (z5) {
            notification.flags = i10 | notification.flags;
        } else {
            notification.flags = (~i10) & notification.flags;
        }
    }

    public final void l(Bitmap bitmap) {
        IconCompat iconCompat;
        if (bitmap == null) {
            iconCompat = null;
        } else {
            if (Build.VERSION.SDK_INT < 27) {
                Resources resources = this.f3733a.getResources();
                int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_width);
                int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_height);
                if (bitmap.getWidth() > dimensionPixelSize || bitmap.getHeight() > dimensionPixelSize2) {
                    double min = Math.min(dimensionPixelSize / Math.max(1, bitmap.getWidth()), dimensionPixelSize2 / Math.max(1, bitmap.getHeight()));
                    bitmap = Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(bitmap.getWidth() * min), (int) Math.ceil(bitmap.getHeight() * min), true);
                }
            }
            PorterDuff.Mode mode = IconCompat.f21158k;
            bitmap.getClass();
            IconCompat iconCompat2 = new IconCompat(1);
            iconCompat2.f21160b = bitmap;
            iconCompat = iconCompat2;
        }
        this.f3740h = iconCompat;
    }

    public final void m() {
        this.n = true;
    }

    public final void n(boolean z5) {
        k(2, z5);
    }

    public final void o(int i10) {
        this.f3742j = i10;
    }

    public final void p(int i10) {
        this.f3731A.icon = i10;
    }

    public final void q(N n) {
        if (this.f3744l != n) {
            this.f3744l = n;
            if (n != null) {
                n.setBuilder(this);
            }
        }
    }

    public final void r(String str) {
        this.f3731A.tickerText = c(str);
    }

    public final void s(long j10) {
        this.f3731A.when = j10;
    }

    public C0280u(Context context) {
        this(context, null);
    }
}
