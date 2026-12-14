package O1;

import Fi.N;
import android.util.Log;
import androidx.recyclerview.widget.AbstractC1381o0;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.internal.C2040l;

/* loaded from: classes3.dex */
public final class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11006a;

    /* renamed from: b, reason: collision with root package name */
    public final int f11007b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11008c;

    public /* synthetic */ a(int i10, int i11, Object obj) {
        this.f11006a = i11;
        this.f11008c = obj;
        this.f11007b = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f11006a) {
            case 0:
                H1.b bVar = (H1.b) ((N) this.f11008c).f5207b;
                if (bVar != null) {
                    bVar.k(this.f11007b);
                    break;
                }
                break;
            case 1:
                try {
                    Thread.sleep((long) ((Math.random() * 500.0d) + 500.0d));
                } catch (InterruptedException unused) {
                }
                ((Xe.c) this.f11008c).d3(this.f11007b);
                break;
            case 2:
                ((C2040l) this.f11008c).b(this.f11007b);
                break;
            default:
                RecyclerView recyclerView = ((com.google.android.material.datepicker.k) this.f11008c).f31294K;
                if (!recyclerView.f22159x) {
                    AbstractC1381o0 abstractC1381o0 = recyclerView.n;
                    if (abstractC1381o0 != null) {
                        abstractC1381o0.smoothScrollToPosition(recyclerView, recyclerView.f22120W0, this.f11007b);
                        break;
                    } else {
                        Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                        break;
                    }
                }
                break;
        }
    }
}
