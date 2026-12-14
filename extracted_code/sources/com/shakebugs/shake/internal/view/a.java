package com.shakebugs.shake.internal.view;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.ImageView;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.shakebugs.shake.internal.b3;
import com.shakebugs.shake.internal.view.CanvasElement;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BlurImageView f41335a;

    public a(BlurImageView blurImageView) {
        this.f41335a = blurImageView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap bitmap3;
        Canvas canvas;
        Bitmap bitmap4;
        ImageView imageView;
        Bitmap bitmap5;
        b3 b3Var;
        Bitmap bitmap6;
        ImageView imageView2;
        Canvas canvas2;
        BlurImageView blurImageView = this.f41335a;
        bitmap = blurImageView.f41288a;
        int width = bitmap.getWidth();
        bitmap2 = blurImageView.f41288a;
        blurImageView.f41289b = Bitmap.createBitmap(width, bitmap2.getHeight(), Bitmap.Config.ARGB_8888);
        bitmap3 = blurImageView.f41289b;
        blurImageView.f41290c = new Canvas(bitmap3);
        canvas = blurImageView.f41290c;
        bitmap4 = blurImageView.f41288a;
        canvas.drawBitmap(bitmap4, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, new Paint());
        imageView = blurImageView.f41295h;
        bitmap5 = blurImageView.f41289b;
        imageView.setImageBitmap(bitmap5);
        b3Var = blurImageView.f41291d;
        bitmap6 = blurImageView.f41288a;
        Bitmap a2 = b3Var.a(bitmap6);
        if (a2 != null) {
            imageView2 = blurImageView.f41296i;
            imageView2.setImageBitmap(a2);
            Iterator it = blurImageView.f41297j.iterator();
            while (it.hasNext()) {
                CanvasElement canvasElement = (CanvasElement) it.next();
                if (canvasElement.f41298a == CanvasElement.Type.PATH) {
                    canvas2 = blurImageView.f41290c;
                    canvas2.drawPath(canvasElement.f41308k, canvasElement.f41307j);
                }
            }
        }
    }
}
