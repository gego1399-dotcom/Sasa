package com.incognia.internal;

import android.net.TrafficStats;
import dg.C2968D;
import dg.C2970a;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class b8P {

    /* renamed from: R, reason: collision with root package name */
    public static final byte[] f36941R = new byte[0];

    /* renamed from: J, reason: collision with root package name */
    public final W6 f36942J;
    public final uyN PqK;

    /* renamed from: V, reason: collision with root package name */
    public final AWI f36943V;

    /* renamed from: W, reason: collision with root package name */
    public final Lambda f36944W;

    /* renamed from: b, reason: collision with root package name */
    public final String f36945b;

    /* renamed from: f9, reason: collision with root package name */
    public final Function1 f36946f9;
    public final fP1 gmP;
    public final U8s olU;
    public final pl2 sVU;

    /* JADX WARN: Multi-variable type inference failed */
    public b8P(String str, Function1 function1, Function1 function12, pl2 pl2Var, fP1 fp1, W6 w6, uyN uyn, AWI awi, U8s u8s) {
        this.f36945b = str;
        this.f36944W = (Lambda) function1;
        this.f36946f9 = function12;
        this.sVU = pl2Var;
        this.gmP = fp1;
        this.f36942J = w6;
        this.PqK = uyn;
        this.f36943V = awi;
        this.olU = u8s;
        pl2Var.b(new C2970a(4));
    }

    public static final void b() {
        try {
            TrafficStats.setThreadStatsTag((int) Thread.currentThread().getId());
        } catch (Throwable unused) {
        }
    }

    public final void b(Object obj, boolean z5, Map map, APn aPn, e7L e7l) {
        this.sVU.b(new C2968D(this, e7l, map, obj, z5, aPn));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0096 A[Catch: all -> 0x0025, TryCatch #3 {all -> 0x0025, blocks: (B:3:0x0003, B:5:0x000d, B:7:0x001a, B:9:0x0022, B:11:0x003a, B:15:0x0047, B:16:0x004b, B:18:0x007d, B:22:0x0096, B:23:0x00a9, B:25:0x00ad, B:27:0x00b3, B:28:0x00b6, B:115:0x0028, B:117:0x0030), top: B:2:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e1 A[Catch: all -> 0x00f7, LOOP:0: B:32:0x00db->B:34:0x00e1, LOOP_END, TryCatch #4 {all -> 0x00f7, blocks: (B:31:0x00c5, B:32:0x00db, B:34:0x00e1, B:36:0x00fb, B:38:0x010d, B:42:0x0126, B:43:0x012a, B:46:0x0133, B:49:0x0142, B:62:0x014c, B:52:0x0158, B:55:0x015e, B:56:0x0168, B:57:0x0194, B:69:0x0153, B:70:0x0156, B:74:0x0172, B:75:0x0191, B:79:0x0182, B:80:0x018a, B:87:0x019e, B:88:0x01a1, B:61:0x0148, B:66:0x0151, B:45:0x012e, B:84:0x019c), top: B:30:0x00c5, inners: #0, #1, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x010d A[Catch: all -> 0x00f7, TryCatch #4 {all -> 0x00f7, blocks: (B:31:0x00c5, B:32:0x00db, B:34:0x00e1, B:36:0x00fb, B:38:0x010d, B:42:0x0126, B:43:0x012a, B:46:0x0133, B:49:0x0142, B:62:0x014c, B:52:0x0158, B:55:0x015e, B:56:0x0168, B:57:0x0194, B:69:0x0153, B:70:0x0156, B:74:0x0172, B:75:0x0191, B:79:0x0182, B:80:0x018a, B:87:0x019e, B:88:0x01a1, B:61:0x0148, B:66:0x0151, B:45:0x012e, B:84:0x019c), top: B:30:0x00c5, inners: #0, #1, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0126 A[Catch: all -> 0x00f7, TryCatch #4 {all -> 0x00f7, blocks: (B:31:0x00c5, B:32:0x00db, B:34:0x00e1, B:36:0x00fb, B:38:0x010d, B:42:0x0126, B:43:0x012a, B:46:0x0133, B:49:0x0142, B:62:0x014c, B:52:0x0158, B:55:0x015e, B:56:0x0168, B:57:0x0194, B:69:0x0153, B:70:0x0156, B:74:0x0172, B:75:0x0191, B:79:0x0182, B:80:0x018a, B:87:0x019e, B:88:0x01a1, B:61:0x0148, B:66:0x0151, B:45:0x012e, B:84:0x019c), top: B:30:0x00c5, inners: #0, #1, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0140 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0170 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x017d  */
    /* JADX WARN: Type inference failed for: r3v6, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(com.incognia.internal.b8P r7, com.incognia.internal.e7L r8, java.util.Map r9, java.lang.Object r10, boolean r11, com.incognia.internal.APn r12) {
        /*
            Method dump skipped, instructions count: 477
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.incognia.internal.b8P.b(com.incognia.internal.b8P, com.incognia.internal.e7L, java.util.Map, java.lang.Object, boolean, com.incognia.internal.APn):void");
    }

    public /* synthetic */ b8P(String str, Function1 function1, lFn lfn, fP1 fp1, W6 w6, AWI awi, U8s u8s, int i10) {
        this(str, function1, (i10 & 4) != 0 ? null : lfn, new pl2(FD.f35439b, true), fp1, w6, new uyN(), awi, u8s);
    }

    public final byte[] b(byte[] bArr, HttpsURLConnection httpsURLConnection) {
        char c2;
        char c4;
        char c10;
        int i10;
        byte[] byteArray;
        AWI awi = this.f36943V;
        List k02 = ArraysKt.k0(httpsURLConnection.getServerCertificates());
        if (((JSONObject) awi.f35151b.f36368b.get()).optBoolean(AWI.f35150W, true)) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : k02) {
                if (obj instanceof X509Certificate) {
                    arrayList.add(obj);
                }
            }
            byte[] bArr2 = new byte[0];
            int size = arrayList.size();
            int i11 = 0;
            int i12 = 0;
            while (i11 < size) {
                Object obj2 = arrayList.get(i11);
                i11++;
                int i13 = i12 + 1;
                if (i12 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                X509Certificate x509Certificate = (X509Certificate) obj2;
                if (i12 < 5) {
                    byte[] encoded = x509Certificate.getPublicKey().getEncoded();
                    t9 t9Var = new t9();
                    t9Var.b(encoded);
                    bArr2 = ArraysKt.U(bArr2, t9Var.b());
                }
                i12 = i13;
            }
            c2 = 1;
            c4 = 3;
            c10 = 2;
            i10 = 4;
            byte[] U10 = ArraysKt.U(new byte[]{(byte) (r9 >> 56), (byte) (r9 >> 48), (byte) (r9 >> 40), (byte) (r9 >> 32), (byte) (r9 >> 24), (byte) (r9 >> 16), (byte) (r9 >> 8), (byte) System.currentTimeMillis()}, bArr2);
            byte[] b7 = cT.b(0, new byte[]{(byte) 63333, (byte) 130558308, (byte) 1653, (byte) 361, (byte) 105683504, (byte) 200907112, (byte) 2873, (byte) 349664617, (byte) 110, (byte) 96877, (byte) 116, (byte) 1780808, (byte) 402316621, (byte) 117, (byte) 5194, (byte) 841, (byte) 227188326, (byte) 855, (byte) 15210, (byte) 294190164, (byte) 16249, (byte) 486491765, (byte) 313291570, (byte) 404535, (byte) 8350549, (byte) 1406512, (byte) 570934, (byte) 75570, (byte) 325, (byte) 133735, (byte) 486968, (byte) 1215310, (byte) 620, (byte) 118127, (byte) 50041, (byte) 81340018, (byte) 2160730, (byte) 406062148, (byte) 87096, (byte) 8140394, (byte) 54111559, (byte) 26160244, (byte) 171883, (byte) 4579901});
            byte[] b8 = ICR.b();
            byte[] W5 = new F(b7, b8, null).W(U10);
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byteArrayOutputStream.write(b8);
                byteArrayOutputStream.write(W5);
                byteArray = byteArrayOutputStream.toByteArray();
                Arrays.fill(b7, (byte) 0);
                Arrays.fill(b8, (byte) 0);
            } catch (IOException e10) {
                throw new SecurityException(e10);
            }
        } else {
            c2 = 1;
            byteArray = null;
            c4 = 3;
            c10 = 2;
            i10 = 4;
        }
        if (byteArray == null) {
            byteArray = f36941R;
        }
        int length = byteArray.length;
        byte[] bArr3 = new byte[i10];
        bArr3[0] = (byte) (length >> 24);
        bArr3[c2] = (byte) (length >> 16);
        bArr3[c10] = (byte) (length >> 8);
        bArr3[c4] = (byte) length;
        return ArraysKt.U(ArraysKt.U(bArr3, byteArray), bArr);
    }
}
