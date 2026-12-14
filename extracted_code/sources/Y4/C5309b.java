package y4;

import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;

/* renamed from: y4.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5309b extends Property {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58272a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5309b(String str, int i10, Class cls) {
        super(cls, str);
        this.f58272a = i10;
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.f58272a) {
            case 0:
                return null;
            case 1:
                return null;
            case 2:
                return null;
            case 3:
                return null;
            case 4:
                return null;
            case 5:
                return Float.valueOf(F.f58249a.h((View) obj));
            default:
                return ((View) obj).getClipBounds();
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.f58272a) {
            case 0:
                C5312e c5312e = (C5312e) obj;
                PointF pointF = (PointF) obj2;
                c5312e.getClass();
                c5312e.f58275a = Math.round(pointF.x);
                int round = Math.round(pointF.y);
                c5312e.f58276b = round;
                int i10 = c5312e.f58280f + 1;
                c5312e.f58280f = i10;
                if (i10 == c5312e.f58281g) {
                    F.a(c5312e.f58279e, c5312e.f58275a, round, c5312e.f58277c, c5312e.f58278d);
                    c5312e.f58280f = 0;
                    c5312e.f58281g = 0;
                    break;
                }
                break;
            case 1:
                C5312e c5312e2 = (C5312e) obj;
                PointF pointF2 = (PointF) obj2;
                c5312e2.getClass();
                c5312e2.f58277c = Math.round(pointF2.x);
                int round2 = Math.round(pointF2.y);
                c5312e2.f58278d = round2;
                int i11 = c5312e2.f58281g + 1;
                c5312e2.f58281g = i11;
                if (c5312e2.f58280f == i11) {
                    F.a(c5312e2.f58279e, c5312e2.f58275a, c5312e2.f58276b, c5312e2.f58277c, round2);
                    c5312e2.f58280f = 0;
                    c5312e2.f58281g = 0;
                    break;
                }
                break;
            case 2:
                View view = (View) obj;
                PointF pointF3 = (PointF) obj2;
                F.a(view, view.getLeft(), view.getTop(), Math.round(pointF3.x), Math.round(pointF3.y));
                break;
            case 3:
                View view2 = (View) obj;
                PointF pointF4 = (PointF) obj2;
                F.a(view2, Math.round(pointF4.x), Math.round(pointF4.y), view2.getRight(), view2.getBottom());
                break;
            case 4:
                View view3 = (View) obj;
                PointF pointF5 = (PointF) obj2;
                int round3 = Math.round(pointF5.x);
                int round4 = Math.round(pointF5.y);
                F.a(view3, round3, round4, view3.getWidth() + round3, view3.getHeight() + round4);
                break;
            case 5:
                float floatValue = ((Float) obj2).floatValue();
                F.f58249a.k((View) obj, floatValue);
                break;
            default:
                ((View) obj).setClipBounds((Rect) obj2);
                break;
        }
    }
}
