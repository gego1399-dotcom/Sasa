package Q0;

import R1.AbstractC0752d0;
import R1.AbstractC0768l0;
import R1.C0761i;
import R1.H0;
import R1.InterfaceC0779x;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h0.E0;
import h0.InterfaceC3475b0;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;
import y.C5248F;
import y.C5252J;
import y.C5253K;

/* renamed from: Q0.q, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC0711q extends AbstractC0752d0 implements Runnable, InterfaceC0779x, View.OnAttachStateChangeListener {

    /* renamed from: c, reason: collision with root package name */
    public boolean f12654c;

    /* renamed from: d, reason: collision with root package name */
    public int f12655d;

    /* renamed from: e, reason: collision with root package name */
    public H0 f12656e;

    /* renamed from: f, reason: collision with root package name */
    public final C5252J f12657f;

    /* renamed from: g, reason: collision with root package name */
    public final E0 f12658g;

    /* renamed from: h, reason: collision with root package name */
    public final C5248F f12659h;

    /* renamed from: i, reason: collision with root package name */
    public final SnapshotStateList f12660i;

    public RunnableC0711q() {
        super(1);
        C5252J c5252j = new C5252J(9);
        t0.f12679a.getClass();
        c5252j.m(s0.f12667b, new v0("caption bar"));
        c5252j.m(s0.f12668c, new v0("display cutout"));
        c5252j.m(s0.f12669d, new v0("ime"));
        c5252j.m(s0.f12670e, new v0("mandatory system gestures"));
        c5252j.m(s0.f12671f, new v0("navigation bars"));
        c5252j.m(s0.f12672g, new v0("status bars"));
        c5252j.m(s0.f12673h, new v0("system gestures"));
        c5252j.m(s0.f12674i, new v0("tappable element"));
        c5252j.m(s0.f12675j, new v0("waterfall"));
        this.f12657f = c5252j;
        this.f12658g = androidx.compose.runtime.d.g(0);
        this.f12659h = new C5248F(4);
        this.f12660i = new SnapshotStateList();
    }

    @Override // R1.InterfaceC0779x
    public final H0 C(H0 h02, View view) {
        if (this.f12654c) {
            this.f12656e = h02;
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
                return h02;
            }
        } else if (this.f12655d == 0) {
            J(h02);
        }
        return h02;
    }

    public final void J(H0 h02) {
        char c2;
        char c4;
        char c10;
        char c11;
        long j10;
        boolean z5;
        boolean z6;
        boolean z10;
        long j11;
        boolean z11;
        long[] jArr;
        int[] iArr;
        long[] jArr2;
        int[] iArr2;
        long[] jArr3;
        int[] iArr3;
        long[] jArr4;
        int[] iArr4;
        int i10;
        y.z zVar = androidx.compose.ui.layout.b.f20927a;
        int[] iArr5 = zVar.f57935b;
        Object[] objArr = zVar.f57936c;
        long[] jArr5 = zVar.f57934a;
        int length = jArr5.length - 2;
        int i11 = 8;
        if (length >= 0) {
            int i12 = 0;
            z6 = false;
            z10 = false;
            c2 = 7;
            c4 = 16;
            c10 = ' ';
            while (true) {
                long j12 = jArr5[i12];
                c11 = '0';
                j10 = -9187201950435737472L;
                if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i13 = 8 - ((~(i12 - length)) >>> 31);
                    int i14 = 0;
                    while (i14 < i13) {
                        if ((j12 & 255) < 128) {
                            int i15 = (i12 << 3) + i14;
                            int i16 = iArr5[i15];
                            t0 t0Var = (t0) objArr[i15];
                            i10 = i11;
                            I1.b i17 = h02.f13098a.i(i16);
                            jArr4 = jArr5;
                            iArr4 = iArr5;
                            long j13 = (i17.f6918b << 32) | (i17.f6917a << 48) | (i17.f6919c << 16) | i17.f6920d;
                            Object g8 = this.f12657f.g(t0Var);
                            Intrinsics.checkNotNull(g8);
                            v0 v0Var = (v0) g8;
                            if (!j0.g(j13, v0Var.f12696h)) {
                                v0Var.f12696h = j13;
                                z6 = true;
                                if (!j0.g(j13, 0L)) {
                                    z10 = true;
                                }
                            }
                        } else {
                            jArr4 = jArr5;
                            iArr4 = iArr5;
                            i10 = i11;
                        }
                        j12 >>= i10;
                        i14++;
                        i11 = i10;
                        iArr5 = iArr4;
                        jArr5 = jArr4;
                    }
                    jArr3 = jArr5;
                    iArr3 = iArr5;
                    z5 = true;
                    if (i13 != i11) {
                        break;
                    }
                } else {
                    jArr3 = jArr5;
                    iArr3 = iArr5;
                    z5 = true;
                }
                if (i12 == length) {
                    break;
                }
                i12++;
                iArr5 = iArr3;
                jArr5 = jArr3;
                i11 = 8;
            }
        } else {
            c2 = 7;
            c4 = 16;
            c10 = ' ';
            c11 = '0';
            j10 = -9187201950435737472L;
            z5 = true;
            z6 = false;
            z10 = false;
        }
        y.z zVar2 = androidx.compose.ui.layout.b.f20929c;
        int[] iArr6 = zVar2.f57935b;
        Object[] objArr2 = zVar2.f57936c;
        long[] jArr6 = zVar2.f57934a;
        int length2 = jArr6.length - 2;
        if (length2 >= 0) {
            int i18 = 0;
            while (true) {
                long j14 = jArr6[i18];
                if ((((~j14) << c2) & j14 & j10) != j10) {
                    int i19 = 8 - ((~(i18 - length2)) >>> 31);
                    int i20 = 0;
                    while (i20 < i19) {
                        if ((j14 & 255) < 128) {
                            int i21 = (i18 << 3) + i20;
                            int i22 = iArr6[i21];
                            Object g9 = this.f12657f.g((t0) objArr2[i21]);
                            Intrinsics.checkNotNull(g9);
                            v0 v0Var2 = (v0) g9;
                            if (i22 != 8) {
                                I1.b j15 = h02.f13098a.j(i22);
                                jArr2 = jArr6;
                                iArr2 = iArr6;
                                long j16 = (j15.f6918b << c10) | (j15.f6917a << c11) | (j15.f6919c << c4) | j15.f6920d;
                                if (!j0.g(v0Var2.f12697i, j16)) {
                                    v0Var2.f12697i = j16;
                                    z6 = z5;
                                    if (!j0.g(j16, 0L)) {
                                        z10 = z6;
                                    }
                                }
                            } else {
                                jArr2 = jArr6;
                                iArr2 = iArr6;
                            }
                            ((h0.H0) v0Var2.f12689a).setValue(Boolean.valueOf(h02.f13098a.u(i22)));
                        } else {
                            jArr2 = jArr6;
                            iArr2 = iArr6;
                        }
                        j14 >>= 8;
                        i20++;
                        jArr6 = jArr2;
                        iArr6 = iArr2;
                    }
                    jArr = jArr6;
                    iArr = iArr6;
                    if (i19 != 8) {
                        break;
                    }
                } else {
                    jArr = jArr6;
                    iArr = iArr6;
                }
                if (i18 == length2) {
                    break;
                }
                i18++;
                jArr6 = jArr;
                iArr6 = iArr;
            }
        }
        C0761i h6 = h02.f13098a.h();
        if (h6 == null) {
            j11 = 0;
        } else {
            I1.b e10 = h6.e();
            j11 = (e10.f6917a << c11) | (e10.f6918b << c10) | (e10.f6919c << c4) | e10.f6920d;
        }
        C5252J c5252j = this.f12657f;
        t0.f12679a.getClass();
        Object g10 = c5252j.g(s0.f12675j);
        Intrinsics.checkNotNull(g10);
        v0 v0Var3 = (v0) g10;
        if (!j0.g(v0Var3.f12696h, j11)) {
            v0Var3.f12696h = j11;
            v0Var3.f12697i = j11;
            z6 = z5;
            if (!j0.g(j11, 0L)) {
                z10 = z6;
            }
        }
        long d7 = h6 == null ? 0L : (h6.d() << c10) | (h6.b() << c11) | (h6.c() << c4) | h6.a();
        Object g11 = this.f12657f.g(s0.f12668c);
        Intrinsics.checkNotNull(g11);
        v0 v0Var4 = (v0) g11;
        if (!j0.g(d7, v0Var4.f12696h)) {
            v0Var4.f12696h = d7;
            v0Var4.f12697i = d7;
            z6 = z5;
            if (!j0.g(d7, 0L)) {
                z10 = z6;
            }
        }
        if (h6 == null) {
            C5248F c5248f = this.f12659h;
            if (c5248f.f57894b > 0) {
                c5248f.i();
                this.f12660i.clear();
                z6 = z5;
            }
        } else {
            List e11 = Build.VERSION.SDK_INT >= 28 ? D0.o.e(h6.f13169a) : Collections.EMPTY_LIST;
            int size = e11.size();
            C5248F c5248f2 = this.f12659h;
            if (size < c5248f2.f57894b) {
                c5248f2.l(e11.size(), this.f12659h.f57894b);
                this.f12660i.s(e11.size(), this.f12660i.size());
                z6 = z5;
            } else {
                int size2 = e11.size() - this.f12659h.f57894b;
                int i23 = 0;
                while (i23 < size2) {
                    C5248F c5248f3 = this.f12659h;
                    c5248f3.g(androidx.compose.runtime.d.j(e11.get(c5248f3.f57894b)));
                    this.f12660i.add(new C0710p("display cutout rect " + this.f12659h.f57894b));
                    i23++;
                    z6 = z5;
                }
            }
            List list = e11;
            int size3 = list.size();
            for (int i24 = 0; i24 < size3; i24++) {
                Rect rect = (Rect) e11.get(i24);
                InterfaceC3475b0 interfaceC3475b0 = (InterfaceC3475b0) this.f12659h.b(i24);
                if (!Intrinsics.areEqual(interfaceC3475b0.getValue(), rect)) {
                    interfaceC3475b0.setValue(rect);
                    z6 = z5;
                }
            }
            if (!list.isEmpty()) {
                z10 = z5;
            }
        }
        if ((z10 || this.f12658g.e() != 0) && z6) {
            E0 e02 = this.f12658g;
            e02.g(e02.e() + 1);
            synchronized (r0.n.f54460c) {
                C5253K c5253k = r0.n.f54467j.f54432h;
                if (c5253k != null) {
                    boolean z12 = z5;
                    z11 = c5253k.h() == z12 ? z12 : false;
                }
            }
            if (z11) {
                r0.n.a();
            }
        }
    }

    @Override // R1.AbstractC0752d0
    public final void d(R1.m0 m0Var) {
        boolean z5 = false;
        this.f12654c = false;
        int d7 = m0Var.f13183a.d();
        this.f12655d &= ~d7;
        this.f12656e = null;
        t0 t0Var = (t0) androidx.compose.ui.layout.b.f20929c.b(d7);
        if (t0Var != null) {
            Object g8 = this.f12657f.g(t0Var);
            Intrinsics.checkNotNull(g8);
            v0 v0Var = (v0) g8;
            v0Var.f12691c.g(BitmapDescriptorFactory.HUE_RED);
            v0Var.f12693e.g(1.0f);
            v0Var.f12692d.h(0L);
            v0Var.f12691c.g(BitmapDescriptorFactory.HUE_RED);
            ((h0.H0) v0Var.f12690b).setValue(Boolean.FALSE);
            v0Var.f12698j = -1L;
            v0Var.f12699k = -1L;
            E0 e02 = this.f12658g;
            e02.g(e02.e() + 1);
            synchronized (r0.n.f54460c) {
                C5253K c5253k = r0.n.f54467j.f54432h;
                if (c5253k != null) {
                    if (c5253k.h()) {
                        z5 = true;
                    }
                }
            }
            if (z5) {
                r0.n.a();
            }
        }
    }

    @Override // R1.AbstractC0752d0
    public final void e(R1.m0 m0Var) {
        this.f12654c = true;
    }

    @Override // R1.AbstractC0752d0
    public final H0 f(H0 h02, List list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            R1.m0 m0Var = (R1.m0) list.get(i10);
            t0 t0Var = (t0) androidx.compose.ui.layout.b.f20929c.b(m0Var.f13183a.d());
            if (t0Var != null) {
                Object g8 = this.f12657f.g(t0Var);
                Intrinsics.checkNotNull(g8);
                v0 v0Var = (v0) g8;
                if (((Boolean) ((h0.H0) v0Var.f12690b).getValue()).booleanValue()) {
                    AbstractC0768l0 abstractC0768l0 = m0Var.f13183a;
                    v0Var.f12691c.g(abstractC0768l0.c());
                    v0Var.f12693e.g(abstractC0768l0.a());
                    v0Var.f12692d.h(abstractC0768l0.b());
                }
            }
        }
        J(h02);
        return h02;
    }

    @Override // R1.AbstractC0752d0
    public final io.sentry.internal.debugmeta.b g(R1.m0 m0Var, io.sentry.internal.debugmeta.b bVar) {
        H0 h02 = this.f12656e;
        boolean z5 = false;
        this.f12654c = false;
        this.f12656e = null;
        if (m0Var.f13183a.b() > 0 && h02 != null) {
            int d7 = m0Var.f13183a.d();
            this.f12655d |= d7;
            t0 t0Var = (t0) androidx.compose.ui.layout.b.f20929c.b(d7);
            if (t0Var != null) {
                Object g8 = this.f12657f.g(t0Var);
                Intrinsics.checkNotNull(g8);
                v0 v0Var = (v0) g8;
                I1.b i10 = h02.f13098a.i(d7);
                long j10 = (i10.f6917a << 48) | (i10.f6918b << 32) | (i10.f6919c << 16) | i10.f6920d;
                long j11 = v0Var.f12696h;
                if (!j0.g(j10, j11)) {
                    v0Var.f12698j = j11;
                    v0Var.f12699k = j10;
                    ((h0.H0) v0Var.f12690b).setValue(Boolean.TRUE);
                    AbstractC0768l0 abstractC0768l0 = m0Var.f13183a;
                    v0Var.f12691c.g(abstractC0768l0.c());
                    v0Var.f12693e.g(abstractC0768l0.a());
                    v0Var.f12692d.h(abstractC0768l0.b());
                    E0 e02 = this.f12658g;
                    e02.g(e02.e() + 1);
                    synchronized (r0.n.f54460c) {
                        C5253K c5253k = r0.n.f54467j.f54432h;
                        if (c5253k != null) {
                            if (c5253k.h()) {
                                z5 = true;
                            }
                        }
                    }
                    if (z5) {
                        r0.n.a();
                        return bVar;
                    }
                }
            }
        }
        return bVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        WeakHashMap weakHashMap = R1.W.f13115a;
        R1.N.c(view, this);
        R1.m0.a(view, this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        WeakHashMap weakHashMap = R1.W.f13115a;
        R1.N.c(view, null);
        R1.m0.a(view, null);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f12654c) {
            this.f12655d = 0;
            this.f12654c = false;
            H0 h02 = this.f12656e;
            if (h02 != null) {
                J(h02);
                this.f12656e = null;
            }
        }
    }
}
