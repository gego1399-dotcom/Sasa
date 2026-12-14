package androidx.constraintlayout.widget;

import A1.b;
import A1.q;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import java.util.HashMap;
import y1.a;
import y1.d;

/* loaded from: classes3.dex */
public class Barrier extends b {

    /* renamed from: g, reason: collision with root package name */
    public int f21113g;

    /* renamed from: h, reason: collision with root package name */
    public int f21114h;

    /* renamed from: i, reason: collision with root package name */
    public a f21115i;

    public Barrier(Context context) {
        super(context);
        this.f339a = new int[32];
        this.f344f = new HashMap();
        this.f341c = context;
        e(null);
        super.setVisibility(8);
    }

    @Override // A1.b
    public final void e(AttributeSet attributeSet) {
        super.e(attributeSet);
        a aVar = new a();
        aVar.f58034f0 = 0;
        aVar.f58035g0 = true;
        aVar.f58036h0 = 0;
        this.f21115i = aVar;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, q.f509b);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == 15) {
                    setType(obtainStyledAttributes.getInt(index, 0));
                } else if (index == 14) {
                    this.f21115i.f58035g0 = obtainStyledAttributes.getBoolean(index, true);
                } else if (index == 16) {
                    this.f21115i.f58036h0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                }
            }
        }
        this.f342d = this.f21115i;
        g();
    }

    @Override // A1.b
    public final void f(d dVar, boolean z5) {
        int i10 = this.f21113g;
        this.f21114h = i10;
        if (z5) {
            if (i10 == 5) {
                this.f21114h = 1;
            } else if (i10 == 6) {
                this.f21114h = 0;
            }
        } else if (i10 == 5) {
            this.f21114h = 0;
        } else if (i10 == 6) {
            this.f21114h = 1;
        }
        if (dVar instanceof a) {
            ((a) dVar).f58034f0 = this.f21114h;
        }
    }

    public int getMargin() {
        return this.f21115i.f58036h0;
    }

    public int getType() {
        return this.f21113g;
    }

    public void setAllowsGoneWidget(boolean z5) {
        this.f21115i.f58035g0 = z5;
    }

    public void setDpMargin(int i10) {
        this.f21115i.f58036h0 = (int) ((i10 * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setMargin(int i10) {
        this.f21115i.f58036h0 = i10;
    }

    public void setType(int i10) {
        this.f21113g = i10;
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }
}
