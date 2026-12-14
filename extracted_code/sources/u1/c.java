package U1;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.FrameLayout;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import java.util.List;
import yb.C5336e;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f15985a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final g f15986b;

    /* renamed from: c, reason: collision with root package name */
    public I1.b f15987c;

    /* renamed from: d, reason: collision with root package name */
    public I1.b f15988d;

    /* renamed from: e, reason: collision with root package name */
    public int f15989e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f15990f;

    public c(g gVar, ArrayList arrayList) {
        I1.b bVar = I1.b.f6916e;
        this.f15987c = bVar;
        this.f15988d = bVar;
        a(arrayList, false);
        a(arrayList, true);
        ArrayList arrayList2 = gVar.f15999b;
        if (!arrayList2.contains(this)) {
            arrayList2.add(this);
            I1.b bVar2 = gVar.f16000c;
            I1.b bVar3 = gVar.f16001d;
            this.f15987c = bVar2;
            this.f15988d = bVar3;
            c();
            b(gVar.f16002e);
        }
        this.f15986b = gVar;
    }

    public final void a(List list, boolean z5) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            a aVar = (a) list.get(i10);
            aVar.getClass();
            if (true == z5) {
                c cVar = aVar.f15972e;
                if (cVar != null) {
                    throw new IllegalStateException(aVar + " (" + (i10 + 1) + "/" + size + ") is already controlled by " + cVar + " but is still added to " + this);
                }
                aVar.f15972e = this;
                this.f15985a.add(aVar);
            }
        }
    }

    public final void b(int i10) {
        ArrayList arrayList = this.f15985a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            a aVar = (a) arrayList.get(size);
            if (!aVar.f15974g) {
                ColorDrawable colorDrawable = aVar.f15973f;
                if (aVar.f15975h != i10) {
                    aVar.f15975h = i10;
                    colorDrawable.setColor(i10);
                    b bVar = aVar.f15969b;
                    bVar.f15980e = colorDrawable;
                    C5336e c5336e = bVar.f15984i;
                    if (c5336e != null) {
                        ((View) c5336e.f58484b).setBackground(colorDrawable);
                    }
                }
            }
        }
    }

    public final void c() {
        int i10;
        I1.b c2;
        ArrayList arrayList = this.f15985a;
        I1.b bVar = I1.b.f6916e;
        I1.b bVar2 = bVar;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            a aVar = (a) arrayList.get(size);
            I1.b bVar3 = this.f15987c;
            I1.b bVar4 = this.f15988d;
            aVar.f15970c = bVar3;
            b bVar5 = aVar.f15969b;
            aVar.f15971d = bVar4;
            if (!bVar5.f15978c.equals(bVar2)) {
                bVar5.f15978c = bVar2;
                C5336e c5336e = bVar5.f15984i;
                if (c5336e != null) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) c5336e.f58483a;
                    layoutParams.leftMargin = bVar2.f6917a;
                    layoutParams.topMargin = bVar2.f6918b;
                    layoutParams.rightMargin = bVar2.f6919c;
                    layoutParams.bottomMargin = bVar2.f6920d;
                    ((View) c5336e.f58484b).setLayoutParams(layoutParams);
                }
            }
            int i11 = aVar.f15968a;
            if (i11 == 1) {
                i10 = aVar.f15970c.f6917a;
                int i12 = aVar.f15971d.f6917a;
                if (bVar5.f15976a != i12) {
                    bVar5.f15976a = i12;
                    C5336e c5336e2 = bVar5.f15984i;
                    if (c5336e2 != null) {
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) c5336e2.f58483a;
                        layoutParams2.width = i12;
                        ((View) c5336e2.f58484b).setLayoutParams(layoutParams2);
                    }
                }
                c2 = I1.b.c(i10, 0, 0, 0);
            } else if (i11 == 2) {
                i10 = aVar.f15970c.f6918b;
                int i13 = aVar.f15971d.f6918b;
                if (bVar5.f15977b != i13) {
                    bVar5.f15977b = i13;
                    C5336e c5336e3 = bVar5.f15984i;
                    if (c5336e3 != null) {
                        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) c5336e3.f58483a;
                        layoutParams3.height = i13;
                        ((View) c5336e3.f58484b).setLayoutParams(layoutParams3);
                    }
                }
                c2 = I1.b.c(0, i10, 0, 0);
            } else if (i11 == 4) {
                i10 = aVar.f15970c.f6919c;
                int i14 = aVar.f15971d.f6919c;
                if (bVar5.f15976a != i14) {
                    bVar5.f15976a = i14;
                    C5336e c5336e4 = bVar5.f15984i;
                    if (c5336e4 != null) {
                        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) c5336e4.f58483a;
                        layoutParams4.width = i14;
                        ((View) c5336e4.f58484b).setLayoutParams(layoutParams4);
                    }
                }
                c2 = I1.b.c(0, 0, i10, 0);
            } else if (i11 != 8) {
                c2 = bVar;
                i10 = 0;
            } else {
                i10 = aVar.f15970c.f6920d;
                int i15 = aVar.f15971d.f6920d;
                if (bVar5.f15977b != i15) {
                    bVar5.f15977b = i15;
                    C5336e c5336e5 = bVar5.f15984i;
                    if (c5336e5 != null) {
                        FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) c5336e5.f58483a;
                        layoutParams5.height = i15;
                        ((View) c5336e5.f58484b).setLayoutParams(layoutParams5);
                    }
                }
                c2 = I1.b.c(0, 0, 0, i10);
            }
            boolean z5 = i10 > 0;
            if (bVar5.f15979d != z5) {
                bVar5.f15979d = z5;
                C5336e c5336e6 = bVar5.f15984i;
                if (c5336e6 != null) {
                    ((View) c5336e6.f58484b).setVisibility(z5 ? 0 : 8);
                }
            }
            float f6 = BitmapDescriptorFactory.HUE_RED;
            aVar.a(i10 > 0 ? 1.0f : 0.0f);
            if (i10 > 0) {
                f6 = 1.0f;
            }
            aVar.b(f6);
            bVar2 = I1.b.a(bVar2, c2);
        }
    }
}
