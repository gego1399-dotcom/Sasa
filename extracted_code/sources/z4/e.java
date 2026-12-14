package z4;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.huawei.hms.flutter.map.constants.Param;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import y.C5263f;

/* loaded from: classes3.dex */
public final class e extends f implements Animatable {

    /* renamed from: c, reason: collision with root package name */
    public final Context f58998c;

    /* renamed from: d, reason: collision with root package name */
    public Bc.a f58999d = null;

    /* renamed from: e, reason: collision with root package name */
    public ArrayList f59000e = null;

    /* renamed from: f, reason: collision with root package name */
    public final c f59001f = new c(this);

    /* renamed from: b, reason: collision with root package name */
    public final d f58997b = new d();

    public e(Context context, int i10) {
        this.f58998c = context;
    }

    @Override // z4.f, android.graphics.drawable.Drawable
    public final void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f59002a;
        if (drawable != null) {
            drawable.applyTheme(theme);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f59002a;
        if (drawable != null) {
            return drawable.canApplyTheme();
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable = this.f59002a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        d dVar = this.f58997b;
        dVar.f58993a.draw(canvas);
        if (dVar.f58994b.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.f59002a;
        return drawable != null ? drawable.getAlpha() : this.f58997b.f58993a.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.f59002a;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        int changingConfigurations = super.getChangingConfigurations();
        this.f58997b.getClass();
        return changingConfigurations;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f59002a;
        return drawable != null ? drawable.getColorFilter() : this.f58997b.f58993a.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f59002a == null) {
            return null;
        }
        return new P6.b(1, this.f59002a.getConstantState());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.f59002a;
        return drawable != null ? drawable.getIntrinsicHeight() : this.f58997b.f58993a.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.f59002a;
        return drawable != null ? drawable.getIntrinsicWidth() : this.f58997b.f58993a.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f59002a;
        return drawable != null ? drawable.getOpacity() : this.f58997b.f58993a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        d dVar;
        Drawable drawable = this.f59002a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            dVar = this.f58997b;
            if (eventType == 1 || (xmlPullParser.getDepth() < depth && eventType == 3)) {
                break;
            }
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    TypedArray j10 = H1.b.j(resources, theme, attributeSet, AbstractC5401a.f58989e);
                    int resourceId = j10.getResourceId(0, 0);
                    if (resourceId != 0) {
                        o oVar = new o();
                        ThreadLocal threadLocal = H1.l.f6078a;
                        oVar.f59002a = resources.getDrawable(resourceId, theme);
                        new n(oVar.f59002a.getConstantState());
                        oVar.f59058f = false;
                        oVar.setCallback(this.f59001f);
                        o oVar2 = dVar.f58993a;
                        if (oVar2 != null) {
                            oVar2.setCallback(null);
                        }
                        dVar.f58993a = oVar;
                    }
                    j10.recycle();
                } else if (Param.TARGET.equals(name)) {
                    TypedArray obtainAttributes = resources.obtainAttributes(attributeSet, AbstractC5401a.f58990f);
                    String string = obtainAttributes.getString(0);
                    int resourceId2 = obtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f58998c;
                        if (context == null) {
                            obtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                        Animator loadAnimator = AnimatorInflater.loadAnimator(context, resourceId2);
                        loadAnimator.setTarget(dVar.f58993a.f59054b.f59041b.f59039o.get(string));
                        if (dVar.f58995c == null) {
                            dVar.f58995c = new ArrayList();
                            dVar.f58996d = new C5263f(0);
                        }
                        dVar.f58995c.add(loadAnimator);
                        dVar.f58996d.put(loadAnimator, string);
                    }
                    obtainAttributes.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
        if (dVar.f58994b == null) {
            dVar.f58994b = new AnimatorSet();
        }
        dVar.f58994b.playTogether(dVar.f58995c);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f59002a;
        return drawable != null ? drawable.isAutoMirrored() : this.f58997b.f58993a.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        Drawable drawable = this.f59002a;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.f58997b.f58994b.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.f59002a;
        return drawable != null ? drawable.isStateful() : this.f58997b.f58993a.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f59002a;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f59002a;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f58997b.f58993a.setBounds(rect);
        }
    }

    @Override // z4.f, android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i10) {
        Drawable drawable = this.f59002a;
        return drawable != null ? drawable.setLevel(i10) : this.f58997b.f58993a.setLevel(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f59002a;
        return drawable != null ? drawable.setState(iArr) : this.f58997b.f58993a.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        Drawable drawable = this.f59002a;
        if (drawable != null) {
            drawable.setAlpha(i10);
        } else {
            this.f58997b.f58993a.setAlpha(i10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z5) {
        Drawable drawable = this.f59002a;
        if (drawable != null) {
            drawable.setAutoMirrored(z5);
        } else {
            this.f58997b.f58993a.setAutoMirrored(z5);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f59002a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f58997b.f58993a.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i10) {
        Drawable drawable = this.f59002a;
        if (drawable != null) {
            drawable.setTint(i10);
        } else {
            this.f58997b.f58993a.setTint(i10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f59002a;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
        } else {
            this.f58997b.f58993a.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f59002a;
        if (drawable != null) {
            drawable.setTintMode(mode);
        } else {
            this.f58997b.f58993a.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z5, boolean z6) {
        Drawable drawable = this.f59002a;
        if (drawable != null) {
            return drawable.setVisible(z5, z6);
        }
        this.f58997b.f58993a.setVisible(z5, z6);
        return super.setVisible(z5, z6);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Drawable drawable = this.f59002a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
            return;
        }
        d dVar = this.f58997b;
        if (dVar.f58994b.isStarted()) {
            return;
        }
        dVar.f58994b.start();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        Drawable drawable = this.f59002a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f58997b.f58994b.end();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        inflate(resources, xmlPullParser, attributeSet, null);
    }
}
