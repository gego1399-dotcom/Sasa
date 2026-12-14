package com.deliveryhero.adtechsdk.data.data_source;

import A2.k;
import Bj.g;
import Bj.h;
import C2.P;
import G2.e;
import I2.AbstractC0483a;
import P2.u;
import P4.y;
import T2.p;
import V2.d;
import V2.i;
import V2.j;
import V2.n;
import android.net.Uri;
import android.util.Size;
import androidx.media3.exoplayer.offline.DownloadRequest;
import c3.AbstractC1557a;
import c3.C1572p;
import c3.Y;
import com.deliveryhero.adtechsdk.data.model.PreferredResolution;
import com.huawei.hms.flutter.map.constants.Param;
import dl.AbstractC3026C;
import dl.C3056n;
import dl.G;
import dl.InterfaceC3028E;
import dl.InterfaceC3054m;
import hd.F;
import hd.J;
import hd.l0;
import io.sentry.protocol.User;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import k3.l;
import k3.q;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import z2.C5395v;
import z2.C5398y;
import z2.E;
import z2.V;
import z2.W;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J0\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ0\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b\u001c\u0010\u001bJ*\u0010 \u001a\u00020\u001f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010$R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010%¨\u0006&"}, d2 = {"Lcom/deliveryhero/adtechsdk/data/data_source/VideoAssetDataSource;", "", "Ldl/C;", "ioDispatcher", "Ldl/E;", "coroutineExceptionHandler", "Ldl/G;", "coroutineScope", "Lcom/deliveryhero/adtechsdk/data/data_source/DownloadDependenciesResolver;", "downloadDependenciesResolver", "<init>", "(Ldl/C;Ldl/E;Ldl/G;Lcom/deliveryhero/adtechsdk/data/data_source/DownloadDependenciesResolver;)V", "Landroid/net/Uri;", Param.URI, "LV2/n;", "downloadManager", "LG2/e;", "cacheDataSourceFactory", "Lcom/deliveryhero/adtechsdk/data/model/PreferredResolution;", "preferredResolution", "", "launchDownloadIfNeeded", "(Landroid/net/Uri;LV2/n;LG2/e;Lcom/deliveryhero/adtechsdk/data/model/PreferredResolution;)V", "", User.JsonKeys.ID, "Landroidx/media3/exoplayer/offline/DownloadRequest;", "createDownloadRequest", "(Ljava/lang/String;Landroid/net/Uri;Lcom/deliveryhero/adtechsdk/data/model/PreferredResolution;LG2/e;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createHlsDownloadRequest", "", "isCacheEnabled", "Lz2/y;", "getMediaItem", "(Landroid/net/Uri;ZLcom/deliveryhero/adtechsdk/data/model/PreferredResolution;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ldl/C;", "Ldl/E;", "Ldl/G;", "Lcom/deliveryhero/adtechsdk/data/data_source/DownloadDependenciesResolver;", "adtechsdk-video_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class VideoAssetDataSource {
    private final InterfaceC3028E coroutineExceptionHandler;
    private final G coroutineScope;
    private final DownloadDependenciesResolver downloadDependenciesResolver;
    private final AbstractC3026C ioDispatcher;

    public VideoAssetDataSource(AbstractC3026C ioDispatcher, InterfaceC3028E coroutineExceptionHandler, G coroutineScope, DownloadDependenciesResolver downloadDependenciesResolver) {
        Intrinsics.d(ioDispatcher, "ioDispatcher");
        Intrinsics.d(coroutineExceptionHandler, "coroutineExceptionHandler");
        Intrinsics.d(coroutineScope, "coroutineScope");
        Intrinsics.d(downloadDependenciesResolver, "downloadDependenciesResolver");
        this.ioDispatcher = ioDispatcher;
        this.coroutineExceptionHandler = coroutineExceptionHandler;
        this.coroutineScope = coroutineScope;
        this.downloadDependenciesResolver = downloadDependenciesResolver;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object createDownloadRequest(String str, Uri uri, PreferredResolution preferredResolution, e eVar, Continuation<? super DownloadRequest> continuation) {
        if (P.I(uri) == 2) {
            return createHlsDownloadRequest(str, uri, preferredResolution, eVar, continuation);
        }
        F f6 = J.f46228b;
        return new DownloadRequest(str, uri, null, l0.f46302e, null, null, null, null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r10v3, types: [com.deliveryhero.adtechsdk.data.data_source.VideoAssetDataSource$createHlsDownloadRequest$2$2, java.lang.Object] */
    public final Object createHlsDownloadRequest(final String str, Uri uri, PreferredResolution preferredResolution, e eVar, Continuation<? super DownloadRequest> continuation) {
        AbstractC1557a c2;
        final C3056n c3056n = new C3056n(1, g.intercepted(continuation));
        c3056n.s();
        C5398y b7 = C5398y.b(uri);
        V v10 = new V();
        int width = preferredResolution.getSize().getWidth();
        int height = preferredResolution.getSize().getHeight();
        v10.f58815a = width;
        v10.f58816b = height;
        W w6 = new W(v10);
        int i10 = j.n;
        C5395v c5395v = b7.f58972b;
        c5395v.getClass();
        Uri uri2 = c5395v.f58964a;
        String str2 = c5395v.f58965b;
        boolean z5 = P.J(uri2, str2) == 4;
        y.k(z5 || eVar != null);
        if (z5 && eVar == null) {
            c2 = null;
        } else {
            c2 = (P.J(uri2, str2) == 4 ? new Y(eVar, new l()) : new C1572p(eVar, q.f50486a)).c(b7);
        }
        final j jVar = new j(b7, c2, w6, new u(24, new AbstractC0483a[0]));
        c3056n.u(new Function1<Throwable, Unit>() { // from class: com.deliveryhero.adtechsdk.data.data_source.VideoAssetDataSource$createHlsDownloadRequest$2$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
                invoke2(th2);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                j.this.b();
            }
        });
        ?? r10 = new d() { // from class: com.deliveryhero.adtechsdk.data.data_source.VideoAssetDataSource$createHlsDownloadRequest$2$2
            @Override // V2.d
            public void onPrepareError(j helper, IOException e10) {
                Intrinsics.d(helper, "helper");
                Intrinsics.d(e10, "e");
                if (c3056n.i()) {
                    InterfaceC3054m interfaceC3054m = c3056n;
                    Result.Companion companion = Result.INSTANCE;
                    interfaceC3054m.resumeWith(Result.m66constructorimpl(ResultKt.createFailure(e10)));
                }
                helper.b();
            }

            @Override // V2.d
            public void onPrepared(j helper, boolean tracksInfoAvailable) {
                ArrayList arrayList;
                Intrinsics.d(helper, "helper");
                String str3 = str;
                C5395v c5395v2 = helper.f16471a;
                Uri uri3 = c5395v2.f58964a;
                String p10 = E.p(c5395v2.f58965b);
                String str4 = c5395v2.f58967d;
                int i11 = helper.f16472b;
                if (i11 == 2) {
                    y.x(i11 == 2);
                    y.x(helper.f16477g);
                    y.x(helper.f16478h);
                    arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    int length = helper.m.length;
                    for (int i12 = 0; i12 < length; i12++) {
                        arrayList2.clear();
                        int length2 = helper.m[i12].length;
                        for (int i13 = 0; i13 < length2; i13++) {
                            arrayList2.addAll(helper.m[i12][i13]);
                        }
                        arrayList.addAll(helper.f16480j.f16469j[i12].g(arrayList2));
                    }
                } else {
                    arrayList = null;
                }
                List list = arrayList;
                if (arrayList == null) {
                    F f6 = J.f46228b;
                    list = l0.f46302e;
                }
                DownloadRequest downloadRequest = new DownloadRequest(str3, uri3, p10, list, null, str4, null, null, null);
                if (c3056n.i()) {
                    c3056n.resumeWith(Result.m66constructorimpl(downloadRequest));
                }
                helper.b();
            }
        };
        y.x(jVar.f16479i == null);
        jVar.f16479i = r10;
        if (jVar.f16472b != 0) {
            c2.getClass();
            jVar.f16480j = new i(c2, jVar);
        } else {
            jVar.f16476f.post(new p(2, jVar, (Object) r10));
        }
        Object r5 = c3056n.r();
        if (r5 == h.getCOROUTINE_SUSPENDED()) {
            k.Q(continuation);
        }
        return r5;
    }

    public static /* synthetic */ Object getMediaItem$default(VideoAssetDataSource videoAssetDataSource, Uri uri, boolean z5, PreferredResolution preferredResolution, Continuation continuation, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            preferredResolution = new PreferredResolution(new Size(Integer.MAX_VALUE, Integer.MAX_VALUE));
        }
        return videoAssetDataSource.getMediaItem(uri, z5, preferredResolution, continuation);
    }

    private final void launchDownloadIfNeeded(Uri uri, n downloadManager, e cacheDataSourceFactory, PreferredResolution preferredResolution) {
        dl.J.x(this.coroutineScope, this.ioDispatcher.plus(this.coroutineExceptionHandler), null, new VideoAssetDataSource$launchDownloadIfNeeded$1(uri, downloadManager, this, preferredResolution, cacheDataSourceFactory, null), 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getMediaItem(android.net.Uri r6, boolean r7, com.deliveryhero.adtechsdk.data.model.PreferredResolution r8, kotlin.coroutines.Continuation<? super z2.C5398y> r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof com.deliveryhero.adtechsdk.data.data_source.VideoAssetDataSource$getMediaItem$1
            if (r0 == 0) goto L13
            r0 = r9
            com.deliveryhero.adtechsdk.data.data_source.VideoAssetDataSource$getMediaItem$1 r0 = (com.deliveryhero.adtechsdk.data.data_source.VideoAssetDataSource$getMediaItem$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.adtechsdk.data.data_source.VideoAssetDataSource$getMediaItem$1 r0 = new com.deliveryhero.adtechsdk.data.data_source.VideoAssetDataSource$getMediaItem$1
            r0.<init>(r5, r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L42
            if (r2 != r3) goto L3a
            java.lang.Object r6 = r0.L$2
            z2.y r6 = (z2.C5398y) r6
            java.lang.Object r7 = r0.L$1
            r8 = r7
            com.deliveryhero.adtechsdk.data.model.PreferredResolution r8 = (com.deliveryhero.adtechsdk.data.model.PreferredResolution) r8
            java.lang.Object r7 = r0.L$0
            android.net.Uri r7 = (android.net.Uri) r7
            kotlin.ResultKt.a(r9)
            r4 = r9
            r9 = r6
            r6 = r7
            r7 = r4
            goto L5d
        L3a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L42:
            kotlin.ResultKt.a(r9)
            z2.y r9 = z2.C5398y.b(r6)
            if (r7 != 0) goto L4c
            return r9
        L4c:
            com.deliveryhero.adtechsdk.data.data_source.DownloadDependenciesResolver r7 = r5.downloadDependenciesResolver
            r0.L$0 = r6
            r0.L$1 = r8
            r0.L$2 = r9
            r0.label = r3
            java.lang.Object r7 = r7.resolve(r0)
            if (r7 != r1) goto L5d
            return r1
        L5d:
            kotlin.Pair r7 = (kotlin.Pair) r7
            if (r7 != 0) goto L62
            return r9
        L62:
            java.lang.Object r0 = r7.f50799a
            V2.n r0 = (V2.n) r0
            java.lang.Object r7 = r7.f50800b
            G2.e r7 = (G2.e) r7
            r5.launchDownloadIfNeeded(r6, r0, r7, r8)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.adtechsdk.data.data_source.VideoAssetDataSource.getMediaItem(android.net.Uri, boolean, com.deliveryhero.adtechsdk.data.model.PreferredResolution, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
