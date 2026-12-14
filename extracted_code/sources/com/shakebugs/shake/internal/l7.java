package com.shakebugs.shake.internal;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import com.shakebugs.shake.internal.m8;
import io.sentry.SentryOptions;

/* loaded from: classes4.dex */
public class l7 extends ContentObserver {

    /* renamed from: e, reason: collision with root package name */
    private static final String f40812e = MediaStore.Images.Media.EXTERNAL_CONTENT_URI.toString();

    /* renamed from: a, reason: collision with root package name */
    private final String[] f40813a;

    /* renamed from: b, reason: collision with root package name */
    private final ContentResolver f40814b;

    /* renamed from: c, reason: collision with root package name */
    private final m8.a f40815c;

    /* renamed from: d, reason: collision with root package name */
    private final Context f40816d;

    public l7(Context context, Handler handler, ContentResolver contentResolver, m8.a aVar) {
        super(handler);
        this.f40813a = new String[]{"_id", "_display_name", "_data", "date_added", "_id"};
        this.f40816d = context;
        this.f40814b = contentResolver;
        this.f40815c = aVar;
    }

    private boolean b(Uri uri) {
        return uri.toString().matches(f40812e + SentryOptions.DEFAULT_PROPAGATION_TARGETS);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z5, Uri uri) {
        super.onChange(z5, uri);
        boolean a2 = Build.VERSION.SDK_INT < 33 ? w5.a("android.permission.READ_EXTERNAL_STORAGE") : false;
        if (b(uri) && a2) {
            a(uri);
        }
    }

    private void a(Uri uri) {
        int columnIndex;
        Cursor query = this.f40814b.query(uri, this.f40813a, null, null, "date_added DESC");
        if (query != null) {
            try {
                if (query.moveToFirst() && (columnIndex = query.getColumnIndex("_id")) >= 0) {
                    String a2 = C2723b2.a(this.f40816d, Uri.parse(MediaStore.Images.Media.EXTERNAL_CONTENT_URI.toString() + "/" + query.getLong(columnIndex)));
                    if (a2 == null) {
                        a2 = "";
                    }
                    if (!a(a2)) {
                        query.close();
                        return;
                    }
                    new Handler(Looper.getMainLooper()).post(new A1(this));
                }
            } finally {
            }
        }
        if (query != null) {
            query.close();
        }
    }

    private boolean a(String str) {
        return str.toLowerCase().contains("screenshot");
    }
}
