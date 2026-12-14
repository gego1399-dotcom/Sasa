package eh;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.jvm.internal.Intrinsics;
import ya.o;

/* renamed from: eh.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3215c {

    /* renamed from: a, reason: collision with root package name */
    public final SharedPreferences f44095a;

    public C3215c(Context context) {
        Intrinsics.d(context, "context");
        this.f44095a = context.getSharedPreferences("com.talabat.performance.kit.stability", 0);
    }

    public C3215c(int i10) {
        switch (i10) {
            case 2:
                SharedPreferences sharedPreferences = o.a().getSharedPreferences("com.facebook.AccessTokenManager.SharedPreferences", 0);
                Intrinsics.c(sharedPreferences, "FacebookSdk.getApplicationContext()\n            .getSharedPreferences(SHARED_PREFERENCES_NAME, Context.MODE_PRIVATE)");
                this.f44095a = sharedPreferences;
                break;
            default:
                SharedPreferences sharedPreferences2 = o.a().getSharedPreferences("com.facebook.AccessTokenManager.SharedPreferences", 0);
                Intrinsics.c(sharedPreferences2, "FacebookSdk.getApplicationContext()\n              .getSharedPreferences(\n                  AccessTokenManager.SHARED_PREFERENCES_NAME, Context.MODE_PRIVATE)");
                this.f44095a = sharedPreferences2;
                break;
        }
    }
}
