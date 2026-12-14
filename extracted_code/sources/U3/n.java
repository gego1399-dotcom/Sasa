package U3;

import C2.P;
import Na.X;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/* loaded from: classes3.dex */
public final class n extends FrameLayout implements j {

    /* renamed from: a, reason: collision with root package name */
    public final c f16074a;

    /* renamed from: b, reason: collision with root package name */
    public final X f16075b;

    /* renamed from: c, reason: collision with root package name */
    public List f16076c;

    /* renamed from: d, reason: collision with root package name */
    public d f16077d;

    /* renamed from: e, reason: collision with root package name */
    public float f16078e;

    /* renamed from: f, reason: collision with root package name */
    public float f16079f;

    public n(Context context) {
        super(context, null);
        this.f16076c = Collections.EMPTY_LIST;
        this.f16077d = d.f16021g;
        this.f16078e = 0.0533f;
        this.f16079f = 0.08f;
        c cVar = new c(context, 0);
        this.f16074a = cVar;
        X x10 = new X(context, (AttributeSet) null);
        this.f16075b = x10;
        x10.setBackgroundColor(0);
        x10.getSettings().setAllowContentAccess(false);
        addView(cVar);
        addView(x10);
    }

    @Override // U3.j
    public final void a(List list, d dVar, float f6, float f10) {
        this.f16077d = dVar;
        this.f16078e = f6;
        this.f16079f = f10;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            B2.b bVar = (B2.b) list.get(i10);
            if (bVar.f1447d != null) {
                arrayList.add(bVar);
            } else {
                arrayList2.add(bVar);
            }
        }
        if (!this.f16076c.isEmpty() || !arrayList2.isEmpty()) {
            this.f16076c = arrayList2;
            c();
        }
        this.f16074a.a(arrayList, dVar, f6, f10);
        invalidate();
    }

    public final String b(float f6, int i10) {
        float U10 = kotlin.jvm.internal.k.U(i10, f6, getHeight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        if (U10 == -3.4028235E38f) {
            return "unset";
        }
        Object[] objArr = {Float.valueOf(U10 / getContext().getResources().getDisplayMetrics().density)};
        String str = P.f2293a;
        return String.format(Locale.US, "%.2fpx", objArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:261:0x01ec, code lost:
    
        if (r25 != 0) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x01ef, code lost:
    
        r9 = "left";
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x01f1, code lost:
    
        r28 = r9;
        r26 = "top";
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x01f6, code lost:
    
        if (r25 != 0) goto L87;
     */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0528 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:264:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x05cc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0608  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0648  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x067a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x062d  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0243  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c() {
        /*
            Method dump skipped, instructions count: 1772
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: U3.n.c():void");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i10, int i11, int i12, int i13) {
        super.onLayout(z5, i10, i11, i12, i13);
        if (!z5 || this.f16076c.isEmpty()) {
            return;
        }
        c();
    }
}
