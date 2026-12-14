package com.deliveryhero.adtechsdk.data.data_source;

import P4.y;
import Vb.c;
import android.content.Context;
import com.deliveryhero.adtechsdk.R;
import dl.AbstractC3026C;
import dl.G;
import dl.J;
import dl.M;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.a;
import org.chromium.net.impl.JavaUploadDataSinkBase;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u0012\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015R\u001e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/deliveryhero/adtechsdk/data/data_source/OmJsSdkDataSource;", "", "Landroid/content/Context;", "context", "Ldl/G;", "sdkScope", "Ldl/C;", "ioDispatcher", "<init>", "(Landroid/content/Context;Ldl/G;Ldl/C;)V", "", "getOrLoadOmJsSdk", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadOmidJsSdk", "(Landroid/content/Context;)Ljava/lang/String;", "", "init", "()V", "getOmJsSdk", "Landroid/content/Context;", "Ldl/G;", "Ldl/C;", "Ldl/M;", "omJsSdkDeferred", "Ldl/M;", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes.dex */
public final class OmJsSdkDataSource {
    private final Context context;
    private final AbstractC3026C ioDispatcher;
    private M omJsSdkDeferred;
    private final G sdkScope;

    public OmJsSdkDataSource(Context context, G sdkScope, AbstractC3026C ioDispatcher) {
        Intrinsics.d(context, "context");
        Intrinsics.d(sdkScope, "sdkScope");
        Intrinsics.d(ioDispatcher, "ioDispatcher");
        this.context = context;
        this.sdkScope = sdkScope;
        this.ioDispatcher = ioDispatcher;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0045, code lost:
    
        if (r7 == r1) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0066 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0067 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getOrLoadOmJsSdk(kotlin.coroutines.Continuation<? super java.lang.String> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.deliveryhero.adtechsdk.data.data_source.OmJsSdkDataSource$getOrLoadOmJsSdk$1
            if (r0 == 0) goto L13
            r0 = r7
            com.deliveryhero.adtechsdk.data.data_source.OmJsSdkDataSource$getOrLoadOmJsSdk$1 r0 = (com.deliveryhero.adtechsdk.data.data_source.OmJsSdkDataSource$getOrLoadOmJsSdk$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.adtechsdk.data.data_source.OmJsSdkDataSource$getOrLoadOmJsSdk$1 r0 = new com.deliveryhero.adtechsdk.data.data_source.OmJsSdkDataSource$getOrLoadOmJsSdk$1
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.a(r7)
            return r7
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L34:
            kotlin.ResultKt.a(r7)
            goto L48
        L38:
            kotlin.ResultKt.a(r7)
            dl.M r7 = r6.omJsSdkDeferred
            if (r7 == 0) goto L4e
            r0.label = r4
            java.lang.Object r7 = r7.g(r0)
            if (r7 != r1) goto L48
            goto L66
        L48:
            java.lang.String r7 = (java.lang.String) r7
            if (r7 != 0) goto L4d
            goto L4e
        L4d:
            return r7
        L4e:
            dl.G r7 = r6.sdkScope
            dl.C r2 = r6.ioDispatcher
            com.deliveryhero.adtechsdk.data.data_source.OmJsSdkDataSource$getOrLoadOmJsSdk$2 r4 = new com.deliveryhero.adtechsdk.data.data_source.OmJsSdkDataSource$getOrLoadOmJsSdk$2
            r5 = 0
            r4.<init>(r6, r5)
            dl.N r7 = dl.J.e(r7, r2, r4, r3)
            r6.omJsSdkDeferred = r7
            r0.label = r3
            java.lang.Object r7 = r7.g(r0)
            if (r7 != r1) goto L67
        L66:
            return r1
        L67:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.adtechsdk.data.data_source.OmJsSdkDataSource.getOrLoadOmJsSdk(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String loadOmidJsSdk(Context context) {
        InputStream openRawResource = context.getResources().openRawResource(R.raw.omsdk_v1);
        try {
            Intrinsics.checkNotNull(openRawResource);
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(openRawResource, a.f50919a), JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE);
            try {
                String O6 = c.O(bufferedReader);
                bufferedReader.close();
                y.A(openRawResource, null);
                return O6;
            } finally {
            }
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getOmJsSdk(kotlin.coroutines.Continuation<? super java.lang.String> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.deliveryhero.adtechsdk.data.data_source.OmJsSdkDataSource$getOmJsSdk$1
            if (r0 == 0) goto L13
            r0 = r5
            com.deliveryhero.adtechsdk.data.data_source.OmJsSdkDataSource$getOmJsSdk$1 r0 = (com.deliveryhero.adtechsdk.data.data_source.OmJsSdkDataSource$getOmJsSdk$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.adtechsdk.data.data_source.OmJsSdkDataSource$getOmJsSdk$1 r0 = new com.deliveryhero.adtechsdk.data.data_source.OmJsSdkDataSource$getOmJsSdk$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            kotlin.ResultKt.a(r5)     // Catch: java.lang.Exception -> L29
            goto L3f
        L29:
            r5 = move-exception
            goto L42
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L33:
            kotlin.ResultKt.a(r5)
            r0.label = r3     // Catch: java.lang.Exception -> L29
            java.lang.Object r5 = r4.getOrLoadOmJsSdk(r0)     // Catch: java.lang.Exception -> L29
            if (r5 != r1) goto L3f
            return r1
        L3f:
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Exception -> L29
            return r5
        L42:
            r0 = 0
            r4.omJsSdkDeferred = r0
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.adtechsdk.data.data_source.OmJsSdkDataSource.getOmJsSdk(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void init() {
        this.omJsSdkDeferred = J.e(this.sdkScope, this.ioDispatcher, new OmJsSdkDataSource$init$1(this, null), 2);
    }
}
