package com.shakebugs.shake.internal.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.shakebugs.shake.internal.b3;
import com.shakebugs.shake.internal.g6;
import com.shakebugs.shake.internal.ua;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class BlurImageView extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    private Bitmap f41288a;

    /* renamed from: b, reason: collision with root package name */
    private Bitmap f41289b;

    /* renamed from: c, reason: collision with root package name */
    private Canvas f41290c;

    /* renamed from: d, reason: collision with root package name */
    private b3 f41291d;

    /* renamed from: e, reason: collision with root package name */
    private Paint f41292e;

    /* renamed from: f, reason: collision with root package name */
    private Path f41293f;

    /* renamed from: g, reason: collision with root package name */
    private float f41294g;

    /* renamed from: h, reason: collision with root package name */
    private ImageView f41295h;

    /* renamed from: i, reason: collision with root package name */
    private ImageView f41296i;

    /* renamed from: j, reason: collision with root package name */
    final ArrayList f41297j;

    public BlurImageView(Context context) {
        super(context);
        this.f41297j = new ArrayList();
        b();
    }

    public ArrayList<CanvasElement> getBlurs() {
        return this.f41297j;
    }

    public void setBorderRadius(float f6) {
        this.f41294g = f6;
        d();
    }

    private void b() {
        this.f41291d = new g6(getContext());
        this.f41293f = new Path();
        Paint paint = new Paint();
        this.f41292e = paint;
        paint.setAlpha(0);
        this.f41292e.setStrokeJoin(Paint.Join.ROUND);
        this.f41292e.setStrokeCap(Paint.Cap.ROUND);
        this.f41292e.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.f41292e.setAntiAlias(true);
        this.f41292e.setStrokeWidth(ua.a(getContext(), 34.0f));
        this.f41292e.setStyle(Paint.Style.STROKE);
        this.f41292e.setColor(0);
        ImageView imageView = new ImageView(getContext());
        this.f41295h = imageView;
        imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.f41295h.setAdjustViewBounds(true);
        ImageView imageView2 = new ImageView(getContext());
        this.f41296i = imageView2;
        imageView2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.f41296i.setAdjustViewBounds(true);
        addView(this.f41296i);
        addView(this.f41295h);
        d();
    }

    private void c() {
        if (this.f41288a != null) {
            new Handler().post(new a(this));
            this.f41295h.setOnTouchListener(new b(this));
        }
    }

    private void d() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(this.f41294g);
        setBackground(gradientDrawable);
        setClipToOutline(true);
    }

    public BlurImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f41297j = new ArrayList();
        b();
    }

    public void a(Bitmap bitmap, ArrayList arrayList) {
        this.f41288a = bitmap;
        this.f41297j.clear();
        this.f41297j.addAll(arrayList);
        c();
    }

    public BlurImageView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f41297j = new ArrayList();
        b();
    }

    public void a() {
        this.f41297j.clear();
        c();
    }
}
