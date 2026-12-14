package com.shakebugs.shake.internal;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import android.os.HandlerThread;
import android.provider.MediaStore;

/* loaded from: classes4.dex */
public class m8 {

    /* renamed from: a, reason: collision with root package name */
    private final ContentResolver f40848a;

    /* renamed from: b, reason: collision with root package name */
    private final ContentObserver f40849b;

    public interface a {
        void a();
    }

    public m8(Context context, ContentResolver contentResolver, a aVar) {
        HandlerThread handlerThread = new HandlerThread("ShootWatch");
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.f40848a = contentResolver;
        this.f40849b = new l7(context, handler, contentResolver, aVar);
    }

    public void a() {
        this.f40848a.registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, this.f40849b);
    }

    public void b() {
        this.f40848a.unregisterContentObserver(this.f40849b);
    }
}
