package D;

import F.R0;
import M0.C0596o;
import S0.AbstractC0880o;
import S0.AbstractC0882q;
import T0.AbstractC0931u0;
import T0.c1;
import android.view.KeyEvent;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import dl.E0;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: D.x, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public class C0250x extends AbstractC0236i {

    /* renamed from: K, reason: collision with root package name */
    public M0.w f3023K;

    @Override // D.AbstractC0236i
    public final M0.O O0() {
        return null;
    }

    @Override // D.AbstractC0236i
    public final boolean U0(KeyEvent keyEvent) {
        return false;
    }

    @Override // D.AbstractC0236i
    public final void V0(KeyEvent keyEvent) {
        this.f2932w.invoke();
    }

    @Override // D.AbstractC0236i, S0.z0
    public final void X() {
        super.X();
        if (this.f3023K != null) {
            this.f3023K = null;
            R0();
        }
    }

    @Override // D.AbstractC0236i, S0.z0
    public final void f(C0596o c0596o, M0.p pVar, long j10) {
        super.f(c0596o, pVar, j10);
        Continuation continuation = null;
        int i10 = 0;
        if (pVar != M0.p.f10017b) {
            if (pVar != M0.p.f10018c || this.f3023K == null) {
                return;
            }
            List list = c0596o.f10011a;
            int size = list.size();
            while (i10 < size) {
                M0.w wVar = (M0.w) list.get(i10);
                if (wVar.b() && !Intrinsics.areEqual(wVar, this.f3023K)) {
                    this.f3023K = null;
                    R0();
                    return;
                }
                i10++;
            }
            return;
        }
        M0.w wVar2 = this.f3023K;
        if (wVar2 == null) {
            if (R0.e(c0596o, true)) {
                M0.w wVar3 = (M0.w) c0596o.f10011a.get(0);
                wVar3.a();
                this.f3023K = wVar3;
                if (this.f2931v) {
                    long j11 = wVar3.f10028c;
                    G.j jVar = this.f2927q;
                    if (jVar != null) {
                        G.l lVar = new G.l(j11);
                        if (P0()) {
                            this.f2925H = dl.J.x(y0(), null, null, new A.F(jVar, lVar, this, continuation, 2), 3);
                            return;
                        } else {
                            this.f2919B = lVar;
                            dl.J.x(y0(), null, null, new C0233f(jVar, lVar, null), 3);
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        List list2 = c0596o.f10011a;
        int size2 = list2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            if (!M0.v.b((M0.w) list2.get(i11))) {
                long r02 = AbstractC0880o.g(this).f20970x.r0(((c1) AbstractC0882q.e(this, AbstractC0931u0.f15478s)).d());
                float max = Math.max(BitmapDescriptorFactory.HUE_RED, Float.intBitsToFloat((int) (r02 >> 32)) - ((int) (j10 >> 32))) / 2.0f;
                float max2 = Math.max(BitmapDescriptorFactory.HUE_RED, Float.intBitsToFloat((int) (r02 & 4294967295L)) - ((int) (j10 & 4294967295L))) / 2.0f;
                long floatToRawIntBits = (Float.floatToRawIntBits(max2) & 4294967295L) | (Float.floatToRawIntBits(max) << 32);
                int size3 = list2.size();
                while (i10 < size3) {
                    M0.w wVar4 = (M0.w) list2.get(i10);
                    if (wVar4.b() || M0.v.e(wVar4, j10, floatToRawIntBits)) {
                        this.f3023K = null;
                        R0();
                        return;
                    }
                    i10++;
                }
                return;
            }
        }
        ((M0.w) list2.get(0)).a();
        if (this.f2931v) {
            long j12 = wVar2.f10028c;
            G.j jVar2 = this.f2927q;
            if (jVar2 != null) {
                E0 e02 = this.f2925H;
                if (e02 == null || !e02.i()) {
                    G.l lVar2 = this.f2919B;
                    if (lVar2 != null) {
                        dl.J.x(y0(), null, null, new C0233f(lVar2, jVar2, null, 1), 3);
                    }
                } else {
                    dl.J.x(y0(), null, null, new C0231d(this, j12, jVar2, (Continuation) null, 1), 3);
                }
                this.f2919B = null;
            }
            this.f2932w.invoke();
        }
        this.f3023K = null;
    }
}
