package I4;

import R1.H0;
import R1.n0;
import R1.p0;
import R1.q0;
import R1.r0;
import R1.s0;
import R1.t0;
import R1.u0;
import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.DisplayCutout;
import com.checkout.components.wallet.BuildConfig;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class p implements o {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f7506b = 0;

    static {
        CollectionsKt.z(1, 2, 4, 8, 16, 32, 64, 128);
    }

    public static l a(Activity activity) {
        Rect rect;
        H0 b7;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30) {
            rect = M4.a.a(activity);
        } else if (i10 >= 29) {
            Configuration configuration = activity.getResources().getConfiguration();
            try {
                Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(configuration);
                Object invoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
                Intrinsics.b(invoke, "null cannot be cast to non-null type android.graphics.Rect");
                rect = new Rect((Rect) invoke);
            } catch (IllegalAccessException e10) {
                Log.w("p", e10);
                rect = b(activity);
            } catch (NoSuchFieldException e11) {
                Log.w("p", e11);
                rect = b(activity);
            } catch (NoSuchMethodException e12) {
                Log.w("p", e12);
                rect = b(activity);
            } catch (InvocationTargetException e13) {
                Log.w("p", e13);
                rect = b(activity);
            }
        } else if (i10 >= 28) {
            rect = b(activity);
        } else {
            rect = new Rect();
            Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
            defaultDisplay.getRectSize(rect);
            if (!Qb.a.u(activity)) {
                Point point = new Point();
                Zl.b.z(defaultDisplay, point);
                Resources resources = activity.getResources();
                int identifier = resources.getIdentifier("navigation_bar_height", "dimen", BuildConfig.PLATFORM_TYPE);
                int dimensionPixelSize = identifier > 0 ? resources.getDimensionPixelSize(identifier) : 0;
                int i11 = rect.bottom + dimensionPixelSize;
                if (i11 == point.y) {
                    rect.bottom = i11;
                } else {
                    int i12 = rect.right + dimensionPixelSize;
                    if (i12 == point.x) {
                        rect.right = i12;
                    }
                }
            }
        }
        int i13 = Build.VERSION.SDK_INT;
        if (i13 < 30) {
            b7 = (i13 >= 36 ? new u0() : i13 >= 35 ? new t0() : i13 >= 34 ? new s0() : i13 >= 31 ? new r0() : i13 >= 30 ? new q0() : i13 >= 29 ? new p0() : new n0()).b();
            Intrinsics.c(b7, "{\n            WindowInse…ilder().build()\n        }");
        } else {
            if (i13 < 30) {
                throw new Exception("Incompatible SDK version");
            }
            b7 = M4.a.f10145a.b(activity);
        }
        return new l(new F4.b(rect), b7);
    }

    public static Rect b(Activity activity) {
        Rect rect = new Rect();
        Configuration configuration = activity.getResources().getConfiguration();
        DisplayCutout displayCutout = null;
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            if (Qb.a.u(activity)) {
                Object invoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
                Intrinsics.b(invoke, "null cannot be cast to non-null type android.graphics.Rect");
                rect.set((Rect) invoke);
            } else {
                Object invoke2 = obj.getClass().getDeclaredMethod("getAppBounds", null).invoke(obj, null);
                Intrinsics.b(invoke2, "null cannot be cast to non-null type android.graphics.Rect");
                rect.set((Rect) invoke2);
            }
        } catch (IllegalAccessException e10) {
            Log.w("p", e10);
            activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
        } catch (NoSuchFieldException e11) {
            Log.w("p", e11);
            activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
        } catch (NoSuchMethodException e12) {
            Log.w("p", e12);
            activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
        } catch (InvocationTargetException e13) {
            Log.w("p", e13);
            activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
        }
        Display currentDisplay = activity.getWindowManager().getDefaultDisplay();
        Point point = new Point();
        Intrinsics.c(currentDisplay, "currentDisplay");
        Zl.b.z(currentDisplay, point);
        if (!Qb.a.u(activity)) {
            Resources resources = activity.getResources();
            int identifier = resources.getIdentifier("navigation_bar_height", "dimen", BuildConfig.PLATFORM_TYPE);
            int dimensionPixelSize = identifier > 0 ? resources.getDimensionPixelSize(identifier) : 0;
            int i10 = rect.bottom + dimensionPixelSize;
            if (i10 == point.y) {
                rect.bottom = i10;
            } else {
                int i11 = rect.right + dimensionPixelSize;
                if (i11 == point.x) {
                    rect.right = i11;
                } else if (rect.left == dimensionPixelSize) {
                    rect.left = 0;
                }
            }
        }
        if ((rect.width() < point.x || rect.height() < point.y) && !Qb.a.u(activity)) {
            try {
                Constructor<?> constructor = Class.forName("android.view.DisplayInfo").getConstructor(null);
                constructor.setAccessible(true);
                Object newInstance = constructor.newInstance(null);
                Method declaredMethod = currentDisplay.getClass().getDeclaredMethod("getDisplayInfo", newInstance.getClass());
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(currentDisplay, newInstance);
                Field declaredField2 = newInstance.getClass().getDeclaredField("displayCutout");
                declaredField2.setAccessible(true);
                Object obj2 = declaredField2.get(newInstance);
                if (obj2 instanceof DisplayCutout) {
                    displayCutout = (DisplayCutout) obj2;
                }
            } catch (ClassNotFoundException e14) {
                Log.w("p", e14);
            } catch (IllegalAccessException e15) {
                Log.w("p", e15);
            } catch (InstantiationException e16) {
                Log.w("p", e16);
            } catch (NoSuchFieldException e17) {
                Log.w("p", e17);
            } catch (NoSuchMethodException e18) {
                Log.w("p", e18);
            } catch (InvocationTargetException e19) {
                Log.w("p", e19);
            }
            if (displayCutout != null) {
                if (rect.left == D0.o.x(displayCutout)) {
                    rect.left = 0;
                }
                if (point.x - rect.right == D0.o.y(displayCutout)) {
                    rect.right = D0.o.y(displayCutout) + rect.right;
                }
                if (rect.top == D0.o.z(displayCutout)) {
                    rect.top = 0;
                }
                if (point.y - rect.bottom == D0.o.w(displayCutout)) {
                    rect.bottom = D0.o.w(displayCutout) + rect.bottom;
                }
            }
        }
        return rect;
    }
}
