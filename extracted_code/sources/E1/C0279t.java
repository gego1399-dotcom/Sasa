package E1;

import android.app.Notification;
import android.os.Bundle;

/* renamed from: E1.t, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0279t extends N {

    /* renamed from: a, reason: collision with root package name */
    public CharSequence f3730a;

    public final void a(CharSequence charSequence) {
        this.f3730a = C0280u.c(charSequence);
    }

    @Override // E1.N
    public final void apply(InterfaceC0271k interfaceC0271k) {
        Notification.BigTextStyle bigText = new Notification.BigTextStyle(((Q) interfaceC0271k).f3651b).setBigContentTitle(this.mBigContentTitle).bigText(this.f3730a);
        if (this.mSummaryTextSet) {
            bigText.setSummaryText(this.mSummaryText);
        }
    }

    public final void b(CharSequence charSequence) {
        this.mBigContentTitle = C0280u.c(charSequence);
    }

    public final void c(CharSequence charSequence) {
        this.mSummaryText = C0280u.c(charSequence);
        this.mSummaryTextSet = true;
    }

    @Override // E1.N
    public final String getClassName() {
        return "androidx.core.app.NotificationCompat$BigTextStyle";
    }

    @Override // E1.N
    public final void restoreFromCompatExtras(Bundle bundle) {
        super.restoreFromCompatExtras(bundle);
        this.f3730a = bundle.getCharSequence("android.bigText");
    }
}
