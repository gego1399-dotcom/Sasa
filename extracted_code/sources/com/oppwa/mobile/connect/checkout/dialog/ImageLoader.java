package com.oppwa.mobile.connect.checkout.dialog;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.oppwa.mobile.connect.payment.ImagesRequest;
import com.oppwa.mobile.connect.provider.HttpUtils;
import com.oppwa.mobile.connect.utils.BaseTask;
import com.oppwa.mobile.connect.utils.TaskRunner;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes4.dex */
public class ImageLoader {

    /* renamed from: e, reason: collision with root package name */
    private static final String f38949e = "com.oppwa.mobile.connect.checkout.dialog.ImageLoader";

    /* renamed from: f, reason: collision with root package name */
    private static ImageLoader f38950f;

    /* renamed from: a, reason: collision with root package name */
    private ImagesRequest f38951a;

    /* renamed from: c, reason: collision with root package name */
    private final Context f38953c;

    /* renamed from: b, reason: collision with root package name */
    private final Set<Listener> f38952b = new HashSet();

    /* renamed from: d, reason: collision with root package name */
    private final Set<String> f38954d = new HashSet();

    public class DownloadImagesTask extends BaseTask<Bitmap> {

        /* renamed from: a, reason: collision with root package name */
        private final String f38955a;

        /* renamed from: b, reason: collision with root package name */
        private final Context f38956b;

        /* renamed from: c, reason: collision with root package name */
        private final String f38957c;

        public DownloadImagesTask(Context context, String str, String str2) {
            this.f38956b = context;
            this.f38955a = str;
            this.f38957c = str2;
        }

        @Override // com.oppwa.mobile.connect.utils.BaseTask
        public void onError(Exception exc) {
            String unused = ImageLoader.f38949e;
            exc.getMessage();
        }

        @Override // com.oppwa.mobile.connect.utils.BaseTask, java.util.concurrent.Callable
        public Bitmap call() {
            try {
                return HttpUtils.downloadBitmap(this.f38957c);
            } catch (Exception e10) {
                String unused = ImageLoader.f38949e;
                e10.getMessage();
                return null;
            }
        }

        @Override // com.oppwa.mobile.connect.utils.BaseTask
        public void onPostExecute(Bitmap bitmap) {
            super.onPostExecute((DownloadImagesTask) bitmap);
            if (bitmap != null) {
                ImageCache.getInstance().a(this.f38955a, bitmap);
                C2703m.a(this.f38956b, this.f38955a, bitmap);
            } else {
                ImageCache.getInstance().a(this.f38955a, ImageLoader.this.b(this.f38955a));
            }
            ImageLoader.this.f(this.f38955a);
        }
    }

    @FunctionalInterface
    public interface Listener {
        void onImageLoaded(String str);
    }

    public ImageLoader(Context context) {
        this.f38953c = context.getApplicationContext();
    }

    private Bitmap c(String str) {
        return BitmapFactory.decodeResource(this.f38953c.getResources(), C2697g.a(this.f38953c, str));
    }

    private void e(String str) {
        if (this.f38954d.contains(str)) {
            return;
        }
        this.f38954d.add(str);
        new TaskRunner().executeAsync(new DownloadImagesTask(this.f38953c, str, this.f38951a.getImagesRequestMap().get(str).getUrl()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(String str) {
        Iterator<Listener> it = this.f38952b.iterator();
        while (it.hasNext()) {
            it.next().onImageLoaded(str);
        }
        this.f38954d.remove(str);
    }

    public static synchronized ImageLoader getInstance(Context context) {
        ImageLoader imageLoader;
        synchronized (ImageLoader.class) {
            try {
                if (f38950f == null) {
                    f38950f = new ImageLoader(context);
                }
                imageLoader = f38950f;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return imageLoader;
    }

    public void addListener(Listener listener) {
        this.f38952b.add(listener);
    }

    public boolean d(String str) {
        ImagesRequest imagesRequest = this.f38951a;
        return !TextUtils.isEmpty((imagesRequest == null || imagesRequest.getImagesRequestMap() == null || !this.f38951a.getImagesRequestMap().containsKey(str)) ? null : this.f38951a.getImagesRequestMap().get(str).getUrl());
    }

    public Bitmap getImage(String str) {
        Bitmap a2 = ImageCache.getInstance().a(str);
        if (a2 == null) {
            a2 = C2703m.b(this.f38953c, str);
        }
        if (a2 != null) {
            ImageCache.getInstance().a(str, a2);
            return a2;
        }
        if (!d(str)) {
            return b(str);
        }
        e(str);
        return a2;
    }

    public void removeListener(Listener listener) {
        this.f38952b.remove(listener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bitmap b(String str) {
        Bitmap c2 = c(str);
        return c2 == null ? a(str) : c2;
    }

    public void a(ImagesRequest imagesRequest) {
        if (imagesRequest != null) {
            ImagesRequest imagesRequest2 = this.f38951a;
            if (imagesRequest2 == null) {
                this.f38951a = imagesRequest;
            } else {
                imagesRequest2.addValues(imagesRequest);
            }
        }
    }

    private Bitmap a(String str) {
        Bitmap createBitmap = Bitmap.createBitmap(250, 250, Bitmap.Config.ALPHA_8);
        Canvas canvas = new Canvas(createBitmap);
        float f6 = this.f38953c.getResources().getDisplayMetrics().density;
        Paint paint = new Paint(1);
        paint.setColor(Color.rgb(0, 0, 0));
        paint.setTextSize((int) (f6 * 14.0f));
        paint.setShadowLayer(1.0f, BitmapDescriptorFactory.HUE_RED, 1.0f, -1);
        paint.getTextBounds(str, 0, str.length(), new Rect());
        canvas.drawText(str, (createBitmap.getWidth() - r2.width()) / 2, (r2.height() + createBitmap.getHeight()) / 2, paint);
        return createBitmap;
    }
}
