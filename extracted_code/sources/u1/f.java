package U1;

import R1.AbstractC0752d0;
import R1.H0;
import R1.m0;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import yb.C5336e;

/* loaded from: classes3.dex */
public final class f extends AbstractC0752d0 {

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f15996c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f15997d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar) {
        super(0);
        this.f15997d = gVar;
        this.f15996c = new HashMap();
    }

    @Override // R1.AbstractC0752d0
    public final void d(m0 m0Var) {
        ArrayList arrayList = this.f15997d.f15999b;
        if ((m0Var.f13183a.d() & 519) != 0) {
            this.f15996c.remove(m0Var);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                c cVar = (c) arrayList.get(size);
                int i10 = cVar.f15989e;
                boolean z5 = i10 > 0;
                int i11 = i10 - 1;
                cVar.f15989e = i11;
                if (z5 && i11 == 0) {
                    cVar.c();
                }
            }
        }
    }

    @Override // R1.AbstractC0752d0
    public final void e(m0 m0Var) {
        ArrayList arrayList = this.f15997d.f15999b;
        if ((m0Var.f13183a.d() & 519) != 0) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((c) arrayList.get(size)).f15989e++;
            }
        }
    }

    @Override // R1.AbstractC0752d0
    public final H0 f(H0 h02, List list) {
        ArrayList arrayList = this.f15997d.f15999b;
        RectF rectF = new RectF(1.0f, 1.0f, 1.0f, 1.0f);
        int i10 = 0;
        for (int size = list.size() - 1; size >= 0; size--) {
            m0 m0Var = (m0) list.get(size);
            Integer num = (Integer) this.f15996c.get(m0Var);
            if (num != null) {
                int intValue = num.intValue();
                float a2 = m0Var.f13183a.a();
                if ((intValue & 1) != 0) {
                    rectF.left = a2;
                }
                if ((intValue & 2) != 0) {
                    rectF.top = a2;
                }
                if ((intValue & 4) != 0) {
                    rectF.right = a2;
                }
                if ((intValue & 8) != 0) {
                    rectF.bottom = a2;
                }
                i10 |= intValue;
            }
        }
        I1.b b7 = I1.b.b(h02.f13098a.i(519), h02.f13098a.i(64));
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            c cVar = (c) arrayList.get(size2);
            I1.b bVar = cVar.f15988d;
            ArrayList arrayList2 = cVar.f15985a;
            for (int size3 = arrayList2.size() - 1; size3 >= 0; size3--) {
                a aVar = (a) arrayList2.get(size3);
                int i11 = aVar.f15968a;
                if ((i11 & i10) != 0) {
                    b bVar2 = aVar.f15969b;
                    if (!bVar2.f15979d) {
                        bVar2.f15979d = true;
                        C5336e c5336e = bVar2.f15984i;
                        if (c5336e != null) {
                            ((View) c5336e.f58484b).setVisibility(0);
                        }
                    }
                    if (i11 == 1) {
                        int i12 = bVar.f6917a;
                        if (i12 > 0) {
                            aVar.b(b7.f6917a / i12);
                        }
                        aVar.a(rectF.left);
                    } else if (i11 == 2) {
                        int i13 = bVar.f6918b;
                        if (i13 > 0) {
                            aVar.b(b7.f6918b / i13);
                        }
                        aVar.a(rectF.top);
                    } else if (i11 == 4) {
                        int i14 = bVar.f6919c;
                        if (i14 > 0) {
                            aVar.b(b7.f6919c / i14);
                        }
                        aVar.a(rectF.right);
                    } else if (i11 == 8) {
                        int i15 = bVar.f6920d;
                        if (i15 > 0) {
                            aVar.b(b7.f6920d / i15);
                        }
                        aVar.a(rectF.bottom);
                    }
                }
            }
        }
        return h02;
    }

    @Override // R1.AbstractC0752d0
    public final io.sentry.internal.debugmeta.b g(m0 m0Var, io.sentry.internal.debugmeta.b bVar) {
        if ((m0Var.f13183a.d() & 519) != 0) {
            I1.b bVar2 = (I1.b) bVar.f49153c;
            I1.b bVar3 = (I1.b) bVar.f49152b;
            int i10 = bVar2.f6917a != bVar3.f6917a ? 1 : 0;
            if (bVar2.f6918b != bVar3.f6918b) {
                i10 |= 2;
            }
            if (bVar2.f6919c != bVar3.f6919c) {
                i10 |= 4;
            }
            if (bVar2.f6920d != bVar3.f6920d) {
                i10 |= 8;
            }
            this.f15996c.put(m0Var, Integer.valueOf(i10));
        }
        return bVar;
    }
}
