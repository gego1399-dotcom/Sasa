package R1;

import android.graphics.Rect;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

/* loaded from: classes3.dex */
public final class n0 extends v0 {

    /* renamed from: g, reason: collision with root package name */
    public static Field f13188g = null;

    /* renamed from: h, reason: collision with root package name */
    public static boolean f13189h = false;

    /* renamed from: i, reason: collision with root package name */
    public static Constructor f13190i = null;

    /* renamed from: j, reason: collision with root package name */
    public static boolean f13191j = false;

    /* renamed from: e, reason: collision with root package name */
    public WindowInsets f13192e;

    /* renamed from: f, reason: collision with root package name */
    public I1.b f13193f;

    public n0() {
        this.f13192e = j();
    }

    private static WindowInsets j() {
        if (!f13189h) {
            try {
                f13188g = WindowInsets.class.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException unused) {
            }
            f13189h = true;
        }
        Field field = f13188g;
        if (field != null) {
            try {
                WindowInsets windowInsets = (WindowInsets) field.get(null);
                if (windowInsets != null) {
                    return new WindowInsets(windowInsets);
                }
            } catch (ReflectiveOperationException unused2) {
            }
        }
        if (!f13191j) {
            try {
                f13190i = WindowInsets.class.getConstructor(Rect.class);
            } catch (ReflectiveOperationException unused3) {
            }
            f13191j = true;
        }
        Constructor constructor = f13190i;
        if (constructor != null) {
            try {
                return (WindowInsets) constructor.newInstance(new Rect());
            } catch (ReflectiveOperationException unused4) {
            }
        }
        return null;
    }

    @Override // R1.v0
    public H0 b() {
        a();
        H0 g8 = H0.g(null, this.f13192e);
        I1.b[] bVarArr = this.f13208b;
        E0 e02 = g8.f13098a;
        e02.w(bVarArr);
        e02.z(this.f13193f);
        e02.v(null);
        e02.B(this.f13209c);
        e02.C(this.f13210d);
        return g8;
    }

    @Override // R1.v0
    public void f(I1.b bVar) {
        this.f13193f = bVar;
    }

    @Override // R1.v0
    public void h(I1.b bVar) {
        WindowInsets windowInsets = this.f13192e;
        if (windowInsets != null) {
            this.f13192e = windowInsets.replaceSystemWindowInsets(bVar.f6917a, bVar.f6918b, bVar.f6919c, bVar.f6920d);
        }
    }

    public n0(H0 h02) {
        super(h02);
        this.f13192e = h02.f();
    }
}
