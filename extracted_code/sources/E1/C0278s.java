package E1;

import android.app.Notification;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.core.graphics.drawable.IconCompat;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* renamed from: E1.s, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0278s extends N {

    /* renamed from: a, reason: collision with root package name */
    public IconCompat f3726a;

    /* renamed from: b, reason: collision with root package name */
    public IconCompat f3727b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f3728c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f3729d;

    public static IconCompat a(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        if (parcelable instanceof Icon) {
            return IconCompat.b((Icon) parcelable);
        }
        if (!(parcelable instanceof Bitmap)) {
            return null;
        }
        IconCompat iconCompat = new IconCompat(1);
        iconCompat.f21160b = (Bitmap) parcelable;
        return iconCompat;
    }

    @Override // E1.N
    public final void apply(InterfaceC0271k interfaceC0271k) {
        Bitmap bitmap;
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(((Q) interfaceC0271k).f3651b).setBigContentTitle(this.mBigContentTitle);
        IconCompat iconCompat = this.f3726a;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                r.a(bigContentTitle, iconCompat.f(interfaceC0271k instanceof Q ? ((Q) interfaceC0271k).f3650a : null));
            } else {
                int i10 = iconCompat.f21159a;
                if (i10 == -1) {
                    i10 = com.bumptech.glide.c.B(iconCompat.f21160b);
                }
                if (i10 == 1) {
                    IconCompat iconCompat2 = this.f3726a;
                    int i11 = iconCompat2.f21159a;
                    if (i11 == -1) {
                        Object obj = iconCompat2.f21160b;
                        bitmap = obj instanceof Bitmap ? (Bitmap) obj : null;
                    } else if (i11 == 1) {
                        bitmap = (Bitmap) iconCompat2.f21160b;
                    } else {
                        if (i11 != 5) {
                            throw new IllegalStateException("called getBitmap() on " + iconCompat2);
                        }
                        Bitmap bitmap2 = (Bitmap) iconCompat2.f21160b;
                        int min = (int) (Math.min(bitmap2.getWidth(), bitmap2.getHeight()) * 0.6666667f);
                        Bitmap createBitmap = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        Paint paint = new Paint(3);
                        float f6 = min;
                        float f10 = 0.5f * f6;
                        float f11 = 0.9166667f * f10;
                        float f12 = 0.010416667f * f6;
                        paint.setColor(0);
                        paint.setShadowLayer(f12, BitmapDescriptorFactory.HUE_RED, f6 * 0.020833334f, 1023410176);
                        canvas.drawCircle(f10, f10, f11, paint);
                        paint.setShadowLayer(f12, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 503316480);
                        canvas.drawCircle(f10, f10, f11, paint);
                        paint.clearShadowLayer();
                        paint.setColor(-16777216);
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                        Matrix matrix = new Matrix();
                        matrix.setTranslate((-(bitmap2.getWidth() - min)) / 2.0f, (-(bitmap2.getHeight() - min)) / 2.0f);
                        bitmapShader.setLocalMatrix(matrix);
                        paint.setShader(bitmapShader);
                        canvas.drawCircle(f10, f10, f11, paint);
                        canvas.setBitmap(null);
                        bitmap = createBitmap;
                    }
                    bigContentTitle = bigContentTitle.bigPicture(bitmap);
                }
            }
        }
        if (this.f3728c) {
            IconCompat iconCompat3 = this.f3727b;
            if (iconCompat3 == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else {
                bigContentTitle.bigLargeIcon(iconCompat3.f(interfaceC0271k instanceof Q ? ((Q) interfaceC0271k).f3650a : null));
            }
        }
        if (this.mSummaryTextSet) {
            bigContentTitle.setSummaryText(this.mSummaryText);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            r.c(bigContentTitle, this.f3729d);
            r.b(bigContentTitle, null);
        }
    }

    public final void b(CharSequence charSequence) {
        this.mBigContentTitle = C0280u.c(charSequence);
    }

    public final void c(CharSequence charSequence) {
        this.mSummaryText = C0280u.c(charSequence);
        this.mSummaryTextSet = true;
    }

    @Override // E1.N
    public final String getClassName() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }

    @Override // E1.N
    public final void restoreFromCompatExtras(Bundle bundle) {
        super.restoreFromCompatExtras(bundle);
        if (bundle.containsKey("android.largeIcon.big")) {
            this.f3727b = a(bundle.getParcelable("android.largeIcon.big"));
            this.f3728c = true;
        }
        Parcelable parcelable = bundle.getParcelable("android.picture");
        this.f3726a = parcelable != null ? a(parcelable) : a(bundle.getParcelable("android.pictureIcon"));
        this.f3729d = bundle.getBoolean("android.showBigPictureWhenCollapsed");
    }
}
