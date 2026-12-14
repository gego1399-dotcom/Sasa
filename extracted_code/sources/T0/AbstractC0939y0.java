package T0;

import A0.AbstractC0069m;
import A0.C0067k;
import M0.C0585d;
import a1.AbstractC1110j;
import a1.C1101a;
import a1.C1108h;
import a1.C1111k;
import a1.C1117q;
import android.R;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Binder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.lifecycle.EnumC1343q;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: T0.y0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC0939y0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Class[] f15495a = {Serializable.class, Parcelable.class, String.class, SparseArray.class, Binder.class, Size.class, SizeF.class};

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0031, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x005d, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final android.view.View a(android.view.View r4, android.view.View r5, int r6) {
        /*
            r0 = 1
            r1 = -1
            r2 = 0
            if (r6 == r0) goto L33
            r0 = 2
            if (r6 == r0) goto L9
            goto L39
        L9:
            int r6 = r4.getNextFocusForwardId()
            if (r6 != r1) goto L10
            goto L39
        L10:
            T0.v r0 = new T0.v
            r1 = 1
            r0.<init>(r6, r1)
            r6 = r2
        L17:
            android.view.View r6 = g(r4, r0, r6)
            if (r6 != 0) goto L32
            if (r4 != r5) goto L20
            goto L32
        L20:
            android.view.ViewParent r6 = r4.getParent()
            if (r6 == 0) goto L31
            boolean r1 = r6 instanceof android.view.View
            if (r1 != 0) goto L2b
            goto L31
        L2b:
            android.view.View r6 = (android.view.View) r6
            r3 = r6
            r6 = r4
            r4 = r3
            goto L17
        L31:
            return r2
        L32:
            return r6
        L33:
            int r6 = r4.getId()
            if (r6 != r1) goto L3a
        L39:
            return r2
        L3a:
            A.g r6 = new A.g
            r0 = 12
            r6.<init>(r0, r5, r4)
            r0 = r2
        L42:
            android.view.View r0 = g(r4, r6, r0)
            if (r0 != 0) goto L5d
            if (r4 != r5) goto L4b
            goto L5d
        L4b:
            android.view.ViewParent r0 = r4.getParent()
            if (r0 == 0) goto L5c
            boolean r1 = r0 instanceof android.view.View
            if (r1 != 0) goto L56
            goto L5c
        L56:
            android.view.View r0 = (android.view.View) r0
            r3 = r0
            r0 = r4
            r4 = r3
            goto L42
        L5c:
            return r2
        L5d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: T0.AbstractC0939y0.a(android.view.View, android.view.View, int):android.view.View");
    }

    public static final C0585d b(AbstractC0891a abstractC0891a, androidx.lifecycle.r rVar) {
        if (rVar.b().compareTo(EnumC1343q.f21740a) > 0) {
            b1 b1Var = new b1(0, abstractC0891a);
            rVar.a(b1Var);
            return new C0585d(9, rVar, b1Var);
        }
        throw new IllegalStateException(("Cannot configure " + abstractC0891a + " to disposeComposition at Lifecycle ON_DESTROY: " + rVar + "is already destroyed").toString());
    }

    public static final void c(S1.f fVar, C1117q c1117q) {
        C1111k c1111k = c1117q.f19669d;
        C1108h c1108h = (C1108h) a1.t.d(c1111k, a1.v.f19732x);
        if (F.a(c1117q)) {
            if (c1108h != null && c1108h.f19627a == 8) {
                return;
            }
            C1101a c1101a = (C1101a) a1.t.d(c1111k, AbstractC1110j.f19652x);
            if (c1101a != null) {
                fVar.b(new S1.c(R.id.accessibilityActionPageUp, c1101a.f19614a));
            }
            C1101a c1101a2 = (C1101a) a1.t.d(c1111k, AbstractC1110j.f19654z);
            if (c1101a2 != null) {
                fVar.b(new S1.c(R.id.accessibilityActionPageDown, c1101a2.f19614a));
            }
            C1101a c1101a3 = (C1101a) a1.t.d(c1111k, AbstractC1110j.f19653y);
            if (c1101a3 != null) {
                fVar.b(new S1.c(R.id.accessibilityActionPageLeft, c1101a3.f19614a));
            }
            C1101a c1101a4 = (C1101a) a1.t.d(c1111k, AbstractC1110j.f19630A);
            if (c1101a4 != null) {
                fVar.b(new S1.c(R.id.accessibilityActionPageRight, c1101a4.f19614a));
            }
        }
    }

    public static final boolean d(Object obj) {
        if (obj instanceof r0.o) {
            r0.o oVar = (r0.o) obj;
            if (oVar.b() == h0.W.f45773c || oVar.b() == h0.W.f45776f || oVar.b() == h0.W.f45774d) {
                Object value = oVar.getValue();
                if (value == null) {
                    return true;
                }
                return d(value);
            }
        } else {
            if ((obj instanceof kotlin.e) && (obj instanceof Serializable)) {
                return false;
            }
            for (int i10 = 0; i10 < 7; i10++) {
                if (f15495a[i10].isInstance(obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final int e(float f6) {
        return ((int) (f6 >= BitmapDescriptorFactory.HUE_RED ? Math.ceil(f6) : Math.floor(f6))) * (-1);
    }

    public static final Q0 f(int i10, ArrayList arrayList) {
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (((Q0) arrayList.get(i11)).f15305a == i10) {
                return (Q0) arrayList.get(i11);
            }
        }
        return null;
    }

    public static final View g(View view, Function1 function1, View view2) {
        View g8;
        if (((Boolean) function1.invoke(view)).booleanValue()) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if (childAt != view2 && (g8 = g(childAt, function1, view2)) != null) {
                return g8;
            }
        }
        return null;
    }

    public static boolean h() {
        try {
            if (AndroidComposeView.f21016w1 == null) {
                AndroidComposeView.f21016w1 = Class.forName("android.os.SystemProperties");
            }
            if (AndroidComposeView.f21017x1 == null) {
                Class cls = AndroidComposeView.f21016w1;
                AndroidComposeView.f21017x1 = cls != null ? cls.getDeclaredMethod("getBoolean", String.class, Boolean.TYPE) : null;
            }
            Method method = AndroidComposeView.f21017x1;
            Object invoke = method != null ? method.invoke(null, "debug.layout", Boolean.FALSE) : null;
            return Intrinsics.areEqual(invoke instanceof Boolean ? (Boolean) invoke : null, Boolean.TRUE);
        } catch (Exception unused) {
            return false;
        }
    }

    public static final d1.J i(C1111k c1111k) {
        Function1 function1;
        ArrayList arrayList = new ArrayList();
        C1101a c1101a = (C1101a) a1.t.d(c1111k, AbstractC1110j.f19632a);
        if (c1101a == null || (function1 = (Function1) c1101a.f19615b) == null || !((Boolean) function1.invoke(arrayList)).booleanValue()) {
            return null;
        }
        return (d1.J) arrayList.get(0);
    }

    public static final boolean j(float[] fArr, float[] fArr2) {
        if (fArr.length < 16 || fArr2.length < 16) {
            return false;
        }
        float f6 = fArr[0];
        float f10 = fArr[1];
        float f11 = fArr[2];
        float f12 = fArr[3];
        float f13 = fArr[4];
        float f14 = fArr[5];
        float f15 = fArr[6];
        float f16 = fArr[7];
        float f17 = fArr[8];
        float f18 = fArr[9];
        float f19 = fArr[10];
        float f20 = fArr[11];
        float f21 = fArr[12];
        float f22 = fArr[13];
        float f23 = fArr[14];
        float f24 = fArr[15];
        float f25 = (f6 * f14) - (f10 * f13);
        float f26 = (f6 * f15) - (f11 * f13);
        float f27 = (f6 * f16) - (f12 * f13);
        float f28 = (f10 * f15) - (f11 * f14);
        float f29 = (f10 * f16) - (f12 * f14);
        float f30 = (f11 * f16) - (f12 * f15);
        float f31 = (f17 * f22) - (f18 * f21);
        float f32 = (f17 * f23) - (f19 * f21);
        float f33 = (f17 * f24) - (f20 * f21);
        float f34 = (f18 * f23) - (f19 * f22);
        float f35 = (f18 * f24) - (f20 * f22);
        float f36 = (f19 * f24) - (f20 * f23);
        float f37 = (f30 * f31) + (((f28 * f33) + ((f27 * f34) + ((f25 * f36) - (f26 * f35)))) - (f29 * f32));
        if (f37 != BitmapDescriptorFactory.HUE_RED) {
            float f38 = 1.0f / f37;
            fArr2[0] = ((f16 * f34) + ((f14 * f36) - (f15 * f35))) * f38;
            fArr2[1] = (((f11 * f35) + ((-f10) * f36)) - (f12 * f34)) * f38;
            fArr2[2] = ((f24 * f28) + ((f22 * f30) - (f23 * f29))) * f38;
            fArr2[3] = (((f19 * f29) + ((-f18) * f30)) - (f20 * f28)) * f38;
            float f39 = -f13;
            fArr2[4] = (((f15 * f33) + (f39 * f36)) - (f16 * f32)) * f38;
            fArr2[5] = ((f12 * f32) + ((f36 * f6) - (f11 * f33))) * f38;
            float f40 = -f21;
            fArr2[6] = (((f23 * f27) + (f40 * f30)) - (f24 * f26)) * f38;
            fArr2[7] = ((f20 * f26) + ((f30 * f17) - (f19 * f27))) * f38;
            fArr2[8] = ((f16 * f31) + ((f13 * f35) - (f14 * f33))) * f38;
            fArr2[9] = (((f33 * f10) + ((-f6) * f35)) - (f12 * f31)) * f38;
            fArr2[10] = ((f24 * f25) + ((f21 * f29) - (f22 * f27))) * f38;
            fArr2[11] = (((f27 * f18) + ((-f17) * f29)) - (f20 * f25)) * f38;
            fArr2[12] = (((f14 * f32) + (f39 * f34)) - (f15 * f31)) * f38;
            fArr2[13] = ((f11 * f31) + ((f6 * f34) - (f10 * f32))) * f38;
            fArr2[14] = (((f22 * f26) + (f40 * f28)) - (f23 * f25)) * f38;
            fArr2[15] = ((f19 * f25) + ((f17 * f28) - (f18 * f26))) * f38;
        }
        return !(f37 == BitmapDescriptorFactory.HUE_RED);
    }

    public static final boolean k(float f6, float f10, C0067k c0067k) {
        float f11 = f6 - 0.005f;
        float f12 = f10 - 0.005f;
        float f13 = f6 + 0.005f;
        float f14 = f10 + 0.005f;
        C0067k a2 = AbstractC0069m.a();
        A0.J[] jArr = A0.J.f237a;
        if (Float.isNaN(f11) || Float.isNaN(f12) || Float.isNaN(f13) || Float.isNaN(f14)) {
            AbstractC0069m.b("Invalid rectangle, make sure no value is NaN");
        }
        if (a2.f310b == null) {
            a2.f310b = new RectF();
        }
        RectF rectF = a2.f310b;
        Intrinsics.checkNotNull(rectF);
        rectF.set(f11, f12, f13, f14);
        Path path = a2.f309a;
        RectF rectF2 = a2.f310b;
        Intrinsics.checkNotNull(rectF2);
        path.addRect(rectF2, Path.Direction.CCW);
        C0067k a10 = AbstractC0069m.a();
        a10.d(c0067k, a2, 1);
        boolean isEmpty = a10.f309a.isEmpty();
        a10.e();
        a2.e();
        return !isEmpty;
    }

    public static final boolean l(float f6, float f10, float f11, float f12, long j10) {
        float f13 = f6 - f11;
        float f14 = f10 - f12;
        float intBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        return ((f14 * f14) / (intBitsToFloat2 * intBitsToFloat2)) + ((f13 * f13) / (intBitsToFloat * intBitsToFloat)) <= 1.0f;
    }

    public static final t1.h m(C0898d0 c0898d0, int i10) {
        Object obj;
        Iterator<T> it = c0898d0.getLayoutNodeToHolder().entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((LayoutNode) ((Map.Entry) obj).getKey()).f20951b == i10) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry != null) {
            return (t1.h) entry.getValue();
        }
        return null;
    }

    public static final String n(Object obj) {
        return (obj.getClass().isAnonymousClass() ? obj.getClass().getName() : obj.getClass().getSimpleName()) + '@' + String.format("%07x", Arrays.copyOf(new Object[]{Integer.valueOf(System.identityHashCode(obj))}, 1));
    }

    public static final String o(int i10) {
        if (i10 == 0) {
            return "android.widget.Button";
        }
        if (i10 == 1) {
            return "android.widget.CheckBox";
        }
        if (i10 == 3) {
            return "android.widget.RadioButton";
        }
        if (i10 == 5) {
            return io.sentry.m1.IMAGE_VIEW_CLASS_NAME;
        }
        if (i10 == 6) {
            return "android.widget.Spinner";
        }
        if (i10 == 7) {
            return "android.widget.NumberPicker";
        }
        return null;
    }
}
