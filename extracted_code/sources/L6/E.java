package L6;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.os.Trace;
import android.util.Log;
import android.webkit.WebView;
import androidx.fragment.app.N;
import androidx.fragment.app.k0;
import androidx.room.I;
import com.google.android.gms.common.signatureverification.SignatureVerificationConfiguration;
import com.google.android.gms.tasks.Task;
import com.huawei.hms.adapter.internal.AvailableCode;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import org.json.JSONObject;
import tc.InterfaceC4873i;
import xi.InterfaceC5216g;
import z2.AbstractC5381g;

/* loaded from: classes3.dex */
public final class E implements D, InterfaceC4873i, C6.l, SignatureVerificationConfiguration, R1.C, R2.s, R6.g, R6.f, InterfaceC5216g, T2.k, Ul.a, f3.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9729a;

    public /* synthetic */ E(int i10) {
        this.f9729a = i10;
    }

    public static Mf.d g(Context context, String str) {
        String str2;
        try {
            if (str == null) {
                str2 = "Cannot create mechanism: Mechanism name cannot be null";
            } else {
                if (context != null) {
                    if ("FireTVFOSDAT".equals(str)) {
                        return new Mf.d(context);
                    }
                    return null;
                }
                str2 = "Cannot create mechanism: Context cannot be null";
            }
            com.bumptech.glide.c.i(str2);
            return null;
        } catch (Exception e10) {
            com.bumptech.glide.c.f(4, e10, "Error creating attestation mechanism: " + str);
            return null;
        }
    }

    public static void h(WebView webView) {
        P2.u uVar = new P2.u(webView, new E(3));
        try {
            if (!C4.d.b("WEB_MESSAGE_LISTENER")) {
                com.bumptech.glide.c.i("The Attestation Webview Listener cannot be supported in this WebView version.");
                return;
            }
            try {
                Uri uri = C4.x.f2570a;
                if (!D4.z.f3340D.b()) {
                    throw D4.z.a();
                }
                C4.x.e(webView).f3293a.removeWebMessageListener("omidJsAttestationListener");
                C4.x.b(webView, "omidJsAttestationListener", new HashSet(Arrays.asList("*")), new P2.u(17, uVar));
            } catch (Exception e10) {
                com.bumptech.glide.c.f(4, e10, "Error adding WebView listener");
                com.bumptech.glide.c.i("The Attestation Webview Listener cannot be supported in this WebView version.");
            }
        } catch (NoClassDefFoundError unused) {
        }
    }

    public static final String j(byte[] bArr, byte[][] bArr2, int i10) {
        int i11;
        boolean z5;
        int i12;
        int i13;
        byte[] bArr3 = PublicSuffixDatabase.f53602e;
        int length = bArr.length;
        int i14 = 0;
        while (i14 < length) {
            int i15 = (i14 + length) / 2;
            while (i15 > -1 && bArr[i15] != 10) {
                i15--;
            }
            int i16 = i15 + 1;
            int i17 = 1;
            while (true) {
                i11 = i16 + i17;
                if (bArr[i11] == 10) {
                    break;
                }
                i17++;
            }
            int i18 = i11 - i16;
            int i19 = i10;
            boolean z6 = false;
            int i20 = 0;
            int i21 = 0;
            while (true) {
                if (z6) {
                    i12 = 46;
                    z5 = false;
                } else {
                    byte b7 = bArr2[i19][i20];
                    byte[] bArr4 = Hl.b.f6703a;
                    int i22 = b7 & 255;
                    z5 = z6;
                    i12 = i22;
                }
                byte b8 = bArr[i16 + i21];
                byte[] bArr5 = Hl.b.f6703a;
                i13 = i12 - (b8 & 255);
                if (i13 != 0) {
                    break;
                }
                i21++;
                i20++;
                if (i21 == i18) {
                    break;
                }
                if (bArr2[i19].length != i20) {
                    z6 = z5;
                } else {
                    if (i19 == bArr2.length - 1) {
                        break;
                    }
                    i19++;
                    i20 = -1;
                    z6 = true;
                }
            }
            if (i13 >= 0) {
                if (i13 <= 0) {
                    int i23 = i18 - i21;
                    int length2 = bArr2[i19].length - i20;
                    int length3 = bArr2.length;
                    for (int i24 = i19 + 1; i24 < length3; i24++) {
                        length2 += bArr2[i24].length;
                    }
                    if (length2 >= i23) {
                        if (length2 <= i23) {
                            Charset UTF_8 = StandardCharsets.UTF_8;
                            Intrinsics.c(UTF_8, "UTF_8");
                            return new String(bArr, i16, i18, UTF_8);
                        }
                    }
                }
                i14 = i11 + 1;
            }
            length = i15;
        }
        return null;
    }

    public static MediaCodec k(A8.a aVar) {
        String str = ((T2.o) aVar.f691c).f15548a;
        Trace.beginSection("createCodec:" + str);
        MediaCodec createByCodecName = MediaCodec.createByCodecName(str);
        Trace.endSection();
        return createByCodecName;
    }

    public static String m(String token) {
        Intrinsics.d(token, "token");
        List R12 = StringsKt.R1(token, new char[]{'.'});
        if (R12.size() != 3) {
            throw new Exception("Invalid JWT token format");
        }
        String str = (String) R12.get(1);
        Hj.c.f6669f.getClass();
        Hj.c cVar = Hj.c.f6671h;
        Hj.b bVar = Hj.b.f6667c;
        if (cVar.f6675d != bVar) {
            cVar = new Hj.c(cVar.f6672a, cVar.f6673b, cVar.f6674c, bVar);
        }
        return new JSONObject(new String(Hj.c.a(cVar, str), kotlin.text.a.f50919a)).getString("sub");
    }

    @Override // R2.s
    public g3.r D() {
        return new R2.r();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004b  */
    @Override // T2.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public T2.l a(A8.a r6) {
        /*
            r5 = this;
            r0 = 0
            android.media.MediaCodec r0 = k(r6)     // Catch: java.lang.RuntimeException -> L21 java.io.IOException -> L23
            java.lang.String r1 = "configureCodec"
            android.os.Trace.beginSection(r1)     // Catch: java.lang.RuntimeException -> L21 java.io.IOException -> L23
            java.lang.Object r1 = r6.f694f     // Catch: java.lang.RuntimeException -> L21 java.io.IOException -> L23
            android.view.Surface r1 = (android.view.Surface) r1     // Catch: java.lang.RuntimeException -> L21 java.io.IOException -> L23
            if (r1 != 0) goto L25
            java.lang.Object r2 = r6.f691c     // Catch: java.lang.RuntimeException -> L21 java.io.IOException -> L23
            T2.o r2 = (T2.o) r2     // Catch: java.lang.RuntimeException -> L21 java.io.IOException -> L23
            boolean r2 = r2.f15555h     // Catch: java.lang.RuntimeException -> L21 java.io.IOException -> L23
            if (r2 == 0) goto L25
            int r2 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.RuntimeException -> L21 java.io.IOException -> L23
            r3 = 35
            if (r2 < r3) goto L25
            r2 = 8
            goto L26
        L21:
            r6 = move-exception
            goto L49
        L23:
            r6 = move-exception
            goto L49
        L25:
            r2 = 0
        L26:
            java.lang.Object r3 = r6.f692d     // Catch: java.lang.RuntimeException -> L21 java.io.IOException -> L23
            android.media.MediaFormat r3 = (android.media.MediaFormat) r3     // Catch: java.lang.RuntimeException -> L21 java.io.IOException -> L23
            java.lang.Object r4 = r6.f695g     // Catch: java.lang.RuntimeException -> L21 java.io.IOException -> L23
            android.media.MediaCrypto r4 = (android.media.MediaCrypto) r4     // Catch: java.lang.RuntimeException -> L21 java.io.IOException -> L23
            r0.configure(r3, r1, r4, r2)     // Catch: java.lang.RuntimeException -> L21 java.io.IOException -> L23
            android.os.Trace.endSection()     // Catch: java.lang.RuntimeException -> L21 java.io.IOException -> L23
            java.lang.String r1 = "startCodec"
            android.os.Trace.beginSection(r1)     // Catch: java.lang.RuntimeException -> L21 java.io.IOException -> L23
            r0.start()     // Catch: java.lang.RuntimeException -> L21 java.io.IOException -> L23
            android.os.Trace.endSection()     // Catch: java.lang.RuntimeException -> L21 java.io.IOException -> L23
            T2.y r1 = new T2.y     // Catch: java.lang.RuntimeException -> L21 java.io.IOException -> L23
            java.lang.Object r6 = r6.f690b     // Catch: java.lang.RuntimeException -> L21 java.io.IOException -> L23
            T2.j r6 = (T2.j) r6     // Catch: java.lang.RuntimeException -> L21 java.io.IOException -> L23
            r1.<init>(r0, r6)     // Catch: java.lang.RuntimeException -> L21 java.io.IOException -> L23
            return r1
        L49:
            if (r0 == 0) goto L4e
            r0.release()
        L4e:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: L6.E.a(A8.a):T2.l");
    }

    @Override // C6.l
    public int b(C6.i iVar) {
        return 1;
    }

    @Override // R6.g
    public void c(R6.i iVar) {
    }

    @Override // R6.f
    public void d(N n) {
    }

    @Override // R6.g
    public void e(R6.i iVar) {
        iVar.onStart();
    }

    @Override // C6.b
    public boolean f(Object obj, File file, C6.i iVar) {
        try {
            Y6.c.d(((P6.h) ((P6.c) ((E6.E) obj).get()).f12361a.f12360b).f12381a.f1649d.asReadOnlyBuffer(), file);
            return true;
        } catch (IOException e10) {
            if (!Log.isLoggable("GifEncoder", 5)) {
                return false;
            }
            Log.w("GifEncoder", "Failed to encode GIF drawable data", e10);
            return false;
        }
    }

    @Override // f3.s
    public f3.t[] i(f3.r[] rVarArr, g3.d dVar) {
        f3.t[] tVarArr = new f3.t[rVarArr.length];
        int i10 = 0;
        for (int i11 = 0; i11 < rVarArr.length; i11++) {
            f3.r rVar = rVarArr[i11];
            tVarArr[i11] = rVar == null ? null : new V2.e(i10, rVar.f44525a, rVar.f44526b);
        }
        return tVarArr;
    }

    @Override // L6.D
    public void l(MediaExtractor mediaExtractor, Object obj) {
        mediaExtractor.setDataSource(((ParcelFileDescriptor) obj).getFileDescriptor());
    }

    @Override // xi.InterfaceC5216g, Ul.a
    public void log(String message) {
        int i10 = this.f9729a;
        Intrinsics.d(message, "message");
        switch (i10) {
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                System.out.println((Object) "HTTP Client: ".concat(message));
                break;
            default:
                Ol.n nVar = Ol.n.f11589a;
                Ol.n.j(Ol.n.f11589a, message, 6);
                break;
        }
    }

    public void n() {
        throw null;
    }

    @Override // L6.D
    public void o(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        mediaMetadataRetriever.setDataSource(((ParcelFileDescriptor) obj).getFileDescriptor());
    }

    @Override // R1.C
    public void onScrollLimit(int i10, int i11, int i12, boolean z5) {
    }

    @Override // R1.C
    public void onScrollProgress(int i10, int i11, int i12, int i13) {
    }

    @Override // tc.InterfaceC4873i
    public Task r(Object obj) {
        return I.Y0(Boolean.TRUE);
    }

    @Override // R2.s
    public g3.r w0(R2.o oVar, R2.l lVar) {
        return new R2.r(oVar, lVar);
    }

    public E(Y.i iVar, k0 k0Var) {
        this.f9729a = 22;
    }

    public E() {
        this.f9729a = 7;
        new HashMap();
        UUID uuid = AbstractC5381g.f58886d;
    }
}
