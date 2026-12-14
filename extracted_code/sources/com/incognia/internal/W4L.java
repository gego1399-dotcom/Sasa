package com.incognia.internal;

import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class W4L {

    /* renamed from: W, reason: collision with root package name */
    public final Nkf f36623W;

    /* renamed from: b, reason: collision with root package name */
    public final MkB f36624b;

    /* renamed from: f9, reason: collision with root package name */
    public static final String f36622f9 = (String) wGk.XX.getValue();
    public static final long sVU = TimeUnit.MINUTES.toMillis(1);
    public static final String gmP = (String) wGk.KW.getValue();

    public W4L(MkB mkB, S0A s0a, W6 w6) {
        this.f36624b = mkB;
        this.f36623W = new Nkf(w6, ((JSONObject) s0a.f36368b.get()).optLong(gmP, sVU));
    }

    public final void b(xm xmVar) {
        ArrayList arrayList;
        int collectionSizeOrDefault;
        try {
            ArrayList b7 = b(f36622f9 + UUID.randomUUID(), UUID.randomUUID().toString());
            if (b7 != null) {
                collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(b7, 10);
                arrayList = new ArrayList(collectionSizeOrDefault);
                int size = b7.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = b7.get(i10);
                    i10++;
                    arrayList.add(cT.f9(0, ((X509Certificate) obj).getEncoded()));
                }
            } else {
                arrayList = null;
            }
            xmVar.invoke(Result.m65boximpl(Result.m66constructorimpl(arrayList)));
        } catch (Throwable th2) {
            Result.Companion companion = Result.INSTANCE;
            xmVar.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(th2))));
        }
    }

    public final String b() {
        X509Certificate x509Certificate;
        if (this.f36623W.b()) {
            try {
                ArrayList b7 = b(f36622f9 + UUID.randomUUID(), UUID.randomUUID().toString());
                if (b7 != null && (x509Certificate = (X509Certificate) CollectionsKt.L(b7)) != null) {
                    byte[] extensionValue = x509Certificate.getExtensionValue((String) wGk.f38418G4.getValue());
                    this.f36623W.b(extensionValue != null ? cT.f9(0, extensionValue) : null);
                }
            } catch (Throwable th2) {
                this.f36623W.b(null);
                throw th2;
            }
        }
        return (String) this.f36623W.sVU;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(18:3|4|5|(1:7)|9|10|11|(1:13)|(4:16|17|18|(1:20))|23|(2:24|25)|(6:29|30|31|32|(1:34)|(3:37|(4:40|(3:42|43|44)(1:46)|45|38)|47))|50|30|31|32|(0)|(0)) */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0046 A[Catch: all -> 0x0049, TRY_LEAVE, TryCatch #2 {all -> 0x0049, blocks: (B:32:0x0042, B:34:0x0046), top: B:31:0x0042 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.ArrayList b(java.lang.String r5, java.lang.String r6) {
        /*
            r4 = this;
            com.incognia.internal.CnH r0 = com.incognia.internal.CnH.f35271b
            r1 = 2
            r2 = 24
            r3 = 0
            boolean r0 = com.incognia.internal.CnH.b(r0, r2, r3, r1)
            r1 = 0
            if (r0 == 0) goto L66
            com.incognia.internal.MkB r0 = r4.f36624b
            java.security.KeyStore r0 = r0.f35956b     // Catch: java.lang.Throwable -> L16
            if (r0 == 0) goto L16
            r0.load(r1)     // Catch: java.lang.Throwable -> L16
        L16:
            com.incognia.internal.MkB r0 = r4.f36624b
            java.security.KeyStore r0 = r0.f35956b     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L20
            boolean r3 = r0.containsAlias(r5)     // Catch: java.lang.Throwable -> L20
        L20:
            if (r3 == 0) goto L2b
            com.incognia.internal.MkB r0 = r4.f36624b
            java.security.KeyStore r0 = r0.f35956b     // Catch: java.lang.Throwable -> L2b
            if (r0 == 0) goto L2b
            r0.deleteEntry(r5)     // Catch: java.lang.Throwable -> L2b
        L2b:
            com.incognia.internal.MkB.b(r5, r6)
            com.incognia.internal.MkB r6 = r4.f36624b
            java.security.KeyStore r6 = r6.f35956b     // Catch: java.lang.Throwable -> L3f
            if (r6 == 0) goto L3f
            java.security.cert.Certificate[] r6 = r6.getCertificateChain(r5)     // Catch: java.lang.Throwable -> L3f
            if (r6 == 0) goto L3f
            java.util.List r6 = kotlin.collections.ArraysKt.o(r6)     // Catch: java.lang.Throwable -> L3f
            goto L40
        L3f:
            r6 = r1
        L40:
            com.incognia.internal.MkB r0 = r4.f36624b
            java.security.KeyStore r0 = r0.f35956b     // Catch: java.lang.Throwable -> L49
            if (r0 == 0) goto L49
            r0.deleteEntry(r5)     // Catch: java.lang.Throwable -> L49
        L49:
            if (r6 == 0) goto L66
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r5 = r6.iterator()
        L54:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L66
            java.lang.Object r6 = r5.next()
            boolean r0 = r6 instanceof java.security.cert.X509Certificate
            if (r0 == 0) goto L54
            r1.add(r6)
            goto L54
        L66:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.incognia.internal.W4L.b(java.lang.String, java.lang.String):java.util.ArrayList");
    }
}
