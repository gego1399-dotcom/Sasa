package com.shakebugs.shake.internal;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.opengl.GLSurfaceView;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import com.shakebugs.shake.ShakeInfo;
import com.shakebugs.shake.internal.domain.models.TouchEvent;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public abstract class ua {
    private static TouchEvent.PropertyType a(String str, TouchEvent.PropertyType propertyType) {
        return t8.b(str) ? TouchEvent.PropertyType.NONE : propertyType;
    }

    public static List b(View view) {
        if (!(view instanceof ViewGroup)) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (View view2 : a(view)) {
            if (view2 instanceof GLSurfaceView) {
                arrayList.add((GLSurfaceView) view2);
            }
        }
        return arrayList;
    }

    public static List c(View view) {
        if (!(view instanceof ViewGroup)) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (View view2 : a(view)) {
            if ((view2 instanceof SurfaceView) && !(view2 instanceof GLSurfaceView)) {
                arrayList.add((SurfaceView) view2);
            }
        }
        return arrayList;
    }

    public static List d(View view) {
        if (!(view instanceof ViewGroup)) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (View view2 : a(view)) {
            if (view2 instanceof TextureView) {
                arrayList.add((TextureView) view2);
            }
        }
        return arrayList;
    }

    public static Pair e(View view) {
        TouchEvent.PropertyType propertyType = TouchEvent.PropertyType.NONE;
        ShakeInfo f6 = AbstractC2792t0.f();
        String str = null;
        if (f6 != null && "Android".equals(f6.getPlatform())) {
            try {
                str = view.getResources().getResourceEntryName(view.getId());
                propertyType = a(str, TouchEvent.PropertyType.ID);
            } catch (Exception unused) {
            }
        }
        if (t8.b(str)) {
            str = view.getContentDescription() != null ? view.getContentDescription().toString() : "";
            propertyType = a(str, TouchEvent.PropertyType.CONTENT_DESCRIPTION);
        }
        if (t8.b(str) && (view instanceof TextView)) {
            TextView textView = (TextView) view;
            str = textView.getText().toString();
            TouchEvent.PropertyType a2 = a(str, TouchEvent.PropertyType.TEXT);
            if (t8.b(str) && (view instanceof EditText)) {
                String charSequence = textView.getHint() != null ? textView.getHint().toString() : "";
                propertyType = a(charSequence, TouchEvent.PropertyType.HINT);
                str = charSequence;
            } else {
                propertyType = a2;
            }
        }
        return new Pair(propertyType, str);
    }

    public static int f(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return iArr[0];
    }

    public static int g(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return iArr[1];
    }

    public static boolean h(View view) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
        return rect.intersect(new Rect(0, 0, displayMetrics.widthPixels, displayMetrics.heightPixels));
    }

    public static boolean i(View view) {
        List<View> a2 = a(view.getRootView());
        for (View view2 : a2) {
            int indexOf = a2.indexOf(view2);
            int indexOf2 = a2.indexOf(view);
            if (!a(view2, view) && b(view2, view) && indexOf > indexOf2 && view2.getAlpha() == 1.0d && view2.getBackground() != null) {
                return true;
            }
        }
        return false;
    }

    public static boolean j(View view) {
        return view != null && view.isShown() && h(view) && !i(view);
    }

    public static float a(Context context, float f6) {
        return (context.getResources().getDisplayMetrics().densityDpi / 160.0f) * f6;
    }

    public static List a(View view) {
        if (view == null) {
            return new ArrayList();
        }
        if (!(view instanceof ViewGroup)) {
            return new ArrayList();
        }
        ViewGroup viewGroup = (ViewGroup) view;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
            View childAt = viewGroup.getChildAt(i10);
            arrayList.add(childAt);
            arrayList.addAll(a(childAt));
        }
        return arrayList;
    }

    public static boolean b(View view, View view2) {
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        view.getGlobalVisibleRect(rect);
        view2.getGlobalVisibleRect(rect2);
        return rect.contains(rect2);
    }

    public static boolean a(View view, View view2) {
        return view.findViewById(view2.getId()) != null;
    }

    public static Rect a(View view, ViewGroup viewGroup) {
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        viewGroup.offsetDescendantRectToMyCoords(view, rect);
        return rect;
    }
}
