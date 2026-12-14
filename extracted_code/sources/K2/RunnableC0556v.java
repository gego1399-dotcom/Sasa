package K2;

import I2.C0503v;
import com.deliveryhero.adtechsdk.data.data_source.VideoAssetDataSource$createHlsDownloadRequest$2$2;
import com.incognia.internal.Lsv;

/* renamed from: K2.v, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC0556v implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9052a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f9053b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f9054c;

    public /* synthetic */ RunnableC0556v(boolean z5, int i10, Object obj) {
        this.f9052a = i10;
        this.f9054c = obj;
        this.f9053b = z5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f9052a;
        boolean z5 = this.f9053b;
        Object obj = this.f9054c;
        switch (i10) {
            case 0:
                I2.C c2 = ((C0557w) obj).f9056b;
                String str = C2.P.f2293a;
                I2.I i11 = c2.f6940a;
                if (i11.f6990h0 != z5) {
                    i11.f6990h0 = z5;
                    i11.n.e(23, new C0503v(z5, 1));
                    break;
                }
                break;
            case 1:
                V2.j jVar = (V2.j) obj;
                VideoAssetDataSource$createHlsDownloadRequest$2$2 videoAssetDataSource$createHlsDownloadRequest$2$2 = jVar.f16479i;
                videoAssetDataSource$createHlsDownloadRequest$2$2.getClass();
                videoAssetDataSource$createHlsDownloadRequest$2$2.onPrepared(jVar, z5);
                break;
            default:
                Lsv.W((Throwable) obj, z5);
                break;
        }
    }
}
