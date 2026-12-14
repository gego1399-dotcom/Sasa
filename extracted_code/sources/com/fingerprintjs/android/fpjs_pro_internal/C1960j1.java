package com.fingerprintjs.android.fpjs_pro_internal;

import com.fingerprintjs.android.fpjs_pro_internal.AbstractC1992q1;
import com.fingerprintjs.android.fpjs_pro_internal.P28427;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.security.cert.Certificate;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/j1;", "Lcom/fingerprintjs/android/fpjs_pro_internal/bz;", "d", "a"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.j1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1960j1 implements bz {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC2017x f28234a;

    /* renamed from: b, reason: collision with root package name */
    public final cj f28235b;

    /* renamed from: c, reason: collision with root package name */
    public final SSLSocketFactory f28236c;

    public C1960j1(InterfaceC2017x interfaceC2017x, cj cjVar, SSLSocketFactory sSLSocketFactory, DefaultConstructorMarker defaultConstructorMarker) {
        this.f28234a = interfaceC2017x;
        this.f28235b = cjVar;
        this.f28236c = sSLSocketFactory;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003d  */
    @Override // com.fingerprintjs.android.fpjs_pro_internal.bz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.fingerprintjs.android.fpjs_pro_internal.bx a(com.fingerprintjs.android.fpjs_pro_internal.cf r9, java.lang.Integer r10, java.lang.Integer r11, kotlin.jvm.functions.Function0 r12, kotlin.jvm.functions.Function0 r13) {
        /*
            r8 = this;
            r12.invoke()
            kotlin.Result$Companion r12 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L25
            java.lang.String r2 = r9.component5()     // Catch: java.lang.Throwable -> L25
            com.fingerprintjs.android.fpjs_pro_internal.q1 r3 = r9.setPivotYN16904()     // Catch: java.lang.Throwable -> L25
            java.util.Map r4 = r9.D8871()     // Catch: java.lang.Throwable -> L25
            com.fingerprintjs.android.fpjs_pro_internal.i1 r5 = new com.fingerprintjs.android.fpjs_pro_internal.i1     // Catch: java.lang.Throwable -> L25
            r5.<init>(r9, r8)     // Catch: java.lang.Throwable -> L25
            r1 = r8
            r6 = r10
            r7 = r11
            kotlin.Pair r9 = r1.b(r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L22
            java.lang.Object r9 = kotlin.Result.m66constructorimpl(r9)     // Catch: java.lang.Throwable -> L22
            goto L32
        L22:
            r0 = move-exception
        L23:
            r9 = r0
            goto L28
        L25:
            r0 = move-exception
            r1 = r8
            goto L23
        L28:
            kotlin.Result$Companion r10 = kotlin.Result.INSTANCE
            java.lang.Object r9 = kotlin.ResultKt.createFailure(r9)
            java.lang.Object r9 = kotlin.Result.m66constructorimpl(r9)
        L32:
            com.fingerprintjs.android.fpjs_pro_internal.N14263A23323 r9 = com.fingerprintjs.android.fpjs_pro_internal.bk.component5(r9)
            r13.invoke()
            boolean r10 = r9 instanceof com.fingerprintjs.android.fpjs_pro_internal.component8
            if (r10 == 0) goto L7f
            com.fingerprintjs.android.fpjs_pro_internal.component8 r9 = (com.fingerprintjs.android.fpjs_pro_internal.component8) r9
            V r9 = r9.component9
            kotlin.Pair r9 = (kotlin.Pair) r9
            java.lang.Object r10 = r9.f50799a
            byte[] r10 = (byte[]) r10
            java.lang.Object r9 = r9.f50800b
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            com.fingerprintjs.android.fpjs_pro_internal.cj r9 = r1.f28235b     // Catch: java.lang.Throwable -> L5c
            if (r9 == 0) goto L66
            byte[] r9 = r9.component9(r10)     // Catch: java.lang.Throwable -> L5c
            int r11 = r9.length     // Catch: java.lang.Throwable -> L5c
            if (r11 != 0) goto L5f
            com.fingerprintjs.android.fpjs_pro_internal.bx r9 = new com.fingerprintjs.android.fpjs_pro_internal.bx     // Catch: java.lang.Throwable -> L5c
            r9.<init>(r10)     // Catch: java.lang.Throwable -> L5c
            goto L6b
        L5c:
            r0 = move-exception
            r9 = r0
            goto L70
        L5f:
            com.fingerprintjs.android.fpjs_pro_internal.bx r10 = new com.fingerprintjs.android.fpjs_pro_internal.bx     // Catch: java.lang.Throwable -> L5c
            r10.<init>(r9)     // Catch: java.lang.Throwable -> L5c
            r9 = r10
            goto L6b
        L66:
            com.fingerprintjs.android.fpjs_pro_internal.bx r9 = new com.fingerprintjs.android.fpjs_pro_internal.bx     // Catch: java.lang.Throwable -> L5c
            r9.<init>(r10)     // Catch: java.lang.Throwable -> L5c
        L6b:
            java.lang.Object r9 = kotlin.Result.m66constructorimpl(r9)     // Catch: java.lang.Throwable -> L5c
            goto L7a
        L70:
            kotlin.Result$Companion r10 = kotlin.Result.INSTANCE
            java.lang.Object r9 = kotlin.ResultKt.createFailure(r9)
            java.lang.Object r9 = kotlin.Result.m66constructorimpl(r9)
        L7a:
            com.fingerprintjs.android.fpjs_pro_internal.N14263A23323 r9 = com.fingerprintjs.android.fpjs_pro_internal.bk.component5(r9)
            goto L83
        L7f:
            boolean r10 = r9 instanceof com.fingerprintjs.android.fpjs_pro_internal.setTopP6481
            if (r10 == 0) goto L90
        L83:
            com.fingerprintjs.android.fpjs_pro_internal.bx r10 = new com.fingerprintjs.android.fpjs_pro_internal.bx
            r11 = 0
            r10.<init>(r11)
            java.lang.Object r9 = com.fingerprintjs.android.fpjs_pro_internal.component13.vD14832N6715(r9, r10)
            com.fingerprintjs.android.fpjs_pro_internal.bx r9 = (com.fingerprintjs.android.fpjs_pro_internal.bx) r9
            return r9
        L90:
            kotlin.NoWhenBranchMatchedException r9 = new kotlin.NoWhenBranchMatchedException
            r9.<init>()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.C1960j1.a(com.fingerprintjs.android.fpjs_pro_internal.cf, java.lang.Integer, java.lang.Integer, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0):com.fingerprintjs.android.fpjs_pro_internal.bx");
    }

    public final Pair b(String str, AbstractC1992q1 abstractC1992q1, Map map, Function1 function1, Integer num, Integer num2) {
        Object m66constructorimpl;
        InputStream dataInputStream;
        List<Integer> listOf = CollectionsKt.listOf(num, num2);
        if (!(listOf instanceof Collection) || !listOf.isEmpty()) {
            for (Integer num3 : listOf) {
                if (num3 != null && num3.intValue() <= 0) {
                    throw new Exception();
                }
            }
        }
        URLConnection openConnection = new URL(str).openConnection();
        Intrinsics.checkNotNull(openConnection);
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) openConnection;
        if (num != null) {
            httpsURLConnection.setConnectTimeout(num.intValue());
        }
        if (num2 != null) {
            httpsURLConnection.setReadTimeout(num2.intValue());
        }
        SSLSocketFactory sSLSocketFactory = this.f28236c;
        if (sSLSocketFactory != null) {
            httpsURLConnection.setSSLSocketFactory(sSLSocketFactory);
        }
        for (String str2 : map.keySet()) {
            map.get(str2);
            httpsURLConnection.setRequestProperty(str2, (String) map.get(str2));
        }
        boolean z5 = true;
        if (Intrinsics.areEqual(abstractC1992q1, AbstractC1992q1.a.f28367a)) {
            httpsURLConnection.setRequestMethod(P28427.D0.f27359e.vD14832N6715());
        } else if (Intrinsics.areEqual(abstractC1992q1, AbstractC1992q1.b.f28368a)) {
            httpsURLConnection.setRequestMethod(P28427.W1.f27512e.vD14832N6715());
            httpsURLConnection.setDoOutput(true);
            httpsURLConnection.connect();
            try {
                Result.Companion companion = Result.INSTANCE;
                m66constructorimpl = Result.m66constructorimpl(httpsURLConnection.getServerCertificates());
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
            }
            byte[] invoke = ((C1955i1) function1).invoke(new ca((Certificate[]) component13.vD14832N6715(bk.component5(m66constructorimpl), null)));
            DataOutputStream dataOutputStream = new DataOutputStream(httpsURLConnection.getOutputStream());
            dataOutputStream.write(invoke);
            dataOutputStream.flush();
        }
        httpsURLConnection.getResponseCode();
        if (httpsURLConnection.getResponseCode() != 200) {
            dataInputStream = httpsURLConnection.getErrorStream();
            if (dataInputStream == null) {
                dataInputStream = httpsURLConnection.getInputStream();
                Intrinsics.checkNotNull(dataInputStream);
            }
        } else {
            dataInputStream = new DataInputStream(httpsURLConnection.getInputStream());
            z5 = false;
        }
        try {
            byte[] R5 = A2.k.R(dataInputStream);
            new String(R5, kotlin.text.a.f50919a);
            Pair pair = new Pair(R5, Boolean.valueOf(z5));
            dataInputStream.close();
            return pair;
        } finally {
        }
    }
}
