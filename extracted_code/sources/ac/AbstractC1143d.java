package ac;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

/* renamed from: ac.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC1143d {

    /* renamed from: a, reason: collision with root package name */
    public static final int f19909a;

    static {
        f19909a = Build.VERSION.SDK_INT >= 31 ? 33554432 : 0;
    }

    public static PendingIntent a(int i10, Context context, Intent intent) {
        return PendingIntent.getActivity(context, 0, intent, i10);
    }
}
