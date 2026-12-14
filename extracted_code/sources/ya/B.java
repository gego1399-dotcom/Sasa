package ya;

import android.content.Intent;
import android.content.SharedPreferences;
import com.facebook.Profile;
import eh.C3215c;
import kotlin.jvm.internal.Intrinsics;
import nc.C4417u;
import org.json.JSONObject;
import y2.C5290c;

/* loaded from: classes.dex */
public final class B {

    /* renamed from: d, reason: collision with root package name */
    public static final C4417u f58369d = new C4417u(11);

    /* renamed from: e, reason: collision with root package name */
    public static volatile B f58370e;

    /* renamed from: a, reason: collision with root package name */
    public final C5290c f58371a;

    /* renamed from: b, reason: collision with root package name */
    public final C3215c f58372b;

    /* renamed from: c, reason: collision with root package name */
    public Profile f58373c;

    public B(C5290c c5290c, C3215c c3215c) {
        this.f58371a = c5290c;
        this.f58372b = c3215c;
    }

    public final void a(Profile profile, boolean z5) {
        SharedPreferences sharedPreferences = this.f58372b.f44095a;
        Profile profile2 = this.f58373c;
        this.f58373c = profile;
        if (z5) {
            if (profile != null) {
                JSONObject a2 = profile.a();
                if (a2 != null) {
                    sharedPreferences.edit().putString("com.facebook.ProfileManager.CachedProfile", a2.toString()).apply();
                }
            } else {
                sharedPreferences.edit().remove("com.facebook.ProfileManager.CachedProfile").apply();
            }
        }
        if (profile2 == null ? profile == null : Intrinsics.areEqual(profile2, profile)) {
            return;
        }
        Intent intent = new Intent("com.facebook.sdk.ACTION_CURRENT_PROFILE_CHANGED");
        intent.putExtra("com.facebook.sdk.EXTRA_OLD_PROFILE", profile2);
        intent.putExtra("com.facebook.sdk.EXTRA_NEW_PROFILE", profile);
        this.f58371a.c(intent);
    }
}
