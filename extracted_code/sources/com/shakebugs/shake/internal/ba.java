package com.shakebugs.shake.internal;

import android.R;
import android.app.Activity;
import android.util.Pair;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.flutter.map.constants.Param;
import com.shakebugs.shake.internal.domain.models.TouchEvent;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes4.dex */
public class ba {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC2758k1 f40350a;

    /* renamed from: b, reason: collision with root package name */
    private final ExecutorService f40351b = Executors.newCachedThreadPool();

    /* renamed from: c, reason: collision with root package name */
    private final GestureDetector f40352c = new GestureDetector(AbstractC2792t0.b(), new C(this));

    /* renamed from: d, reason: collision with root package name */
    private final InterfaceC2803w1 f40353d;

    /* renamed from: e, reason: collision with root package name */
    private final b6 f40354e;

    /* renamed from: f, reason: collision with root package name */
    private WeakReference f40355f;

    /* renamed from: g, reason: collision with root package name */
    private String f40356g;

    public ba(InterfaceC2758k1 interfaceC2758k1, InterfaceC2803w1 interfaceC2803w1, b6 b6Var) {
        this.f40350a = interfaceC2758k1;
        this.f40353d = interfaceC2803w1;
        this.f40354e = b6Var;
    }

    public void c() {
        a("#SHAKE_CRASH", "FATAL", C2762l1.a());
    }

    public void d() {
        a("#SHAKE_CRASH", "NON_FATAL", C2762l1.a());
    }

    public List e() {
        return this.f40350a.r();
    }

    public void f() {
        if (this.f40353d.k()) {
            this.f40356g = C2762l1.a();
        }
    }

    private boolean c(MotionEvent motionEvent, View view) {
        return b(motionEvent, view) && view.getVisibility() == 0;
    }

    public TouchEvent b() {
        return a("#SHAKE_INVOKED", "SUBMITTED", C2762l1.a());
    }

    private boolean b(MotionEvent motionEvent, View view) {
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i10 = iArr[0];
        int i11 = iArr[1];
        return rawX > ((float) i10) && rawX < ((float) (view.getWidth() + i10)) && rawY > ((float) i11) && rawY < ((float) (view.getHeight() + i11));
    }

    public void a(MotionEvent motionEvent, Activity activity) {
        if (this.f40353d.k()) {
            this.f40355f = new WeakReference(activity.findViewById(R.id.content));
            this.f40352c.onTouchEvent(motionEvent);
        }
    }

    public TouchEvent a() {
        return a("#SHAKE_INVOKED", "CRASH_SUBMITTED", C2762l1.a());
    }

    private TouchEvent a(String str, String str2, String str3) {
        if (!this.f40353d.k() || t8.b(str3)) {
            return null;
        }
        TouchEvent touchEvent = new TouchEvent();
        touchEvent.setTouchType("Tap");
        touchEvent.setClassName(str);
        touchEvent.setProperty(str2);
        touchEvent.setPropertyType(TouchEvent.PropertyType.NONE);
        touchEvent.setTimestamp(str3);
        a(touchEvent);
        return touchEvent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(MotionEvent motionEvent, String str) {
        q7 K5;
        View a2 = a(motionEvent, (View) this.f40355f.get());
        if (a2 != null) {
            String simpleName = a2.getClass().getSimpleName();
            Pair e10 = ua.e(a2);
            TouchEvent.PropertyType propertyType = (TouchEvent.PropertyType) e10.first;
            String a10 = t8.a((String) e10.second);
            String name = a2.getClass().getName();
            String str2 = "";
            if (name.startsWith("android.widget.FrameLayout") && a10.equals(Param.MAP)) {
                propertyType = TouchEvent.PropertyType.NONE;
                simpleName = "GoogleMap";
                a10 = "";
            }
            if (name.startsWith("android.widget.CalendarView")) {
                propertyType = TouchEvent.PropertyType.NONE;
                simpleName = "CalendarView";
                a10 = "";
            }
            if (name.contains("com.google.android.material.bottomnavigation.BottomNavigationView") || name.contains("android.support.design.widget.BottomNavigationView")) {
                propertyType = TouchEvent.PropertyType.NONE;
                simpleName = "BottomNavigationView";
                a10 = "";
            }
            if (name.contains("com.google.android.material.tabs.TabLayout") || name.contains("android.support.design.widget.TabLayout")) {
                propertyType = TouchEvent.PropertyType.NONE;
                simpleName = "TabView";
            } else {
                str2 = a10;
            }
            if (this.f40354e.a(a2) && propertyType == TouchEvent.PropertyType.TEXT) {
                str2 = "data_redacted";
            }
            TouchEvent touchEvent = new TouchEvent();
            touchEvent.setTouchType(str);
            touchEvent.setClassName(simpleName);
            touchEvent.setProperty(str2);
            touchEvent.setTimestamp(C2762l1.a());
            touchEvent.setPropertyType(propertyType);
            if (AbstractC2792t0.e().isSensitiveDataRedactionEnabled() && (K5 = t7.K()) != null) {
                K5.a(touchEvent);
            }
            a(touchEvent);
        }
    }

    private View a(MotionEvent motionEvent, View view) {
        View a2;
        if (view == null) {
            return null;
        }
        String name = view.getClass().getName();
        String a10 = t8.a((String) ua.e(view).second);
        if (!c(motionEvent, view) || ((!name.equals("android.widget.FrameLayout") || !a10.equals(Param.MAP)) && !name.equals("android.widget.CalendarView") && !name.contains("android.support.design.widget.BottomNavigationView") && !name.equals("android.support.design.widget.TabLayout"))) {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                do {
                    childCount--;
                    if (childCount > -1) {
                        a2 = a(motionEvent, viewGroup.getChildAt(childCount));
                    }
                } while (a2 == null);
                return a2;
            }
            if (!c(motionEvent, view)) {
                return null;
            }
        }
        return view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(TouchEvent touchEvent) {
        this.f40351b.execute(new md.K(23, this, touchEvent, false));
    }
}
