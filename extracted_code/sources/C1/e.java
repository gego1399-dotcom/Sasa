package C1;

import Rh.C;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public final class e extends ViewGroup.MarginLayoutParams {

    /* renamed from: a, reason: collision with root package name */
    public b f2212a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f2213b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2214c;

    /* renamed from: d, reason: collision with root package name */
    public final int f2215d;

    /* renamed from: e, reason: collision with root package name */
    public final int f2216e;

    /* renamed from: f, reason: collision with root package name */
    public final int f2217f;

    /* renamed from: g, reason: collision with root package name */
    public final int f2218g;

    /* renamed from: h, reason: collision with root package name */
    public int f2219h;

    /* renamed from: i, reason: collision with root package name */
    public int f2220i;

    /* renamed from: j, reason: collision with root package name */
    public int f2221j;

    /* renamed from: k, reason: collision with root package name */
    public View f2222k;

    /* renamed from: l, reason: collision with root package name */
    public View f2223l;
    public boolean m;
    public boolean n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f2224o;

    /* renamed from: p, reason: collision with root package name */
    public final Rect f2225p;

    public e() {
        super(-2, -2);
        this.f2213b = false;
        this.f2214c = 0;
        this.f2215d = 0;
        this.f2216e = -1;
        this.f2217f = -1;
        this.f2218g = 0;
        this.f2219h = 0;
        this.f2225p = new Rect();
    }

    public final boolean a(int i10) {
        if (i10 == 0) {
            return this.m;
        }
        if (i10 != 1) {
            return false;
        }
        return this.n;
    }

    public e(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b bVar;
        this.f2213b = false;
        this.f2214c = 0;
        this.f2215d = 0;
        this.f2216e = -1;
        this.f2217f = -1;
        this.f2218g = 0;
        this.f2219h = 0;
        this.f2225p = new Rect();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, B1.a.f1408b);
        this.f2214c = obtainStyledAttributes.getInteger(0, 0);
        this.f2217f = obtainStyledAttributes.getResourceId(1, -1);
        this.f2215d = obtainStyledAttributes.getInteger(2, 0);
        this.f2216e = obtainStyledAttributes.getInteger(6, -1);
        this.f2218g = obtainStyledAttributes.getInt(5, 0);
        this.f2219h = obtainStyledAttributes.getInt(4, 0);
        boolean hasValue = obtainStyledAttributes.hasValue(3);
        this.f2213b = hasValue;
        if (hasValue) {
            String string = obtainStyledAttributes.getString(3);
            String str = CoordinatorLayout.f21129t;
            if (TextUtils.isEmpty(string)) {
                bVar = null;
            } else {
                if (string.startsWith(".")) {
                    string = context.getPackageName() + string;
                } else if (string.indexOf(46) < 0) {
                    String str2 = CoordinatorLayout.f21129t;
                    if (!TextUtils.isEmpty(str2)) {
                        string = str2 + '.' + string;
                    }
                }
                try {
                    ThreadLocal threadLocal = CoordinatorLayout.f21130v;
                    Map map = (Map) threadLocal.get();
                    if (map == null) {
                        map = new HashMap();
                        threadLocal.set(map);
                    }
                    Constructor<?> constructor = (Constructor) map.get(string);
                    if (constructor == null) {
                        constructor = Class.forName(string, false, context.getClassLoader()).getConstructor(CoordinatorLayout.u);
                        constructor.setAccessible(true);
                        map.put(string, constructor);
                    }
                    bVar = (b) constructor.newInstance(context, attributeSet);
                } catch (Exception e10) {
                    throw new RuntimeException(C.p("Could not inflate Behavior subclass ", string), e10);
                }
            }
            this.f2212a = bVar;
        }
        obtainStyledAttributes.recycle();
        b bVar2 = this.f2212a;
        if (bVar2 != null) {
            bVar2.g(this);
        }
    }

    public e(e eVar) {
        super((ViewGroup.MarginLayoutParams) eVar);
        this.f2213b = false;
        this.f2214c = 0;
        this.f2215d = 0;
        this.f2216e = -1;
        this.f2217f = -1;
        this.f2218g = 0;
        this.f2219h = 0;
        this.f2225p = new Rect();
    }

    public e(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.f2213b = false;
        this.f2214c = 0;
        this.f2215d = 0;
        this.f2216e = -1;
        this.f2217f = -1;
        this.f2218g = 0;
        this.f2219h = 0;
        this.f2225p = new Rect();
    }

    public e(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f2213b = false;
        this.f2214c = 0;
        this.f2215d = 0;
        this.f2216e = -1;
        this.f2217f = -1;
        this.f2218g = 0;
        this.f2219h = 0;
        this.f2225p = new Rect();
    }
}
