package S9;

import android.content.Context;
import android.webkit.WebSettings;
import h0.H0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final /* synthetic */ class d implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15063a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f15064b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f15065c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f15066d;

    public /* synthetic */ d(a aVar, String str, f fVar) {
        this.f15064b = aVar;
        this.f15065c = str;
        this.f15066d = fVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f15063a) {
            case 0:
                Context factoryContext = (Context) obj;
                Intrinsics.d(factoryContext, "factoryContext");
                boolean booleanValue = ((Boolean) ((H0) this.f15066d.f15071c).getValue()).booleanValue();
                e eVar = new e(factoryContext);
                eVar.f15067a = booleanValue;
                eVar.setBackgroundColor(0);
                WebSettings settings = eVar.getSettings();
                settings.setJavaScriptEnabled(true);
                settings.setDomStorageEnabled(true);
                settings.setLoadsImagesAutomatically(true);
                settings.setBlockNetworkLoads(false);
                settings.setBlockNetworkImage(false);
                settings.setCacheMode(-1);
                settings.setUseWideViewPort(true);
                settings.setLoadWithOverviewMode(true);
                eVar.setWebViewClient(this.f15064b);
                eVar.onResume();
                eVar.loadUrl(this.f15065c);
                return eVar;
            default:
                e webView = (e) obj;
                Intrinsics.d(webView, "webView");
                webView.setWebViewClient(this.f15064b);
                String url = webView.getUrl();
                String str = this.f15065c;
                if (!Intrinsics.areEqual(url, str)) {
                    webView.loadUrl(str);
                }
                boolean expansionState = webView.getExpansionState();
                f fVar = this.f15066d;
                if (expansionState != ((Boolean) ((H0) fVar.f15071c).getValue()).booleanValue()) {
                    webView.f15067a = ((Boolean) ((H0) fVar.f15071c).getValue()).booleanValue();
                }
                return Unit.INSTANCE;
        }
    }

    public /* synthetic */ d(f fVar, a aVar, String str) {
        this.f15066d = fVar;
        this.f15064b = aVar;
        this.f15065c = str;
    }
}
