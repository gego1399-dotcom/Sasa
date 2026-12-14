package w0;

import M0.C0588g;
import S0.AbstractC0863d0;
import S0.AbstractC0882q;
import S0.H0;
import android.view.DragEvent;
import android.view.View;
import androidx.compose.ui.draganddrop.AndroidDragAndDropManager$modifier$1;
import kotlin.jvm.internal.s;
import nk.C4449i;
import o2.C4479d;
import t0.AbstractC4836q;
import w0.ViewOnDragListenerC5078a;
import y.C5258a;
import y.C5264g;

/* renamed from: w0.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class ViewOnDragListenerC5078a implements View.OnDragListener, c {

    /* renamed from: a, reason: collision with root package name */
    public final f f56904a;

    /* renamed from: b, reason: collision with root package name */
    public final C5264g f56905b;

    /* renamed from: c, reason: collision with root package name */
    public final AndroidDragAndDropManager$modifier$1 f56906c;

    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.compose.ui.draganddrop.AndroidDragAndDropManager$modifier$1] */
    public ViewOnDragListenerC5078a() {
        f fVar = new f();
        fVar.f56916q = 0L;
        this.f56904a = fVar;
        this.f56905b = new C5264g(0);
        this.f56906c = new AbstractC0863d0() { // from class: androidx.compose.ui.draganddrop.AndroidDragAndDropManager$modifier$1
            public final boolean equals(Object obj) {
                return obj == this;
            }

            @Override // S0.AbstractC0863d0
            public final AbstractC4836q h() {
                return ViewOnDragListenerC5078a.this.f56904a;
            }

            public final int hashCode() {
                return ViewOnDragListenerC5078a.this.f56904a.hashCode();
            }

            @Override // S0.AbstractC0863d0
            public final /* bridge */ /* synthetic */ void i(AbstractC4836q abstractC4836q) {
            }
        };
    }

    @Override // android.view.View.OnDragListener
    public final boolean onDrag(View view, DragEvent dragEvent) {
        C4479d c4479d = new C4479d(22, dragEvent);
        int action = dragEvent.getAction();
        C5264g c5264g = this.f56905b;
        f fVar = this.f56904a;
        switch (action) {
            case 1:
                s sVar = new s();
                C0588g c0588g = new C0588g(c4479d, fVar, sVar);
                if (c0588g.invoke(fVar) == H0.f14653a) {
                    AbstractC0882q.t(fVar, c0588g);
                }
                boolean z5 = sVar.f50898a;
                c5264g.getClass();
                C5258a c5258a = new C5258a(c5264g);
                while (c5258a.hasNext()) {
                    ((f) c5258a.next()).O0(c4479d);
                }
                break;
            case 2:
                fVar.N0(c4479d);
                break;
            case 4:
                C4449i c4449i = new C4449i(7, c4479d);
                if (c4449i.invoke(fVar) == H0.f14653a) {
                    AbstractC0882q.t(fVar, c4449i);
                }
                c5264g.clear();
                break;
            case 5:
                fVar.L0(c4479d);
                break;
            case 6:
                fVar.M0(c4479d);
                break;
        }
        return false;
    }
}
