package com.shakebugs.shake.internal;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import com.shakebugs.shake.R;

/* loaded from: classes4.dex */
public class k7 {

    /* renamed from: a, reason: collision with root package name */
    private final Context f40764a;

    /* renamed from: b, reason: collision with root package name */
    private final b6 f40765b;

    public k7(Context context, b6 b6Var) {
        this.f40764a = context;
        this.f40765b = b6Var;
    }

    public void a(Bitmap bitmap) {
        a(bitmap, this.f40765b.c());
        a(bitmap, this.f40765b.b());
    }

    private void a(Bitmap bitmap, va vaVar) {
        for (View view : vaVar.b()) {
            if (ua.j(view)) {
                a(bitmap, view);
            }
        }
    }

    private void a(Bitmap bitmap, View view) {
        int g8 = ua.g(view);
        int f6 = ua.f(view);
        Bitmap a2 = AbstractC2798v.a(this.f40764a, R.drawable.shake_sdk_private_view_pattern, view.getWidth(), view.getHeight());
        new Canvas(bitmap).drawBitmap(a2, f6, g8, new Paint());
        a2.recycle();
    }
}
