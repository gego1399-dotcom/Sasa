package H1;

import C2.C0210c;
import C2.K;
import C2.P;
import I2.B;
import I2.C;
import K2.C0557w;
import P4.y;
import android.media.AudioRecord;
import android.os.Looper;
import android.view.View;
import com.braze.ui.contentcards.adapters.ContentCardAdapter;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.oppwa.mobile.connect.checkout.dialog.CardBrandSelectionLayout;
import io.flutter.plugin.common.MethodChannel;
import java.util.Arrays;
import java.util.function.IntConsumer;
import mi.K0;
import ph.C4589b;
import ug.EnumC4949v;
import ug.h0;

/* loaded from: classes3.dex */
public final /* synthetic */ class j implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6075a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f6076b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6077c;

    public /* synthetic */ j(int i10, int i11, Object obj) {
        this.f6075a = i11;
        this.f6077c = obj;
        this.f6076b = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f6075a;
        int i11 = 2;
        int i12 = 1;
        int i13 = this.f6076b;
        Object obj = this.f6077c;
        switch (i10) {
            case 0:
                ((b) obj).k(i13);
                break;
            case 1:
                C c2 = ((C0557w) obj).f9056b;
                String str = P.f2293a;
                C0210c c0210c = c2.f6940a.f6956D;
                B b7 = new B(i13);
                c0210c.getClass();
                y.x(Looper.myLooper() == ((K) c0210c.f2324c).f2281a.getLooper());
                c0210c.f2322a++;
                c0210c.d(new Aa.c(i11, c0210c, b7));
                c0210c.f(Integer.valueOf(i13));
                break;
            case 2:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) obj;
                View view = (View) sideSheetBehavior.f31375p.get();
                if (view != null) {
                    sideSheetBehavior.z(view, i13, false);
                    break;
                }
                break;
            case 3:
                ((IntConsumer) obj).accept(i13);
                break;
            case 4:
                ((CardBrandSelectionLayout) obj).a(i13);
                break;
            case 5:
                Ae.d dVar = ((io.flutter.plugin.platform.f) obj).f47423b.f47425b;
                if ((4 & i13) == 0) {
                    ((MethodChannel) dVar.f803a).a("SystemChrome.systemUIChange", Arrays.asList(Boolean.TRUE), null);
                    break;
                } else {
                    ((MethodChannel) dVar.f803a).a("SystemChrome.systemUIChange", Arrays.asList(Boolean.FALSE), null);
                    break;
                }
            case 6:
                C4589b c4589b = (C4589b) obj;
                short[] sArr = new short[i13];
                while (c4589b.f53984j && !Thread.currentThread().isInterrupted()) {
                    try {
                        AudioRecord audioRecord = c4589b.f53980f;
                        int read = audioRecord != null ? audioRecord.read(sArr, 0, i13) : 0;
                        if (read > 0) {
                            double d7 = 0.0d;
                            for (int i14 = 0; i14 < read; i14++) {
                                short s6 = sArr[i14];
                                d7 += s6 * s6;
                            }
                            c4589b.f53986l.post(new C5.a(c4589b, Math.max(0.0d, Math.min(80.0d, Math.log10(Math.sqrt(d7 / read) + 1) * 20)) / 80.0d, i12));
                        }
                        Thread.sleep(50L);
                    } catch (Exception unused) {
                        return;
                    }
                }
            case 7:
                ((ContentCardAdapter) obj).notifyItemChanged(i13);
                break;
            case 8:
                ((io.flutter.plugin.common.a) obj).error("Could not copy the pixels", "result was " + i13, null);
                break;
            default:
                h0 h0Var = (h0) obj;
                h0Var.g();
                String f6 = i13 != 1 ? i13 != 2 ? i13 != 3 ? i13 != 4 ? i13 != 5 ? j0.f.f(i13, "Failed to start advertising: ") : "Feature unsupported" : "Internal error" : "Already started" : "Too many advertisers" : "Data too large";
                EnumC4949v enumC4949v = EnumC4949v.f55779g;
                h0Var.f55677l = enumC4949v;
                h0Var.f55670e.a(enumC4949v, f6, new K0(24));
                break;
        }
    }

    public /* synthetic */ j(int i10, C4589b c4589b) {
        this.f6075a = 6;
        this.f6076b = i10;
        this.f6077c = c4589b;
    }
}
