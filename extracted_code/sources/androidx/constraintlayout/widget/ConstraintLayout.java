package androidx.constraintlayout.widget;

import A1.b;
import A1.c;
import A1.d;
import A1.f;
import A1.g;
import A1.m;
import A1.n;
import A1.o;
import A1.q;
import Y.i;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.button.MaterialButton;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.oppwa.mobile.connect.BuildConfig;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParserException;
import y1.e;
import y1.h;

/* loaded from: classes3.dex */
public class ConstraintLayout extends ViewGroup {

    /* renamed from: a, reason: collision with root package name */
    public final SparseArray f21116a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f21117b;

    /* renamed from: c, reason: collision with root package name */
    public final e f21118c;

    /* renamed from: d, reason: collision with root package name */
    public int f21119d;

    /* renamed from: e, reason: collision with root package name */
    public int f21120e;

    /* renamed from: f, reason: collision with root package name */
    public int f21121f;

    /* renamed from: g, reason: collision with root package name */
    public int f21122g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f21123h;

    /* renamed from: i, reason: collision with root package name */
    public int f21124i;

    /* renamed from: j, reason: collision with root package name */
    public m f21125j;

    /* renamed from: k, reason: collision with root package name */
    public i f21126k;

    /* renamed from: l, reason: collision with root package name */
    public int f21127l;
    public HashMap m;
    public final SparseArray n;

