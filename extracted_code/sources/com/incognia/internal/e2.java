package com.incognia.internal;

import android.app.WallpaperManager;
import android.content.Context;
import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public final class e2 {

    /* renamed from: W, reason: collision with root package name */
    public final WallpaperManager f37139W;

    /* renamed from: b, reason: collision with root package name */
    public final KDK f37140b;

    public e2(Context context, KDK kdk) {
        this.f37140b = kdk;
        this.f37139W = WallpaperManager.getInstance(context);
    }

    public final Integer W() {
        if (CnH.b(CnH.f35271b, 24, 0, 2)) {
            try {
                return Integer.valueOf(this.f37139W.getWallpaperId(1));
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public final String b() {
        String str = null;
        if (CnH.b(CnH.f35271b, 0, 32, 1) && this.f37140b.b("android.permission.READ_EXTERNAL_STORAGE")) {
            try {
                Drawable drawable = this.f37139W.getDrawable();
                if (drawable != null) {
                    str = sq.b(drawable);
                }
            } catch (Throwable unused) {
            }
            this.f37139W.forgetLoadedWallpaper();
        }
        return str;
    }
}
