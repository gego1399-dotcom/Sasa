package z4;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.huawei.hms.flutter.map.constants.Param;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayDeque;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import y.C5263f;

/* loaded from: classes3.dex */
public final class o extends f {

    /* renamed from: j, reason: collision with root package name */
    public static final PorterDuff.Mode f59053j = PorterDuff.Mode.SRC_IN;

    /* renamed from: b, reason: collision with root package name */
    public m f59054b;

    /* renamed from: c, reason: collision with root package name */
    public PorterDuffColorFilter f59055c;

    /* renamed from: d, reason: collision with root package name */
    public ColorFilter f59056d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f59057e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f59058f;

    /* renamed from: g, reason: collision with root package name */
    public final float[] f59059g;

    /* renamed from: h, reason: collision with root package name */
    public final Matrix f59060h;

    /* renamed from: i, reason: collision with root package name */
    public final Rect f59061i;

    public o() {
        this.f59058f = true;
        this.f59059g = new float[9];
        this.f59060h = new Matrix();
        this.f59061i = new Rect();
        m mVar = new m();
        mVar.f59042c = null;
        mVar.f59043d = f59053j;
        mVar.f59041b = new l();
        this.f59054b = mVar;
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f59002a;
        if (drawable == null) {
            return false;
        }
        drawable.canApplyTheme();
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = this.f59002a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.f59061i;
        copyBounds(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f59056d;
        if (colorFilter == null) {
            colorFilter = this.f59055c;
        }
        Matrix matrix = this.f59060h;
        canvas.getMatrix(matrix);
        float[] fArr = this.f59059g;
        matrix.getValues(fArr);
        float abs = Math.abs(fArr[0]);
        float abs2 = Math.abs(fArr[4]);
        float abs3 = Math.abs(fArr[1]);
        float abs4 = Math.abs(fArr[3]);
        if (abs3 != BitmapDescriptorFactory.HUE_RED || abs4 != BitmapDescriptorFactory.HUE_RED) {
            abs = 1.0f;
            abs2 = 1.0f;
        }
        int width = (int) (rect.width() * abs);
        int min = Math.min(2048, width);
        int min2 = Math.min(2048, (int) (rect.height() * abs2));
        if (min <= 0 || min2 <= 0) {
            return;
        }
        int save = canvas.save();
        canvas.translate(rect.left, rect.top);
        if (isAutoMirrored() && getLayoutDirection() == 1) {
            canvas.translate(rect.width(), BitmapDescriptorFactory.HUE_RED);
            canvas.scale(-1.0f, 1.0f);
        }
        rect.offsetTo(0, 0);
        m mVar = this.f59054b;
        Bitmap bitmap = mVar.f59045f;
        if (bitmap == null || min != bitmap.getWidth() || min2 != mVar.f59045f.getHeight()) {
            mVar.f59045f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
            mVar.f59050k = true;
        }
        if (this.f59058f) {
            m mVar2 = this.f59054b;
            if (mVar2.f59050k || mVar2.f59046g != mVar2.f59042c || mVar2.f59047h != mVar2.f59043d || mVar2.f59049j != mVar2.f59044e || mVar2.f59048i != mVar2.f59041b.getRootAlpha()) {
                m mVar3 = this.f59054b;
                mVar3.f59045f.eraseColor(0);
                Canvas canvas2 = new Canvas(mVar3.f59045f);
                l lVar = mVar3.f59041b;
                lVar.a(lVar.f59033g, l.f59026p, canvas2, min, min2);
                m mVar4 = this.f59054b;
                mVar4.f59046g = mVar4.f59042c;
                mVar4.f59047h = mVar4.f59043d;
                mVar4.f59048i = mVar4.f59041b.getRootAlpha();
                mVar4.f59049j = mVar4.f59044e;
                mVar4.f59050k = false;
            }
        } else {
            m mVar5 = this.f59054b;
            mVar5.f59045f.eraseColor(0);
            Canvas canvas3 = new Canvas(mVar5.f59045f);
            l lVar2 = mVar5.f59041b;
            lVar2.a(lVar2.f59033g, l.f59026p, canvas3, min, min2);
        }
        m mVar6 = this.f59054b;
        if (mVar6.f59041b.getRootAlpha() >= 255 && colorFilter == null) {
            paint = null;
        } else {
            if (mVar6.f59051l == null) {
                Paint paint2 = new Paint();
                mVar6.f59051l = paint2;
                paint2.setFilterBitmap(true);
            }
            mVar6.f59051l.setAlpha(mVar6.f59041b.getRootAlpha());
            mVar6.f59051l.setColorFilter(colorFilter);
            paint = mVar6.f59051l;
        }
        canvas.drawBitmap(mVar6.f59045f, (Rect) null, rect, paint);
        canvas.restoreToCount(save);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.f59002a;
        return drawable != null ? drawable.getAlpha() : this.f59054b.f59041b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.f59002a;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f59054b.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f59002a;
        return drawable != null ? drawable.getColorFilter() : this.f59056d;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f59002a != null) {
            return new n(this.f59002a.getConstantState());
        }
        this.f59054b.f59040a = getChangingConfigurations();
        return this.f59054b;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.f59002a;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f59054b.f59041b.f59035i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.f59002a;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f59054b.f59041b.f59034h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f59002a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        Drawable drawable = this.f59002a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = this.f59002a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f59002a;
        return drawable != null ? drawable.isAutoMirrored() : this.f59054b.f59044e;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.f59002a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        m mVar = this.f59054b;
        if (mVar == null) {
            return false;
        }
        l lVar = mVar.f59041b;
        if (lVar.n == null) {
            lVar.n = Boolean.valueOf(lVar.f59033g.a());
        }
        if (lVar.n.booleanValue()) {
            return true;
        }
        ColorStateList colorStateList = this.f59054b.f59042c;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f59002a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f59057e && super.mutate() == this) {
            m mVar = this.f59054b;
            m mVar2 = new m();
            mVar2.f59042c = null;
            mVar2.f59043d = f59053j;
            if (mVar != null) {
                mVar2.f59040a = mVar.f59040a;
                l lVar = new l(mVar.f59041b);
                mVar2.f59041b = lVar;
                if (mVar.f59041b.f59031e != null) {
                    lVar.f59031e = new Paint(mVar.f59041b.f59031e);
                }
                if (mVar.f59041b.f59030d != null) {
                    mVar2.f59041b.f59030d = new Paint(mVar.f59041b.f59030d);
                }
                mVar2.f59042c = mVar.f59042c;
                mVar2.f59043d = mVar.f59043d;
                mVar2.f59044e = mVar.f59044e;
            }
            this.f59054b = mVar2;
            this.f59057e = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f59002a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z5;
        PorterDuff.Mode mode;
        Drawable drawable = this.f59002a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        m mVar = this.f59054b;
        ColorStateList colorStateList = mVar.f59042c;
        if (colorStateList == null || (mode = mVar.f59043d) == null) {
            z5 = false;
        } else {
            this.f59055c = a(colorStateList, mode);
            invalidateSelf();
            z5 = true;
        }
        l lVar = mVar.f59041b;
        if (lVar.n == null) {
            lVar.n = Boolean.valueOf(lVar.f59033g.a());
        }
        if (lVar.n.booleanValue()) {
            boolean b7 = mVar.f59041b.f59033g.b(iArr);
            mVar.f59050k |= b7;
            if (b7) {
                invalidateSelf();
                return true;
            }
        }
        return z5;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j10) {
        Drawable drawable = this.f59002a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j10);
        } else {
            super.scheduleSelf(runnable, j10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        Drawable drawable = this.f59002a;
        if (drawable != null) {
            drawable.setAlpha(i10);
        } else if (this.f59054b.f59041b.getRootAlpha() != i10) {
            this.f59054b.f59041b.setRootAlpha(i10);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z5) {
        Drawable drawable = this.f59002a;
        if (drawable != null) {
            drawable.setAutoMirrored(z5);
        } else {
            this.f59054b.f59044e = z5;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f59002a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f59056d = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i10) {
        Drawable drawable = this.f59002a;
        if (drawable != null) {
            drawable.setTint(i10);
        } else {
            setTintList(ColorStateList.valueOf(i10));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f59002a;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
            return;
        }
        m mVar = this.f59054b;
        if (mVar.f59042c != colorStateList) {
            mVar.f59042c = colorStateList;
            this.f59055c = a(colorStateList, mVar.f59043d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f59002a;
        if (drawable != null) {
            drawable.setTintMode(mode);
            return;
        }
        m mVar = this.f59054b;
        if (mVar.f59043d != mode) {
            mVar.f59043d = mode;
            this.f59055c = a(mVar.f59042c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z5, boolean z6) {
        Drawable drawable = this.f59002a;
        return drawable != null ? drawable.setVisible(z5, z6) : super.setVisible(z5, z6);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f59002a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int i10;
        int i11;
        int i12;
        int i13;
        Paint.Cap cap;
        Paint.Join join;
        Drawable drawable = this.f59002a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        m mVar = this.f59054b;
        mVar.f59041b = new l();
        TypedArray j10 = H1.b.j(resources, theme, attributeSet, AbstractC5401a.f58985a);
        m mVar2 = this.f59054b;
        l lVar = mVar2.f59041b;
        int i14 = !H1.b.g(xmlPullParser, "tintMode") ? -1 : j10.getInt(6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i15 = 3;
        if (i14 == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (i14 != 5) {
            if (i14 != 9) {
                switch (i14) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        mVar2.f59043d = mode;
        ColorStateList e10 = H1.b.e(j10, xmlPullParser, theme);
        if (e10 != null) {
            mVar2.f59042c = e10;
        }
        boolean z5 = mVar2.f59044e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z5 = j10.getBoolean(5, z5);
        }
        mVar2.f59044e = z5;
        float f6 = lVar.f59036j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f6 = j10.getFloat(7, f6);
        }
        lVar.f59036j = f6;
        float f10 = lVar.f59037k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f10 = j10.getFloat(8, f10);
        }
        lVar.f59037k = f10;
        if (lVar.f59036j <= BitmapDescriptorFactory.HUE_RED) {
            throw new XmlPullParserException(j10.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f10 > BitmapDescriptorFactory.HUE_RED) {
            lVar.f59034h = j10.getDimension(3, lVar.f59034h);
            int i16 = 2;
            float dimension = j10.getDimension(2, lVar.f59035i);
            lVar.f59035i = dimension;
            if (lVar.f59034h <= BitmapDescriptorFactory.HUE_RED) {
                throw new XmlPullParserException(j10.getPositionDescription() + "<vector> tag requires width > 0");
            }
            if (dimension > BitmapDescriptorFactory.HUE_RED) {
                float alpha = lVar.getAlpha();
                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", Param.ALPHA) != null) {
                    alpha = j10.getFloat(4, alpha);
                }
                lVar.setAlpha(alpha);
                String string = j10.getString(0);
                if (string != null) {
                    lVar.m = string;
                    lVar.f59039o.put(string, lVar);
                }
                j10.recycle();
                mVar.f59040a = getChangingConfigurations();
                int i17 = 1;
                mVar.f59050k = true;
                m mVar3 = this.f59054b;
                l lVar2 = mVar3.f59041b;
                ArrayDeque arrayDeque = new ArrayDeque();
                i iVar = lVar2.f59033g;
                C5263f c5263f = lVar2.f59039o;
                arrayDeque.push(iVar);
                int eventType = xmlPullParser.getEventType();
                int depth = xmlPullParser.getDepth() + 1;
                boolean z6 = true;
                while (eventType != i17 && (xmlPullParser.getDepth() >= depth || eventType != i15)) {
                    if (eventType == i16) {
                        String name = xmlPullParser.getName();
                        i iVar2 = (i) arrayDeque.peek();
                        i10 = depth;
                        if ("path".equals(name)) {
                            h hVar = new h();
                            hVar.f59004e = BitmapDescriptorFactory.HUE_RED;
                            hVar.f59006g = 1.0f;
                            hVar.f59007h = 1.0f;
                            hVar.f59008i = BitmapDescriptorFactory.HUE_RED;
                            hVar.f59009j = 1.0f;
                            hVar.f59010k = BitmapDescriptorFactory.HUE_RED;
                            Paint.Cap cap2 = Paint.Cap.BUTT;
                            hVar.f59011l = cap2;
                            Paint.Join join2 = Paint.Join.MITER;
                            hVar.m = join2;
                            hVar.n = 4.0f;
                            TypedArray j11 = H1.b.j(resources, theme, attributeSet, AbstractC5401a.f58987c);
                            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                String string2 = j11.getString(0);
                                if (string2 != null) {
                                    hVar.f59024b = string2;
                                }
                                String string3 = j11.getString(2);
                                if (string3 != null) {
                                    hVar.f59023a = kotlin.jvm.internal.j.t(string3);
                                }
                                hVar.f59005f = H1.b.f(j11, xmlPullParser, theme, Param.FILL_COLOR, 1);
                                float f11 = hVar.f59007h;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                                    f11 = j11.getFloat(12, f11);
                                }
                                hVar.f59007h = f11;
                                int i18 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null ? j11.getInt(8, -1) : -1;
                                Paint.Cap cap3 = hVar.f59011l;
                                if (i18 == 0) {
                                    cap = cap2;
                                } else if (i18 != 1) {
                                    cap = i18 != 2 ? cap3 : Paint.Cap.SQUARE;
                                } else {
                                    cap = Paint.Cap.ROUND;
                                }
                                hVar.f59011l = cap;
                                int i19 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null ? j11.getInt(9, -1) : -1;
                                Paint.Join join3 = hVar.m;
                                if (i19 == 0) {
                                    join = join2;
                                } else if (i19 != 1) {
                                    join = i19 != 2 ? join3 : Paint.Join.BEVEL;
                                } else {
                                    join = Paint.Join.ROUND;
                                }
                                hVar.m = join;
                                float f12 = hVar.n;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                                    f12 = j11.getFloat(10, f12);
                                }
                                hVar.n = f12;
                                hVar.f59003d = H1.b.f(j11, xmlPullParser, theme, Param.STROKE_COLOR, 3);
                                float f13 = hVar.f59006g;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                                    f13 = j11.getFloat(11, f13);
                                }
                                hVar.f59006g = f13;
                                float f14 = hVar.f59004e;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", Param.STROKE_WIDTH) != null) {
                                    f14 = j11.getFloat(4, f14);
                                }
                                hVar.f59004e = f14;
                                float f15 = hVar.f59009j;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                                    f15 = j11.getFloat(6, f15);
                                }
                                hVar.f59009j = f15;
                                float f16 = hVar.f59010k;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                                    f16 = j11.getFloat(7, f16);
                                }
                                hVar.f59010k = f16;
                                float f17 = hVar.f59008i;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                                    f17 = j11.getFloat(5, f17);
                                }
                                hVar.f59008i = f17;
                                int i20 = hVar.f59025c;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                                    i20 = j11.getInt(13, i20);
                                }
                                hVar.f59025c = i20;
                            }
                            j11.recycle();
                            iVar2.f59013b.add(hVar);
                            if (hVar.getPathName() != null) {
                                c5263f.put(hVar.getPathName(), hVar);
                            }
                            mVar3.f59040a = mVar3.f59040a;
                            i13 = 1;
                            z6 = false;
                        } else {
                            if ("clip-path".equals(name)) {
                                g gVar = new g();
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                    TypedArray j12 = H1.b.j(resources, theme, attributeSet, AbstractC5401a.f58988d);
                                    String string4 = j12.getString(0);
                                    if (string4 != null) {
                                        gVar.f59024b = string4;
                                    }
                                    String string5 = j12.getString(1);
                                    if (string5 != null) {
                                        gVar.f59023a = kotlin.jvm.internal.j.t(string5);
                                    }
                                    gVar.f59025c = !H1.b.g(xmlPullParser, "fillType") ? 0 : j12.getInt(2, 0);
                                    j12.recycle();
                                }
                                iVar2.f59013b.add(gVar);
                                if (gVar.getPathName() != null) {
                                    c5263f.put(gVar.getPathName(), gVar);
                                }
                                mVar3.f59040a = mVar3.f59040a;
                            } else if ("group".equals(name)) {
                                i iVar3 = new i();
                                TypedArray j13 = H1.b.j(resources, theme, attributeSet, AbstractC5401a.f58986b);
                                float f18 = iVar3.f59014c;
                                if (H1.b.g(xmlPullParser, Param.ROTATION)) {
                                    f18 = j13.getFloat(5, f18);
                                }
                                iVar3.f59014c = f18;
                                i13 = 1;
                                iVar3.f59015d = j13.getFloat(1, iVar3.f59015d);
                                iVar3.f59016e = j13.getFloat(2, iVar3.f59016e);
                                float f19 = iVar3.f59017f;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                                    f19 = j13.getFloat(3, f19);
                                }
                                iVar3.f59017f = f19;
                                float f20 = iVar3.f59018g;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                                    f20 = j13.getFloat(4, f20);
                                }
                                iVar3.f59018g = f20;
                                float f21 = iVar3.f59019h;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                                    f21 = j13.getFloat(6, f21);
                                }
                                iVar3.f59019h = f21;
                                float f22 = iVar3.f59020i;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                                    f22 = j13.getFloat(7, f22);
                                }
                                iVar3.f59020i = f22;
                                String string6 = j13.getString(0);
                                if (string6 != null) {
                                    iVar3.f59022k = string6;
                                }
                                iVar3.c();
                                j13.recycle();
                                iVar2.f59013b.add(iVar3);
                                arrayDeque.push(iVar3);
                                if (iVar3.getGroupName() != null) {
                                    c5263f.put(iVar3.getGroupName(), iVar3);
                                }
                                mVar3.f59040a = mVar3.f59040a;
                            }
                            i13 = 1;
                        }
                        i12 = i13;
                        i11 = 3;
                    } else {
                        i10 = depth;
                        i11 = i15;
                        i12 = 1;
                        if (eventType == i11 && "group".equals(xmlPullParser.getName())) {
                            arrayDeque.pop();
                        }
                    }
                    eventType = xmlPullParser.next();
                    i15 = i11;
                    i17 = i12;
                    depth = i10;
                    i16 = 2;
                }
                if (!z6) {
                    this.f59055c = a(mVar.f59042c, mVar.f59043d);
                    return;
                }
                throw new XmlPullParserException("no path defined");
            }
            throw new XmlPullParserException(j10.getPositionDescription() + "<vector> tag requires height > 0");
        }
        throw new XmlPullParserException(j10.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
    }

    public o(m mVar) {
        this.f59058f = true;
        this.f59059g = new float[9];
        this.f59060h = new Matrix();
        this.f59061i = new Rect();
        this.f59054b = mVar;
        this.f59055c = a(mVar.f59042c, mVar.f59043d);
    }
}
