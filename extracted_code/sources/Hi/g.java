package Hi;

import android.view.View;
import androidx.recyclerview.widget.G0;

/* loaded from: classes4.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6662a;

    /* renamed from: b, reason: collision with root package name */
    public int f6663b;

    /* renamed from: c, reason: collision with root package name */
    public int f6664c;

    public void a(G0 g02) {
        View view = g02.itemView;
        this.f6663b = view.getLeft();
        this.f6664c = view.getTop();
        view.getRight();
        view.getBottom();
    }

    public String toString() {
        switch (this.f6662a) {
            case 0:
                StringBuilder sb2 = new StringBuilder("MutableRange(start=");
                sb2.append(this.f6663b);
                sb2.append(", end=");
                return j0.f.j(sb2, this.f6664c, ')');
            default:
                return super.toString();
        }
    }

    public /* synthetic */ g(int i10, int i11, int i12) {
        this.f6662a = i12;
        this.f6663b = i10;
        this.f6664c = i11;
    }
}
