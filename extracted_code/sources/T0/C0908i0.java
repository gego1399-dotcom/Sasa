package T0;

import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import com.checkout.components.wallet.BuildConfig;
import h1.InterfaceC3528g;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: T0.i0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0908i0 implements InterfaceC0906h0, Aj.j, InterfaceC3528g {

    /* renamed from: b, reason: collision with root package name */
    public static final C0908i0 f15380b = new C0908i0(0);

    /* renamed from: c, reason: collision with root package name */
    public static final C0908i0 f15381c = new C0908i0(1);

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ C0908i0 f15382d = new C0908i0(2);

    /* renamed from: e, reason: collision with root package name */
    public static final g1 f15383e = new g1();

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15384a;

    public /* synthetic */ C0908i0(int i10) {
        this.f15384a = i10;
    }

    @Override // T0.InterfaceC0906h0
    public Rect a(Activity activity) {
        switch (this.f15384a) {
            case 0:
                Rect rect = new Rect();
                Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
                defaultDisplay.getRectSize(rect);
                if (!activity.isInMultiWindowMode()) {
                    Point point = new Point();
                    defaultDisplay.getRealSize(point);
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
                        }
                    }
                }
                return rect;
            default:
                Configuration configuration = activity.getResources().getConfiguration();
                try {
                    Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(configuration);
                    Object invoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
                    Intrinsics.b(invoke, "null cannot be cast to non-null type android.graphics.Rect");
                    return new Rect((Rect) invoke);
                } catch (Exception e10) {
                    if ((e10 instanceof NoSuchFieldException) || (e10 instanceof NoSuchMethodException) || (e10 instanceof IllegalAccessException) || (e10 instanceof InvocationTargetException)) {
                        return C0910j0.f15387a.a(activity);
                    }
                    throw e10;
                }
        }
    }
}
