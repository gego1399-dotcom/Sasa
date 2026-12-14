package y4;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import qd.AbstractC4660e;

/* loaded from: classes3.dex */
public class K extends AbstractC4660e {

    /* renamed from: d, reason: collision with root package name */
    public static boolean f58251d = true;

    /* renamed from: e, reason: collision with root package name */
    public static boolean f58252e = true;

    /* renamed from: f, reason: collision with root package name */
    public static boolean f58253f = true;

    /* renamed from: g, reason: collision with root package name */
    public static boolean f58254g = true;

    @Override // qd.AbstractC4660e
    public void l(View view, int i10) {
        if (Build.VERSION.SDK_INT == 28) {
            super.l(view, i10);
        } else if (f58254g) {
            try {
                J.a(view, i10);
            } catch (NoSuchMethodError unused) {
                f58254g = false;
            }
        }
    }

    public void n(View view, int i10, int i11, int i12, int i13) {
        if (f58253f) {
            try {
                I.a(view, i10, i11, i12, i13);
            } catch (NoSuchMethodError unused) {
                f58253f = false;
            }
        }
    }

    public void o(View view, Matrix matrix) {
        if (f58251d) {
            try {
                H.b(view, matrix);
            } catch (NoSuchMethodError unused) {
                f58251d = false;
            }
        }
    }

    public void p(View view, Matrix matrix) {
        if (f58252e) {
            try {
                H.c(view, matrix);
            } catch (NoSuchMethodError unused) {
                f58252e = false;
            }
        }
    }
}
