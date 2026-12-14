package O4;

import android.app.Notification;

/* renamed from: O4.n, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0647n {

    /* renamed from: a, reason: collision with root package name */
    public final int f11140a;

    /* renamed from: b, reason: collision with root package name */
    public final int f11141b;

    /* renamed from: c, reason: collision with root package name */
    public final Notification f11142c;

    public C0647n(int i10, Notification notification, int i11) {
        this.f11140a = i10;
        this.f11142c = notification;
        this.f11141b = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0647n.class != obj.getClass()) {
            return false;
        }
        C0647n c0647n = (C0647n) obj;
        if (this.f11140a == c0647n.f11140a && this.f11141b == c0647n.f11141b) {
            return this.f11142c.equals(c0647n.f11142c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f11142c.hashCode() + (((this.f11140a * 31) + this.f11141b) * 31);
    }

    public final String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f11140a + ", mForegroundServiceType=" + this.f11141b + ", mNotification=" + this.f11142c + '}';
    }
}
