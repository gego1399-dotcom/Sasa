package com.deliveryhero.adtechsdk.data.data_source;

import Bj.h;
import Cj.e;
import Cj.i;
import Rh.C;
import V2.C0970b;
import V2.n;
import android.net.Uri;
import androidx.media3.exoplayer.offline.DownloadRequest;
import com.deliveryhero.adtechsdk.data.extension.UriExtensionsKt;
import com.deliveryhero.adtechsdk.data.model.PreferredResolution;
import dl.G;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ldl/G;", "", "<anonymous>", "(Ldl/G;)V"}, k = 3, mv = {2, 1, 0})
@e(c = "com.deliveryhero.adtechsdk.data.data_source.VideoAssetDataSource$launchDownloadIfNeeded$1", f = "VideoAssetDataSource.kt", l = {75}, m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class VideoAssetDataSource$launchDownloadIfNeeded$1 extends i implements Function2 {
    final /* synthetic */ G2.e $cacheDataSourceFactory;
    final /* synthetic */ n $downloadManager;
    final /* synthetic */ PreferredResolution $preferredResolution;
    final /* synthetic */ Uri $uri;
    int label;
    final /* synthetic */ VideoAssetDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoAssetDataSource$launchDownloadIfNeeded$1(Uri uri, n nVar, VideoAssetDataSource videoAssetDataSource, PreferredResolution preferredResolution, G2.e eVar, Continuation<? super VideoAssetDataSource$launchDownloadIfNeeded$1> continuation) {
        super(2, continuation);
        this.$uri = uri;
        this.$downloadManager = nVar;
        this.this$0 = videoAssetDataSource;
        this.$preferredResolution = preferredResolution;
        this.$cacheDataSourceFactory = eVar;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoAssetDataSource$launchDownloadIfNeeded$1(this.$uri, this.$downloadManager, this.this$0, this.$preferredResolution, this.$cacheDataSourceFactory, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(G g8, Continuation<? super Unit> continuation) {
        return ((VideoAssetDataSource$launchDownloadIfNeeded$1) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        VideoAssetDataSource$launchDownloadIfNeeded$1 videoAssetDataSource$launchDownloadIfNeeded$1;
        Object coroutine_suspended = h.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.a(obj);
            String downloadId = UriExtensionsKt.toDownloadId(this.$uri);
            C0970b d7 = this.$downloadManager.f16507a.d(downloadId);
            if (CollectionsKt.D(CollectionsKt.listOf(new Integer(3), new Integer(2), new Integer(0), new Integer(7)), d7 != null ? new Integer(d7.f16449b) : null)) {
                return Unit.INSTANCE;
            }
            VideoAssetDataSource videoAssetDataSource = this.this$0;
            Uri uri = this.$uri;
            PreferredResolution preferredResolution = this.$preferredResolution;
            G2.e eVar = this.$cacheDataSourceFactory;
            this.label = 1;
            videoAssetDataSource$launchDownloadIfNeeded$1 = this;
            obj = videoAssetDataSource.createDownloadRequest(downloadId, uri, preferredResolution, eVar, videoAssetDataSource$launchDownloadIfNeeded$1);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.a(obj);
            videoAssetDataSource$launchDownloadIfNeeded$1 = this;
        }
        n nVar = videoAssetDataSource$launchDownloadIfNeeded$1.$downloadManager;
        nVar.f16510d++;
        nVar.f16508b.obtainMessage(7, 0, 0, (DownloadRequest) obj).sendToTarget();
        n nVar2 = videoAssetDataSource$launchDownloadIfNeeded$1.$downloadManager;
        if (nVar2.f16511e) {
            nVar2.f16511e = false;
            nVar2.f16510d++;
            nVar2.f16508b.obtainMessage(2, 0, 0).sendToTarget();
            boolean d8 = nVar2.d();
            Iterator it = nVar2.f16509c.iterator();
            if (it.hasNext()) {
                throw C.h(it);
            }
            if (d8) {
                nVar2.a();
            }
        }
        return Unit.INSTANCE;
    }
}
