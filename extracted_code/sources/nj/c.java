package nj;

import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import lj.C4169d;

/* loaded from: classes4.dex */
public final class c implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n[] f53115a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f53116b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f53117c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f53118d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f53119e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b f53120f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C4169d f53121g;

    public c(n[] nVarArr, h hVar, i iVar, b bVar, k kVar, b bVar2, C4169d c4169d) {
        this.f53115a = nVarArr;
        this.f53116b = hVar;
        this.f53117c = iVar;
        this.f53118d = bVar;
        this.f53119e = kVar;
        this.f53120f = bVar2;
        this.f53121g = c4169d;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n[] nVarArr = this.f53115a;
        nVarArr[0].b("open", this.f53116b);
        nVarArr[0].b(UiComponentContainer.RESULT_ERROR, this.f53117c);
        nVarArr[0].b("close", this.f53118d);
        b bVar = this.f53120f;
        k kVar = this.f53119e;
        kVar.b("close", bVar);
        kVar.b("upgrading", this.f53121g);
    }
}
