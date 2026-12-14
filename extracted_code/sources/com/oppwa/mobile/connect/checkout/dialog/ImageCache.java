package com.oppwa.mobile.connect.checkout.dialog;

import android.graphics.Bitmap;
import android.util.LruCache;
import java.util.Map;

/* loaded from: classes4.dex */
public class ImageCache extends LruCache<String, Bitmap> {

    /* renamed from: b, reason: collision with root package name */
    private static ImageCache f38945b;

    /* renamed from: c, reason: collision with root package name */
    private static final int f38946c;

    /* renamed from: d, reason: collision with root package name */
    private static final int f38947d;

    /* renamed from: a, reason: collision with root package name */
    private Map<String, Bitmap> f38948a;

    static {
        int maxMemory = (int) (Runtime.getRuntime().maxMemory() / 1024);
        f38946c = maxMemory;
        f38947d = maxMemory / 8;
    }

    public ImageCache(int i10) {
        super(i10);
    }

    public static ImageCache getInstance() {
        if (f38945b == null) {
            f38945b = new ImageCache(f38947d);
        }
        return f38945b;
    }

    public void a(String str, Bitmap bitmap) {
        if (a(str) == null) {
            put(str, bitmap);
        }
    }

    @Override // android.util.LruCache
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public int sizeOf(String str, Bitmap bitmap) {
        return bitmap.getByteCount() / 1024;
    }

    private Bitmap b(String str) {
        Map<String, Bitmap> map = this.f38948a;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    public Bitmap a(String str) {
        Bitmap b7 = b(str);
        return b7 != null ? b7 : get(str);
    }

    public void a(Map<String, Bitmap> map) {
        this.f38948a = map;
    }
}