    /* renamed from: o, reason: collision with root package name */
    public final A1.e f21128o;

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f21116a = new SparseArray();
        this.f21117b = new ArrayList(4);
        this.f21118c = new e();
        this.f21119d = 0;
        this.f21120e = 0;
        this.f21121f = Integer.MAX_VALUE;
        this.f21122g = Integer.MAX_VALUE;
        this.f21123h = true;
        this.f21124i = 263;
        this.f21125j = null;
        this.f21126k = null;
        this.f21127l = -1;
        this.m = new HashMap();
        this.n = new SparseArray();
        this.f21128o = new A1.e(this);
        c(attributeSet, 0);
    }

    public static d a() {
        d dVar = new d(-2, -2);
        dVar.f372a = -1;
        dVar.f374b = -1;
        dVar.f375c = -1.0f;
        dVar.f376d = -1;
        dVar.f378e = -1;
        dVar.f380f = -1;
        dVar.f382g = -1;
        dVar.f384h = -1;
        dVar.f386i = -1;
        dVar.f388j = -1;
        dVar.f390k = -1;
        dVar.f392l = -1;
        dVar.m = -1;
        dVar.n = 0;
        dVar.f393o = BitmapDescriptorFactory.HUE_RED;
        dVar.f394p = -1;
        dVar.f395q = -1;
        dVar.f396r = -1;
        dVar.f397s = -1;
        dVar.f398t = -1;
        dVar.u = -1;
        dVar.f399v = -1;
        dVar.f400w = -1;
        dVar.f401x = -1;
        dVar.f402y = -1;
        dVar.f403z = 0.5f;
        dVar.f346A = 0.5f;
        dVar.f347B = null;
        dVar.f348C = 1;
        dVar.f349D = -1.0f;
        dVar.f350E = -1.0f;
        dVar.f351F = 0;
        dVar.f352G = 0;
        dVar.f353H = 0;
        dVar.f354I = 0;
        dVar.f355J = 0;
        dVar.f356K = 0;
        dVar.f357L = 0;
        dVar.f358M = 0;
        dVar.f359N = 1.0f;
        dVar.f360O = 1.0f;
        dVar.f361P = -1;
        dVar.f362Q = -1;
        dVar.f363R = -1;
        dVar.f364S = false;
        dVar.f365T = false;
        dVar.f366U = null;
        dVar.f367V = true;
        dVar.f368W = true;
        dVar.f369X = false;
        dVar.f370Y = false;
        dVar.f371Z = false;
        dVar.f373a0 = -1;
        dVar.b0 = -1;
        dVar.c0 = -1;
        dVar.f377d0 = -1;
        dVar.f379e0 = -1;
        dVar.f381f0 = -1;
        dVar.f383g0 = 0.5f;
        dVar.f391k0 = new y1.d();
        return dVar;
    }

    private int getPaddingWidth() {
        int max = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int max2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        return max2 > 0 ? max2 : max;
    }

    public final y1.d b(View view) {
        if (view == this) {
            return this.f21118c;
        }
        if (view == null) {
            return null;
        }
        return ((d) view.getLayoutParams()).f391k0;
    }

    public final void c(AttributeSet attributeSet, int i10) {
        e eVar = this.f21118c;
        eVar.f58079U = this;
        A1.e eVar2 = this.f21128o;
        eVar.f58112g0 = eVar2;
        eVar.f58111f0.f17176g = eVar2;
        this.f21116a.put(getId(), this);
        this.f21125j = null;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, q.f509b, i10, 0);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = obtainStyledAttributes.getIndex(i11);
                if (index == 9) {
                    this.f21119d = obtainStyledAttributes.getDimensionPixelOffset(index, this.f21119d);
                } else if (index == 10) {
                    this.f21120e = obtainStyledAttributes.getDimensionPixelOffset(index, this.f21120e);
                } else if (index == 7) {
                    this.f21121f = obtainStyledAttributes.getDimensionPixelOffset(index, this.f21121f);
                } else if (index == 8) {
                    this.f21122g = obtainStyledAttributes.getDimensionPixelOffset(index, this.f21122g);
                } else if (index == 89) {
                    this.f21124i = obtainStyledAttributes.getInt(index, this.f21124i);
                } else if (index == 38) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            d(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.f21126k = null;
                        }
                    }
                } else if (index == 18) {
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, 0);
                    try {
                        m mVar = new m();
                        this.f21125j = mVar;
                        mVar.e(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.f21125j = null;
                    }
                    this.f21127l = resourceId2;
                }
            }
            obtainStyledAttributes.recycle();
        }
        int i12 = this.f21124i;
        eVar.f58121p0 = i12;
        x1.e.f57333p = (i12 & 256) == 256;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof d;
    }

    public final void d(int i10) {
        String str;
        Context context = getContext();
        i iVar = new i();
        iVar.f18534a = new SparseArray();
        iVar.f18535b = new SparseArray();
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            f fVar = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                iVar.P0(context, xml);
                                break;
                            } else {
                                break;
                            }
                        case 80204913:
                            if (name.equals("State")) {
                                fVar = new f(context, xml);
                                ((SparseArray) iVar.f18534a).put(fVar.f411a, fVar);
                                break;
                            } else {
                                break;
                            }
                        case 1382829617:
                            str = "StateSet";
                            name.equals(str);
                            break;
                        case 1657696882:
                            str = "layoutDescription";
                            name.equals(str);
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                g gVar = new g(context, xml);
                                if (fVar != null) {
                                    fVar.f412b.add(gVar);
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                break;
                            }
                    }
                }
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
        this.f21126k = iVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList arrayList = this.f21117b;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i10 = 0; i10 < size; i10++) {
                ((b) arrayList.get(i10)).getClass();
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            int childCount = getChildCount();
            float width = getWidth();
            float height = getHeight();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] split = ((String) tag).split(",");
                    if (split.length == 4) {
                        int parseInt = Integer.parseInt(split[0]);
                        int parseInt2 = Integer.parseInt(split[1]);
                        int parseInt3 = Integer.parseInt(split[2]);
                        int i12 = (int) ((parseInt / 1080.0f) * width);
                        int i13 = (int) ((parseInt2 / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f6 = i12;
                        float f10 = i13;
                        float f11 = i12 + ((int) ((parseInt3 / 1080.0f) * width));
                        canvas.drawLine(f6, f10, f11, f10, paint);
                        float parseInt4 = i13 + ((int) ((Integer.parseInt(split[3]) / 1920.0f) * height));
                        canvas.drawLine(f11, f10, f11, parseInt4, paint);
                        canvas.drawLine(f11, parseInt4, f6, parseInt4, paint);
                        canvas.drawLine(f6, parseInt4, f6, f10, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f6, f10, f11, parseInt4, paint);
                        canvas.drawLine(f6, parseInt4, f11, f10, paint);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final void forceLayout() {
        this.f21123h = true;
        super.forceLayout();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return a();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        int i10;
        Context context = getContext();
        d dVar = new d(context, attributeSet);
        dVar.f372a = -1;
        dVar.f374b = -1;
        dVar.f375c = -1.0f;
        dVar.f376d = -1;
        dVar.f378e = -1;
        dVar.f380f = -1;
        dVar.f382g = -1;
        dVar.f384h = -1;
        dVar.f386i = -1;
        dVar.f388j = -1;
        dVar.f390k = -1;
        dVar.f392l = -1;
        dVar.m = -1;
        dVar.n = 0;
        dVar.f393o = BitmapDescriptorFactory.HUE_RED;
        dVar.f394p = -1;
        dVar.f395q = -1;
        dVar.f396r = -1;
        dVar.f397s = -1;
        dVar.f398t = -1;
        dVar.u = -1;
        dVar.f399v = -1;
        dVar.f400w = -1;
        dVar.f401x = -1;
        dVar.f402y = -1;
        dVar.f403z = 0.5f;
        dVar.f346A = 0.5f;
        dVar.f347B = null;
        dVar.f348C = 1;
        dVar.f349D = -1.0f;
        dVar.f350E = -1.0f;
        dVar.f351F = 0;
        dVar.f352G = 0;
        dVar.f353H = 0;
        dVar.f354I = 0;
        dVar.f355J = 0;
        dVar.f356K = 0;
        dVar.f357L = 0;
        dVar.f358M = 0;
        dVar.f359N = 1.0f;
        dVar.f360O = 1.0f;
        dVar.f361P = -1;
        dVar.f362Q = -1;
        dVar.f363R = -1;
        dVar.f364S = false;
        dVar.f365T = false;
        dVar.f366U = null;
        dVar.f367V = true;
        dVar.f368W = true;
        dVar.f369X = false;
        dVar.f370Y = false;
        dVar.f371Z = false;
        dVar.f373a0 = -1;
        dVar.b0 = -1;
        dVar.c0 = -1;
        dVar.f377d0 = -1;
        dVar.f379e0 = -1;
        dVar.f381f0 = -1;
        dVar.f383g0 = 0.5f;
        dVar.f391k0 = new y1.d();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q.f509b);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i11 = 0; i11 < indexCount; i11++) {
            int index = obtainStyledAttributes.getIndex(i11);
            int i12 = c.f345a.get(index);
            switch (i12) {
                case 1:
                    dVar.f363R = obtainStyledAttributes.getInt(index, dVar.f363R);
                    break;
                case 2:
                    int resourceId = obtainStyledAttributes.getResourceId(index, dVar.m);
                    dVar.m = resourceId;
                    if (resourceId == -1) {
                        dVar.m = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    dVar.n = obtainStyledAttributes.getDimensionPixelSize(index, dVar.n);
                    break;
                case 4:
                    float f6 = obtainStyledAttributes.getFloat(index, dVar.f393o) % 360.0f;
                    dVar.f393o = f6;
                    if (f6 < BitmapDescriptorFactory.HUE_RED) {
                        dVar.f393o = (360.0f - f6) % 360.0f;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    dVar.f372a = obtainStyledAttributes.getDimensionPixelOffset(index, dVar.f372a);
                    break;
                case 6:
                    dVar.f374b = obtainStyledAttributes.getDimensionPixelOffset(index, dVar.f374b);
                    break;
                case 7:
                    dVar.f375c = obtainStyledAttributes.getFloat(index, dVar.f375c);
                    break;
                case 8:
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, dVar.f376d);
                    dVar.f376d = resourceId2;
                    if (resourceId2 == -1) {
                        dVar.f376d = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    int resourceId3 = obtainStyledAttributes.getResourceId(index, dVar.f378e);
                    dVar.f378e = resourceId3;
                    if (resourceId3 == -1) {
                        dVar.f378e = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 10:
                    int resourceId4 = obtainStyledAttributes.getResourceId(index, dVar.f380f);
                    dVar.f380f = resourceId4;
                    if (resourceId4 == -1) {
                        dVar.f380f = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    int resourceId5 = obtainStyledAttributes.getResourceId(index, dVar.f382g);
                    dVar.f382g = resourceId5;
                    if (resourceId5 == -1) {
                        dVar.f382g = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    int resourceId6 = obtainStyledAttributes.getResourceId(index, dVar.f384h);
                    dVar.f384h = resourceId6;
                    if (resourceId6 == -1) {
                        dVar.f384h = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    int resourceId7 = obtainStyledAttributes.getResourceId(index, dVar.f386i);
                    dVar.f386i = resourceId7;
                    if (resourceId7 == -1) {
                        dVar.f386i = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    int resourceId8 = obtainStyledAttributes.getResourceId(index, dVar.f388j);
                    dVar.f388j = resourceId8;
                    if (resourceId8 == -1) {
                        dVar.f388j = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    int resourceId9 = obtainStyledAttributes.getResourceId(index, dVar.f390k);
                    dVar.f390k = resourceId9;
                    if (resourceId9 == -1) {
                        dVar.f390k = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    int resourceId10 = obtainStyledAttributes.getResourceId(index, dVar.f392l);
                    dVar.f392l = resourceId10;
                    if (resourceId10 == -1) {
                        dVar.f392l = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    int resourceId11 = obtainStyledAttributes.getResourceId(index, dVar.f394p);
                    dVar.f394p = resourceId11;
                    if (resourceId11 == -1) {
                        dVar.f394p = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 18:
                    int resourceId12 = obtainStyledAttributes.getResourceId(index, dVar.f395q);
                    dVar.f395q = resourceId12;
                    if (resourceId12 == -1) {
                        dVar.f395q = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 19:
                    int resourceId13 = obtainStyledAttributes.getResourceId(index, dVar.f396r);
                    dVar.f396r = resourceId13;
                    if (resourceId13 == -1) {
                        dVar.f396r = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 20:
                    int resourceId14 = obtainStyledAttributes.getResourceId(index, dVar.f397s);
                    dVar.f397s = resourceId14;
                    if (resourceId14 == -1) {
                        dVar.f397s = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 21:
                    dVar.f398t = obtainStyledAttributes.getDimensionPixelSize(index, dVar.f398t);
                    break;
                case 22:
                    dVar.u = obtainStyledAttributes.getDimensionPixelSize(index, dVar.u);
                    break;
                case 23:
                    dVar.f399v = obtainStyledAttributes.getDimensionPixelSize(index, dVar.f399v);
                    break;
                case BuildConfig.MIN_SDK_VERSION /* 24 */:
                    dVar.f400w = obtainStyledAttributes.getDimensionPixelSize(index, dVar.f400w);
                    break;
                case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                    dVar.f401x = obtainStyledAttributes.getDimensionPixelSize(index, dVar.f401x);
                    break;
                case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                    dVar.f402y = obtainStyledAttributes.getDimensionPixelSize(index, dVar.f402y);
                    break;
                case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                    dVar.f364S = obtainStyledAttributes.getBoolean(index, dVar.f364S);
                    break;
                case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                    dVar.f365T = obtainStyledAttributes.getBoolean(index, dVar.f365T);
                    break;
                case AvailableCode.HMS_IS_SPOOF /* 29 */:
                    dVar.f403z = obtainStyledAttributes.getFloat(index, dVar.f403z);
                    break;
                case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
                    dVar.f346A = obtainStyledAttributes.getFloat(index, dVar.f346A);
                    break;
                case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
                    int i13 = obtainStyledAttributes.getInt(index, 0);
                    dVar.f353H = i13;
                    if (i13 == 1) {
                        Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                        break;
                    } else {
                        break;
                    }
                case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
                    int i14 = obtainStyledAttributes.getInt(index, 0);
                    dVar.f354I = i14;
                    if (i14 == 1) {
                        Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                        break;
                    } else {
                        break;
                    }
                case BuildConfig.TARGET_SDK_VERSION /* 33 */:
                    try {
                        dVar.f355J = obtainStyledAttributes.getDimensionPixelSize(index, dVar.f355J);
                        break;
                    } catch (Exception unused) {
                        if (obtainStyledAttributes.getInt(index, dVar.f355J) == -2) {
                            dVar.f355J = -2;
                            break;
                        } else {
                            break;
                        }
                    }
                case 34:
                    try {
                        dVar.f357L = obtainStyledAttributes.getDimensionPixelSize(index, dVar.f357L);
                        break;
                    } catch (Exception unused2) {
                        if (obtainStyledAttributes.getInt(index, dVar.f357L) == -2) {
                            dVar.f357L = -2;
                            break;
                        } else {
                            break;
                        }
                    }
                case 35:
                    dVar.f359N = Math.max(BitmapDescriptorFactory.HUE_RED, obtainStyledAttributes.getFloat(index, dVar.f359N));
                    dVar.f353H = 2;
                    break;
                case 36:
                    try {
                        dVar.f356K = obtainStyledAttributes.getDimensionPixelSize(index, dVar.f356K);
                        break;
                    } catch (Exception unused3) {
                        if (obtainStyledAttributes.getInt(index, dVar.f356K) == -2) {
                            dVar.f356K = -2;
                            break;
                        } else {
                            break;
                        }
                    }
                case 37:
                    try {
                        dVar.f358M = obtainStyledAttributes.getDimensionPixelSize(index, dVar.f358M);
                        break;
                    } catch (Exception unused4) {
                        if (obtainStyledAttributes.getInt(index, dVar.f358M) == -2) {
                            dVar.f358M = -2;
                            break;
                        } else {
                            break;
                        }
                    }
                case 38:
                    dVar.f360O = Math.max(BitmapDescriptorFactory.HUE_RED, obtainStyledAttributes.getFloat(index, dVar.f360O));
                    dVar.f354I = 2;
                    break;
                default:
                    switch (i12) {
                        case 44:
                            String string = obtainStyledAttributes.getString(index);
                            dVar.f347B = string;
                            dVar.f348C = -1;
                            if (string != null) {
                                int length = string.length();
                                int indexOf = dVar.f347B.indexOf(44);
                                if (indexOf <= 0 || indexOf >= length - 1) {
                                    i10 = 0;
                                } else {
                                    String substring = dVar.f347B.substring(0, indexOf);
                                    if (substring.equalsIgnoreCase("W")) {
                                        dVar.f348C = 0;
                                    } else if (substring.equalsIgnoreCase("H")) {
                                        dVar.f348C = 1;
                                    }
                                    i10 = indexOf + 1;
                                }
                                int indexOf2 = dVar.f347B.indexOf(58);
                                if (indexOf2 < 0 || indexOf2 >= length - 1) {
                                    String substring2 = dVar.f347B.substring(i10);
                                    if (substring2.length() > 0) {
                                        Float.parseFloat(substring2);
                                        break;
                                    } else {
                                        break;
                                    }
                                } else {
                                    String substring3 = dVar.f347B.substring(i10, indexOf2);
                                    String substring4 = dVar.f347B.substring(indexOf2 + 1);
                                    if (substring3.length() > 0 && substring4.length() > 0) {
                                        try {
                                            float parseFloat = Float.parseFloat(substring3);
                                            float parseFloat2 = Float.parseFloat(substring4);
                                            if (parseFloat > BitmapDescriptorFactory.HUE_RED && parseFloat2 > BitmapDescriptorFactory.HUE_RED) {
                                                if (dVar.f348C == 1) {
                                                    Math.abs(parseFloat2 / parseFloat);
                                                    break;
                                                } else {
                                                    Math.abs(parseFloat / parseFloat2);
                                                    break;
                                                }
                                            }
                                        } catch (NumberFormatException unused5) {
                                            break;
                                        }
                                    }
                                }
                            } else {
                                break;
                            }
                            break;
                        case 45:
                            dVar.f349D = obtainStyledAttributes.getFloat(index, dVar.f349D);
                            break;
                        case 46:
                            dVar.f350E = obtainStyledAttributes.getFloat(index, dVar.f350E);
                            break;
                        case 47:
                            dVar.f351F = obtainStyledAttributes.getInt(index, 0);
                            break;
                        case 48:
                            dVar.f352G = obtainStyledAttributes.getInt(index, 0);
                            break;
                        case 49:
                            dVar.f361P = obtainStyledAttributes.getDimensionPixelOffset(index, dVar.f361P);
                            break;
                        case 50:
                            dVar.f362Q = obtainStyledAttributes.getDimensionPixelOffset(index, dVar.f362Q);
                            break;
                        case 51:
                            dVar.f366U = obtainStyledAttributes.getString(index);
                            break;
                    }
            }
        }
        obtainStyledAttributes.recycle();
        dVar.a();
        return dVar;
    }

    public int getMaxHeight() {
        return this.f21122g;
    }

    public int getMaxWidth() {
        return this.f21121f;
    }

    public int getMinHeight() {
        return this.f21120e;
    }

    public int getMinWidth() {
        return this.f21119d;
    }

    public int getOptimizationLevel() {
        return this.f21118c.f58121p0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z5, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        boolean isInEditMode = isInEditMode();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            d dVar = (d) childAt.getLayoutParams();
            y1.d dVar2 = dVar.f391k0;
            if (childAt.getVisibility() != 8 || dVar.f370Y || dVar.f371Z || isInEditMode) {
                int m = dVar2.m();
                int n = dVar2.n();
                childAt.layout(m, n, dVar2.l() + m, dVar2.i() + n);
            }
        }
        ArrayList arrayList = this.f21117b;
        int size = arrayList.size();
        if (size > 0) {
            for (int i15 = 0; i15 < size; i15++) {
                ((b) arrayList.get(i15)).getClass();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:261:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x06e2  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0723  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x075e  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0769  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0792  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0797  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x07a7  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x081a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0825  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x0985  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x09a2  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x0a83  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x0d23  */
    /* JADX WARN: Removed duplicated region for block: B:471:0x0d26  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x0a88  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x0b03  */
    /* JADX WARN: Removed duplicated region for block: B:512:0x0b08  */
    /* JADX WARN: Removed duplicated region for block: B:618:0x0ce6  */
    /* JADX WARN: Removed duplicated region for block: B:620:0x0ce8  */
    /* JADX WARN: Removed duplicated region for block: B:685:0x0a77  */
    /* JADX WARN: Removed duplicated region for block: B:709:0x07a2  */
    /* JADX WARN: Removed duplicated region for block: B:710:0x0794  */
    /* JADX WARN: Removed duplicated region for block: B:711:0x076c  */
    /* JADX WARN: Removed duplicated region for block: B:712:0x0761  */
    /* JADX WARN: Removed duplicated region for block: B:721:0x070d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onMeasure(int r41, int r42) {
        /*
            Method dump skipped, instructions count: 3371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        y1.d b7 = b(view);
        if ((view instanceof o) && !(b7 instanceof h)) {
            d dVar = (d) view.getLayoutParams();
            h hVar = new h();
            dVar.f391k0 = hVar;
            dVar.f370Y = true;
            hVar.B(dVar.f363R);
        }
        if (view instanceof b) {
            b bVar = (b) view;
            bVar.g();
            ((d) view.getLayoutParams()).f371Z = true;
            ArrayList arrayList = this.f21117b;
            if (!arrayList.contains(bVar)) {
                arrayList.add(bVar);
            }
        }
        this.f21116a.put(view.getId(), view);
        this.f21123h = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f21116a.remove(view.getId());
        y1.d b7 = b(view);
        this.f21118c.f58109d0.remove(b7);
        b7.f58067I = null;
        this.f21117b.remove(view);
        this.f21123h = true;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.f21123h = true;
        super.requestLayout();
    }

    public void setConstraintSet(m mVar) {
        this.f21125j = mVar;
    }

    @Override // android.view.View
    public void setId(int i10) {
        int id2 = getId();
        SparseArray sparseArray = this.f21116a;
        sparseArray.remove(id2);
        super.setId(i10);
        sparseArray.put(getId(), this);
    }

    public void setMaxHeight(int i10) {
        if (i10 == this.f21122g) {
            return;
        }
        this.f21122g = i10;
        requestLayout();
    }

    public void setMaxWidth(int i10) {
        if (i10 == this.f21121f) {
            return;
        }
        this.f21121f = i10;
        requestLayout();
    }

    public void setMinHeight(int i10) {
        if (i10 == this.f21120e) {
            return;
        }
        this.f21120e = i10;
        requestLayout();
    }

    public void setMinWidth(int i10) {
        if (i10 == this.f21119d) {
            return;
        }
        this.f21119d = i10;
        requestLayout();
    }

    public void setOnConstraintsChanged(n nVar) {
        i iVar = this.f21126k;
        if (iVar != null) {
            iVar.getClass();
        }
    }

    public void setOptimizationLevel(int i10) {
        this.f21124i = i10;
        this.f21118c.f58121p0 = i10;
        x1.e.f57333p = (i10 & 256) == 256;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f21116a = new SparseArray();
        this.f21117b = new ArrayList(4);
        this.f21118c = new e();
        this.f21119d = 0;
        this.f21120e = 0;
        this.f21121f = Integer.MAX_VALUE;
        this.f21122g = Integer.MAX_VALUE;
        this.f21123h = true;
        this.f21124i = 263;
        this.f21125j = null;
        this.f21126k = null;
        this.f21127l = -1;
        this.m = new HashMap();
        this.n = new SparseArray();
        this.f21128o = new A1.e(this);
        c(attributeSet, i10);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        d dVar = new d(layoutParams);
        dVar.f372a = -1;
        dVar.f374b = -1;
        dVar.f375c = -1.0f;
        dVar.f376d = -1;
        dVar.f378e = -1;
        dVar.f380f = -1;
        dVar.f382g = -1;
        dVar.f384h = -1;
        dVar.f386i = -1;
        dVar.f388j = -1;
        dVar.f390k = -1;
        dVar.f392l = -1;
        dVar.m = -1;
        dVar.n = 0;
        dVar.f393o = BitmapDescriptorFactory.HUE_RED;
        dVar.f394p = -1;
        dVar.f395q = -1;
        dVar.f396r = -1;
        dVar.f397s = -1;
        dVar.f398t = -1;
        dVar.u = -1;
        dVar.f399v = -1;
        dVar.f400w = -1;
        dVar.f401x = -1;
        dVar.f402y = -1;
        dVar.f403z = 0.5f;
        dVar.f346A = 0.5f;
        dVar.f347B = null;
        dVar.f348C = 1;
        dVar.f349D = -1.0f;
        dVar.f350E = -1.0f;
        dVar.f351F = 0;
        dVar.f352G = 0;
        dVar.f353H = 0;
        dVar.f354I = 0;
        dVar.f355J = 0;
        dVar.f356K = 0;
        dVar.f357L = 0;
        dVar.f358M = 0;
        dVar.f359N = 1.0f;
        dVar.f360O = 1.0f;
        dVar.f361P = -1;
        dVar.f362Q = -1;
        dVar.f363R = -1;
        dVar.f364S = false;
        dVar.f365T = false;
        dVar.f366U = null;
        dVar.f367V = true;
        dVar.f368W = true;
        dVar.f369X = false;
        dVar.f370Y = false;
        dVar.f371Z = false;
        dVar.f373a0 = -1;
        dVar.b0 = -1;
        dVar.c0 = -1;
        dVar.f377d0 = -1;
        dVar.f379e0 = -1;
        dVar.f381f0 = -1;
        dVar.f383g0 = 0.5f;
        dVar.f391k0 = new y1.d();
        return dVar;
    }
}
