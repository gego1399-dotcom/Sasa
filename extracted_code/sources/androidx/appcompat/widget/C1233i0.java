package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.Log;
import android.util.TypedValue;
import android.widget.TextView;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: androidx.appcompat.widget.i0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1233i0 {

    /* renamed from: l, reason: collision with root package name */
    public static final RectF f20507l = new RectF();
    public static final ConcurrentHashMap m = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public int f20508a = 0;

    /* renamed from: b, reason: collision with root package name */
    public boolean f20509b = false;

    /* renamed from: c, reason: collision with root package name */
    public float f20510c = -1.0f;

    /* renamed from: d, reason: collision with root package name */
    public float f20511d = -1.0f;

    /* renamed from: e, reason: collision with root package name */
    public float f20512e = -1.0f;

    /* renamed from: f, reason: collision with root package name */
    public int[] f20513f = new int[0];

    /* renamed from: g, reason: collision with root package name */
    public boolean f20514g = false;

    /* renamed from: h, reason: collision with root package name */
    public TextPaint f20515h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f20516i;

    /* renamed from: j, reason: collision with root package name */
    public final Context f20517j;

    /* renamed from: k, reason: collision with root package name */
    public final C1227f0 f20518k;

    public C1233i0(TextView textView) {
        this.f20516i = textView;
        this.f20517j = textView.getContext();
        if (Build.VERSION.SDK_INT >= 29) {
            this.f20518k = new C1229g0();
        } else {
            this.f20518k = new C1227f0();
        }
    }

    public static int[] b(int[] iArr) {
        int length = iArr.length;
        if (length != 0) {
            Arrays.sort(iArr);
            ArrayList arrayList = new ArrayList();
            for (int i10 : iArr) {
                if (i10 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i10)) < 0) {
                    arrayList.add(Integer.valueOf(i10));
                }
            }
            if (length != arrayList.size()) {
                int size = arrayList.size();
                int[] iArr2 = new int[size];
                for (int i11 = 0; i11 < size; i11++) {
                    iArr2[i11] = ((Integer) arrayList.get(i11)).intValue();
                }
                return iArr2;
            }
        }
        return iArr;
    }

    public static Method d(String str) {
        try {
            ConcurrentHashMap concurrentHashMap = m;
            Method method = (Method) concurrentHashMap.get(str);
            if (method != null || (method = TextView.class.getDeclaredMethod(str, null)) == null) {
                return method;
            }
            method.setAccessible(true);
            concurrentHashMap.put(str, method);
            return method;
        } catch (Exception e10) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e10);
            return null;
        }
    }

    public static Object e(Object obj, Object obj2, String str) {
        try {
            return d(str).invoke(obj, null);
        } catch (Exception e10) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e10);
            return obj2;
        }
    }

    public final void a() {
        if (f()) {
            if (this.f20509b) {
                if (this.f20516i.getMeasuredHeight() <= 0 || this.f20516i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.f20518k.b(this.f20516i) ? 1048576 : (this.f20516i.getMeasuredWidth() - this.f20516i.getTotalPaddingLeft()) - this.f20516i.getTotalPaddingRight();
                int height = (this.f20516i.getHeight() - this.f20516i.getCompoundPaddingBottom()) - this.f20516i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f20507l;
                synchronized (rectF) {
                    try {
                        rectF.setEmpty();
                        rectF.right = measuredWidth;
                        rectF.bottom = height;
                        float c2 = c(rectF);
                        if (c2 != this.f20516i.getTextSize()) {
                            g(c2, 0);
                        }
                    } finally {
                    }
                }
            }
            this.f20509b = true;
        }
    }

    public final int c(RectF rectF) {
        CharSequence transformation;
        int length = this.f20513f.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i10 = length - 1;
        int i11 = 0;
        int i12 = 1;
        while (i12 <= i10) {
            int i13 = (i12 + i10) / 2;
            int i14 = this.f20513f[i13];
            TextView textView = this.f20516i;
            CharSequence text = textView.getText();
            TransformationMethod transformationMethod = textView.getTransformationMethod();
            CharSequence charSequence = (transformationMethod == null || (transformation = transformationMethod.getTransformation(text, textView)) == null) ? text : transformation;
            int maxLines = textView.getMaxLines();
            TextPaint textPaint = this.f20515h;
            if (textPaint == null) {
                this.f20515h = new TextPaint();
            } else {
                textPaint.reset();
            }
            this.f20515h.set(textView.getPaint());
            this.f20515h.setTextSize(i14);
            StaticLayout a2 = AbstractC1225e0.a(charSequence, (Layout.Alignment) e(textView, Layout.Alignment.ALIGN_NORMAL, "getLayoutAlignment"), Math.round(rectF.right), maxLines, this.f20516i, this.f20515h, this.f20518k);
            if ((maxLines == -1 || (a2.getLineCount() <= maxLines && a2.getLineEnd(a2.getLineCount() - 1) == charSequence.length())) && a2.getHeight() <= rectF.bottom) {
                int i15 = i13 + 1;
                i11 = i12;
                i12 = i15;
            } else {
                i11 = i13 - 1;
                i10 = i11;
            }
        }
        return this.f20513f[i11];
    }

    public final boolean f() {
        return j() && this.f20508a != 0;
    }

    public final void g(float f6, int i10) {
        Context context = this.f20517j;
        float applyDimension = TypedValue.applyDimension(i10, f6, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics());
        TextView textView = this.f20516i;
        if (applyDimension != textView.getPaint().getTextSize()) {
            textView.getPaint().setTextSize(applyDimension);
            boolean isInLayout = textView.isInLayout();
            if (textView.getLayout() != null) {
                this.f20509b = false;
                try {
                    Method d7 = d("nullLayouts");
                    if (d7 != null) {
                        d7.invoke(textView, null);
                    }
                } catch (Exception e10) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e10);
                }
                if (isInLayout) {
                    textView.forceLayout();
                } else {
                    textView.requestLayout();
                }
                textView.invalidate();
            }
        }
    }

    public final boolean h() {
        if (j() && this.f20508a == 1) {
            if (!this.f20514g || this.f20513f.length == 0) {
                int floor = ((int) Math.floor((this.f20512e - this.f20511d) / this.f20510c)) + 1;
                int[] iArr = new int[floor];
                for (int i10 = 0; i10 < floor; i10++) {
                    iArr[i10] = Math.round((i10 * this.f20510c) + this.f20511d);
                }
                this.f20513f = b(iArr);
            }
            this.f20509b = true;
        } else {
            this.f20509b = false;
        }
        return this.f20509b;
    }

    public final boolean i() {
        boolean z5 = this.f20513f.length > 0;
        this.f20514g = z5;
        if (z5) {
            this.f20508a = 1;
            this.f20511d = r0[0];
            this.f20512e = r0[r1 - 1];
            this.f20510c = -1.0f;
        }
        return z5;
    }

    public final boolean j() {
        return !(this.f20516i instanceof C1259w);
    }

    public final void k(float f6, float f10, float f11) {
        if (f6 <= BitmapDescriptorFactory.HUE_RED) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f6 + "px) is less or equal to (0px)");
        }
        if (f10 <= f6) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f10 + "px) is less or equal to minimum auto-size text size (" + f6 + "px)");
        }
        if (f11 <= BitmapDescriptorFactory.HUE_RED) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f11 + "px) is less or equal to (0px)");
        }
        this.f20508a = 1;
        this.f20511d = f6;
        this.f20512e = f10;
        this.f20510c = f11;
        this.f20514g = false;
    }
}
