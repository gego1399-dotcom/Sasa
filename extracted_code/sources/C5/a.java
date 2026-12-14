package C5;

import com.braze.brazeplugin.BrazeBannerView;
import ph.C4589b;

/* loaded from: classes3.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2573a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ double f2574b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2575c;

    public /* synthetic */ a(Object obj, double d7, int i10) {
        this.f2573a = i10;
        this.f2575c = obj;
        this.f2574b = d7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2573a) {
            case 0:
                BrazeBannerView.lambda$2$lambda$1((BrazeBannerView) this.f2575c, this.f2574b);
                break;
            default:
                Sh.h hVar = ((C4589b) this.f2575c).f53985k;
                if (hVar != null) {
                    hVar.success(Double.valueOf(this.f2574b));
                    break;
                }
                break;
        }
    }
}
