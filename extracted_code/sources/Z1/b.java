package Z1;

import V2.f;
import android.graphics.Rect;
import java.util.Comparator;

/* loaded from: classes3.dex */
public final class b implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final Rect f19088a = new Rect();

    /* renamed from: b, reason: collision with root package name */
    public final Rect f19089b = new Rect();

    /* renamed from: c, reason: collision with root package name */
    public final boolean f19090c;

    /* renamed from: d, reason: collision with root package name */
    public final f f19091d;

    public b(boolean z5, f fVar) {
        this.f19090c = z5;
        this.f19091d = fVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        this.f19091d.getClass();
        Rect rect = this.f19088a;
        ((S1.f) obj).f(rect);
        Rect rect2 = this.f19089b;
        ((S1.f) obj2).f(rect2);
        int i10 = rect.top;
        int i11 = rect2.top;
        if (i10 < i11) {
            return -1;
        }
        if (i10 > i11) {
            return 1;
        }
        int i12 = rect.left;
        int i13 = rect2.left;
        boolean z5 = this.f19090c;
        if (i12 < i13) {
            return z5 ? 1 : -1;
        }
        if (i12 > i13) {
            return z5 ? -1 : 1;
        }
        int i14 = rect.bottom;
        int i15 = rect2.bottom;
        if (i14 < i15) {
            return -1;
        }
        if (i14 > i15) {
            return 1;
        }
        int i16 = rect.right;
        int i17 = rect2.right;
        if (i16 < i17) {
            return z5 ? 1 : -1;
        }
        if (i16 > i17) {
            return z5 ? -1 : 1;
        }
        return 0;
    }
}
