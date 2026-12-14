package L6;

import android.os.Build;
import android.os.ParcelFileDescriptor;
import com.huawei.hms.android.SystemUtils;
import java.nio.ByteBuffer;

/* renamed from: L6.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0579e implements C6.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9746a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f9747b;

    public /* synthetic */ C0579e(int i10, Object obj) {
        this.f9746a = i10;
        this.f9747b = obj;
    }

    @Override // C6.k
    public final E6.E a(Object obj, int i10, int i11, C6.i iVar) {
        switch (this.f9746a) {
            case 0:
                o oVar = (o) this.f9747b;
                return oVar.a(new com.google.android.gms.auth.api.signin.internal.i((ByteBuffer) obj, oVar.f9773d, oVar.f9772c, 8), i10, i11, iVar, o.f9768j);
            case 1:
                o oVar2 = (o) this.f9747b;
                return oVar2.a(new com.google.android.gms.auth.api.signin.internal.i((ParcelFileDescriptor) obj, oVar2.f9773d, oVar2.f9772c), i10, i11, iVar, o.f9768j);
            default:
                return C0577c.d((F6.a) this.f9747b, ((B6.d) obj).b());
        }
    }

    @Override // C6.k
    public final boolean b(Object obj, C6.i iVar) {
        switch (this.f9746a) {
            case 0:
                break;
            case 1:
                ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) obj;
                String str = Build.MANUFACTURER;
                if (((SystemUtils.PRODUCT_HUAWEI.equalsIgnoreCase(str) || SystemUtils.PRODUCT_HONOR.equalsIgnoreCase(str)) && parcelFileDescriptor.getStatSize() > 536870912) || "robolectric".equals(Build.FINGERPRINT)) {
                }
                break;
            default:
                break;
        }
        return true;
    }
}
