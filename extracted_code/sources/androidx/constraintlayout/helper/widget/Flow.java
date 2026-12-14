package androidx.constraintlayout.helper.widget;

import A1.q;
import A1.r;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import java.util.ArrayList;
import y1.d;
import y1.g;
import z1.C5369b;

/* loaded from: classes3.dex */
public class Flow extends r {

    /* renamed from: i, reason: collision with root package name */
    public g f21112i;

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // A1.r, A1.b
    public final void e(AttributeSet attributeSet) {
        super.e(attributeSet);
        g gVar = new g();
        gVar.f58155f0 = 0;
        gVar.f58156g0 = 0;
        gVar.f58157h0 = 0;
        gVar.f58158i0 = 0;
        gVar.f58159j0 = 0;
        gVar.f58160k0 = 0;
        gVar.f58161l0 = false;
        gVar.f58162m0 = 0;
        gVar.f58163n0 = 0;
        gVar.f58164o0 = new C5369b();
        gVar.f58165p0 = null;
        gVar.f58166q0 = -1;
        gVar.f58167r0 = -1;
        gVar.f58168s0 = -1;
        gVar.f58169t0 = -1;
        gVar.f58170u0 = -1;
        gVar.f58171v0 = -1;
        gVar.f58172w0 = 0.5f;
        gVar.f58173x0 = 0.5f;
        gVar.f58174y0 = 0.5f;
        gVar.f58175z0 = 0.5f;
        gVar.f58140A0 = 0.5f;
        gVar.f58141B0 = 0.5f;
        gVar.f58142C0 = 0;
        gVar.f58143D0 = 0;
        gVar.f58144E0 = 2;
        gVar.f58145F0 = 2;
        gVar.f58146G0 = 0;
        gVar.f58147H0 = -1;
        gVar.f58148I0 = 0;
        gVar.f58149J0 = new ArrayList();
        gVar.f58150K0 = null;
        gVar.f58151L0 = null;
        gVar.f58152M0 = null;
        gVar.f58154O0 = 0;
        this.f21112i = gVar;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, q.f509b);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == 0) {
                    this.f21112i.f58148I0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 1) {
                    g gVar2 = this.f21112i;
                    int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                    gVar2.f58155f0 = dimensionPixelSize;
                    gVar2.f58156g0 = dimensionPixelSize;
                    gVar2.f58157h0 = dimensionPixelSize;
                    gVar2.f58158i0 = dimensionPixelSize;
                } else if (index == 11) {
                    g gVar3 = this.f21112i;
                    int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                    gVar3.f58157h0 = dimensionPixelSize2;
                    gVar3.f58159j0 = dimensionPixelSize2;
                    gVar3.f58160k0 = dimensionPixelSize2;
                } else if (index == 12) {
                    this.f21112i.f58158i0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 2) {
                    this.f21112i.f58159j0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 3) {
                    this.f21112i.f58155f0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 4) {
                    this.f21112i.f58160k0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 5) {
                    this.f21112i.f58156g0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 37) {
                    this.f21112i.f58146G0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 27) {
                    this.f21112i.f58166q0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 36) {
                    this.f21112i.f58167r0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 21) {
                    this.f21112i.f58168s0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 29) {
                    this.f21112i.f58170u0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 23) {
                    this.f21112i.f58169t0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 31) {
                    this.f21112i.f58171v0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 25) {
                    this.f21112i.f58172w0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 20) {
                    this.f21112i.f58174y0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 28) {
                    this.f21112i.f58140A0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 22) {
                    this.f21112i.f58175z0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 30) {
                    this.f21112i.f58141B0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 34) {
                    this.f21112i.f58173x0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 24) {
                    this.f21112i.f58144E0 = obtainStyledAttributes.getInt(index, 2);
                } else if (index == 33) {
                    this.f21112i.f58145F0 = obtainStyledAttributes.getInt(index, 2);
                } else if (index == 26) {
                    this.f21112i.f58142C0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 35) {
                    this.f21112i.f58143D0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 32) {
                    this.f21112i.f58147H0 = obtainStyledAttributes.getInt(index, -1);
                }
            }
        }
        this.f342d = this.f21112i;
        g();
    }

    @Override // A1.b
    public final void f(d dVar, boolean z5) {
        g gVar = this.f21112i;
        int i10 = gVar.f58157h0;
        if (i10 > 0 || gVar.f58158i0 > 0) {
            if (z5) {
                gVar.f58159j0 = gVar.f58158i0;
                gVar.f58160k0 = i10;
            } else {
                gVar.f58159j0 = i10;
                gVar.f58160k0 = gVar.f58158i0;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0569  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x056c  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0540  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x054f  */
    /* JADX WARN: Type inference failed for: r28v0 */
    /* JADX WARN: Type inference failed for: r28v1 */
    /* JADX WARN: Type inference failed for: r28v2 */
    /* JADX WARN: Type inference failed for: r28v6 */
    @Override // A1.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h(y1.g r37, int r38, int r39) {
        /*
            Method dump skipped, instructions count: 1408
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.Flow.h(y1.g, int, int):void");
    }

    @Override // A1.b, android.view.View
    public final void onMeasure(int i10, int i11) {
        h(this.f21112i, i10, i11);
    }

    public void setFirstHorizontalBias(float f6) {
        this.f21112i.f58174y0 = f6;
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i10) {
        this.f21112i.f58168s0 = i10;
        requestLayout();
    }

    public void setFirstVerticalBias(float f6) {
        this.f21112i.f58175z0 = f6;
        requestLayout();
    }

    public void setFirstVerticalStyle(int i10) {
        this.f21112i.f58169t0 = i10;
        requestLayout();
    }

    public void setHorizontalAlign(int i10) {
        this.f21112i.f58144E0 = i10;
        requestLayout();
    }

    public void setHorizontalBias(float f6) {
        this.f21112i.f58172w0 = f6;
        requestLayout();
    }

    public void setHorizontalGap(int i10) {
        this.f21112i.f58142C0 = i10;
        requestLayout();
    }

    public void setHorizontalStyle(int i10) {
        this.f21112i.f58166q0 = i10;
        requestLayout();
    }

    public void setMaxElementsWrap(int i10) {
        this.f21112i.f58147H0 = i10;
        requestLayout();
    }

    public void setOrientation(int i10) {
        this.f21112i.f58148I0 = i10;
        requestLayout();
    }

    public void setPadding(int i10) {
        g gVar = this.f21112i;
        gVar.f58155f0 = i10;
        gVar.f58156g0 = i10;
        gVar.f58157h0 = i10;
        gVar.f58158i0 = i10;
        requestLayout();
    }

    public void setPaddingBottom(int i10) {
        this.f21112i.f58156g0 = i10;
        requestLayout();
    }

    public void setPaddingLeft(int i10) {
        this.f21112i.f58159j0 = i10;
        requestLayout();
    }

    public void setPaddingRight(int i10) {
        this.f21112i.f58160k0 = i10;
        requestLayout();
    }

    public void setPaddingTop(int i10) {
        this.f21112i.f58155f0 = i10;
        requestLayout();
    }

    public void setVerticalAlign(int i10) {
        this.f21112i.f58145F0 = i10;
        requestLayout();
    }

    public void setVerticalBias(float f6) {
        this.f21112i.f58173x0 = f6;
        requestLayout();
    }

    public void setVerticalGap(int i10) {
        this.f21112i.f58143D0 = i10;
        requestLayout();
    }

    public void setVerticalStyle(int i10) {
        this.f21112i.f58167r0 = i10;
        requestLayout();
    }

    public void setWrapMode(int i10) {
        this.f21112i.f58146G0 = i10;
        requestLayout();
    }
}
