package dc;

import G0.C0398g;
import com.google.android.gms.common.api.Status;
import com.google.firebase.messaging.C2637g;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class Y0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42031a = 0;

    public final C2898a1 a(byte[] bArr) {
        switch (this.f42031a) {
            case 0:
                if (bArr == null) {
                    throw new U0("Cannot parse a null byte[]");
                }
                if (bArr.length == 0) {
                    throw new U0("Cannot parse a 0 length byte[]");
                }
                try {
                    C2637g B10 = AbstractC2931r0.B(new String(bArr));
                    AbstractC2931r0.c(2);
                    if (bArr.length == 0) {
                        throw new U0("Cannot parse a 0 length byte[]");
                    }
                    try {
                        C0398g C9 = AbstractC2931r0.C(new String(bArr));
                        if (C9 != null) {
                            AbstractC2931r0.c(2);
                        }
                        return new C2898a1(Status.RESULT_SUCCESS, 0, new b1(null, null, B10, 0L), new C2898a1(Status.RESULT_SUCCESS, 0, null, C9).f42051d);
                    } catch (U0 unused) {
                        throw new U0("The resource data is invalid. The runtime  configuration cannot be extracted from the JSON data");
                    } catch (JSONException unused2) {
                        throw new U0("The resource data is corrupted. The runtime configuration cannot be extracted from the JSON data");
                    }
                } catch (U0 unused3) {
                    throw new U0("The resource data is invalid. The container cannot be extracted from the JSON data");
                } catch (JSONException unused4) {
                    throw new U0("The resource data is corrupted. The container cannot be extracted from the JSON data");
                }
            default:
                if (bArr == null) {
                    throw new U0("Cannot parse a null byte[]");
                }
                if (bArr.length == 0) {
                    throw new U0("Cannot parse a 0 length byte[]");
                }
                try {
                    C0398g C10 = AbstractC2931r0.C(new String(bArr));
                    if (C10 != null) {
                        AbstractC2931r0.c(2);
                    }
                    return new C2898a1(Status.RESULT_SUCCESS, 0, null, C10);
                } catch (U0 unused5) {
                    throw new U0("The resource data is invalid. The runtime  configuration cannot be extracted from the JSON data");
                } catch (JSONException unused6) {
                    throw new U0("The resource data is corrupted. The runtime configuration cannot be extracted from the JSON data");
                }
        }
    }
}
