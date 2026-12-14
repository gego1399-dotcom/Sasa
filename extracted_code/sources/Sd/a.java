package Sd;

import A.B;
import Rd.C0792b0;
import Rd.C0810k0;
import Rd.C0814m0;
import Rd.U0;
import Rd.V;
import V2.j;
import Wc.y;
import android.content.pm.ApkChecksum;
import android.telephony.CellSignalStrengthNr;
import android.util.Base64;
import android.util.JsonReader;
import android.view.contentcapture.ContentCaptureSession;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.C2637g;
import com.google.firebase.messaging.t;
import f3.w;
import gb.f;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import org.mp4parser.boxes.UserBox;
import tc.InterfaceC4867c;

/* loaded from: classes3.dex */
public final /* synthetic */ class a implements b, w, y, InterfaceC4867c, f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15086a;

    public /* synthetic */ a(int i10) {
        this.f15086a = i10;
    }

    public static /* bridge */ /* synthetic */ ApkChecksum d(Object obj) {
        return (ApkChecksum) obj;
    }

    public static /* bridge */ /* synthetic */ CellSignalStrengthNr f(Object obj) {
        return (CellSignalStrengthNr) obj;
    }

    public static /* bridge */ /* synthetic */ ContentCaptureSession g(Object obj) {
        return (ContentCaptureSession) obj;
    }

    public static /* bridge */ /* synthetic */ Class h() {
        return CellSignalStrengthNr.class;
    }

    @Override // f3.w
    public void a() {
        int i10 = j.n;
    }

    @Override // gb.f
    public Object apply(Object obj) {
        Ee.f fVar = (Ee.f) obj;
        fVar.getClass();
        C2637g c2637g = t.f33154a;
        c2637g.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            c2637g.g(byteArrayOutputStream, fVar);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // Sd.b
    public Object b(JsonReader jsonReader) {
        boolean z5;
        boolean z6;
        boolean z10;
        int i10 = 3;
        switch (this.f15086a) {
            case 0:
                C0810k0 c0810k0 = new C0810k0();
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String nextName = jsonReader.nextName();
                    nextName.getClass();
                    switch (nextName.hashCode()) {
                        case -1536268810:
                            if (nextName.equals("parameterKey")) {
                                z5 = false;
                                break;
                            }
                            z5 = -1;
                            break;
                        case -1027290370:
                            if (nextName.equals("templateVersion")) {
                                z5 = true;
                                break;
                            }
                            z5 = -1;
                            break;
                        case 1098747284:
                            if (nextName.equals("rolloutVariant")) {
                                z5 = 2;
                                break;
                            }
                            z5 = -1;
                            break;
                        case 1124454216:
                            if (nextName.equals("parameterValue")) {
                                z5 = 3;
                                break;
                            }
                            z5 = -1;
                            break;
                        default:
                            z5 = -1;
                            break;
                    }
                    switch (z5) {
                        case false:
                            c0810k0.b(jsonReader.nextString());
                            break;
                        case true:
                            c0810k0.d(jsonReader.nextLong());
                            break;
                        case true:
                            jsonReader.beginObject();
                            String str = null;
                            String str2 = null;
                            while (jsonReader.hasNext()) {
                                String nextName2 = jsonReader.nextName();
                                nextName2.getClass();
                                if (nextName2.equals("variantId")) {
                                    str2 = jsonReader.nextString();
                                    if (str2 == null) {
                                        throw new NullPointerException("Null variantId");
                                    }
                                } else if (nextName2.equals("rolloutId")) {
                                    str = jsonReader.nextString();
                                    if (str == null) {
                                        throw new NullPointerException("Null rolloutId");
                                    }
                                } else {
                                    jsonReader.skipValue();
                                }
                            }
                            jsonReader.endObject();
                            if (str != null && str2 != null) {
                                c0810k0.f14209a = new C0814m0(str, str2);
                                break;
                            } else {
                                StringBuilder sb2 = new StringBuilder();
                                if (str == null) {
                                    sb2.append(" rolloutId");
                                }
                                if (str2 == null) {
                                    sb2.append(" variantId");
                                }
                                throw new IllegalStateException(B.p(sb2, "Missing required properties:"));
                            }
                        case true:
                            c0810k0.c(jsonReader.nextString());
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
                jsonReader.endObject();
                return c0810k0.a();
            case 1:
                C0792b0 c0792b0 = new C0792b0();
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String nextName3 = jsonReader.nextName();
                    nextName3.getClass();
                    switch (nextName3.hashCode()) {
                        case -1266514778:
                            if (nextName3.equals("frames")) {
                                z6 = false;
                                break;
                            }
                            z6 = -1;
                            break;
                        case 3373707:
                            if (nextName3.equals("name")) {
                                z6 = true;
                                break;
                            }
                            z6 = -1;
                            break;
                        case 2125650548:
                            if (nextName3.equals("importance")) {
                                z6 = 2;
                                break;
                            }
                            z6 = -1;
                            break;
                        default:
                            z6 = -1;
                            break;
                    }
                    switch (z6) {
                        case false:
                            c0792b0.b(c.d(jsonReader, new a(i10)));
                            break;
                        case true:
                            c0792b0.d(jsonReader.nextString());
                            break;
                        case true:
                            c0792b0.c(jsonReader.nextInt());
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
                jsonReader.endObject();
                return c0792b0.a();
            case 2:
                V v10 = new V();
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String nextName4 = jsonReader.nextName();
                    nextName4.getClass();
                    switch (nextName4.hashCode()) {
                        case 3373707:
                            if (nextName4.equals("name")) {
                                z10 = false;
                                break;
                            }
                            z10 = -1;
                            break;
                        case 3530753:
                            if (nextName4.equals("size")) {
                                z10 = true;
                                break;
                            }
                            z10 = -1;
                            break;
                        case 3601339:
                            if (nextName4.equals(UserBox.TYPE)) {
                                z10 = 2;
                                break;
                            }
                            z10 = -1;
                            break;
                        case 1153765347:
                            if (nextName4.equals("baseAddress")) {
                                z10 = 3;
                                break;
                            }
                            z10 = -1;
                            break;
                        default:
                            z10 = -1;
                            break;
                    }
                    switch (z10) {
                        case false:
                            v10.c(jsonReader.nextString());
                            break;
                        case true:
                            v10.d(jsonReader.nextLong());
                            break;
                        case true:
                            v10.f14070d = new String(Base64.decode(jsonReader.nextString(), 2), U0.f14066a);
                            break;
                        case true:
                            v10.b(jsonReader.nextLong());
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
                jsonReader.endObject();
                return v10.a();
            case 3:
                return c.a(jsonReader);
            default:
                return c.a(jsonReader);
        }
    }

    @Override // tc.InterfaceC4867c
    public Object e(Task task) {
        return 403;
    }
}
