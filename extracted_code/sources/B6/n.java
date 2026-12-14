package b6;

import b9.EnumC1484D;
import com.braze.storage.q2;
import com.braze.storage.r1;
import com.braze.storage.u0;
import com.braze.storage.v1;
import com.braze.storage.w0;
import com.braze.storage.y;
import com.braze.storage.y0;
import com.braze.storage.y1;
import com.braze.storage.z0;
import com.braze.support.BrazeFileUtils;
import com.braze.support.BrazeImageUtils;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import java.lang.annotation.Annotation;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import wl.C5128A;
import wl.C5129B;

/* loaded from: classes3.dex */
public final /* synthetic */ class n implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22877a;

    public /* synthetic */ n(int i10) {
        this.f22877a = i10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String downloadFileToPath$lambda$8;
        String isRemoteUri$lambda$6;
        String downloadFileToPath$lambda$10;
        String downloadFileToPath$lambda$9;
        String resizeToBitmapDimensions$lambda$0;
        String localBitmap$lambda$14;
        String localBitmap$lambda$11;
        String remoteBitmap$lambda$22;
        String calculateInSampleSize$lambda$4;
        switch (this.f22877a) {
            case 0:
                return com.braze.storage.p.d();
            case 1:
                return com.braze.storage.p.e();
            case 2:
                return q2.d();
            case 3:
                return r1.a();
            case 4:
                return r1.b();
            case 5:
                return r1.c();
            case 6:
                return r1.d();
            case 7:
                return u0.b();
            case 8:
                return v1.c();
            case 9:
                return w0.f();
            case 10:
                return y.a();
            case 11:
                return y.b();
            case 12:
                return y0.e();
            case 13:
                return y0.b();
            case 14:
                return y0.d();
            case 15:
                return y1.a();
            case 16:
                return y1.c();
            case 17:
                return y1.b();
            case 18:
                return z0.a();
            case 19:
                return z0.b();
            case 20:
                EnumC1484D[] values = EnumC1484D.values();
                String[] strArr = {"email", "phone", "whatsapp"};
                Annotation[][] annotationArr = {null, null, null};
                Intrinsics.d(values, "values");
                C5128A c5128a = new C5128A("com.checkout.components.kmp.rememberme.shared.model.HintType", values.length);
                int length = values.length;
                int i10 = 0;
                int i11 = 0;
                while (i10 < length) {
                    EnumC1484D enumC1484D = values[i10];
                    int i12 = i11 + 1;
                    String str = (String) ArraysKt.N(i11, strArr);
                    if (str == null) {
                        str = enumC1484D.name();
                    }
                    c5128a.j(str, false);
                    Annotation[] annotationArr2 = (Annotation[]) ArraysKt.N(i11, annotationArr);
                    if (annotationArr2 != null) {
                        for (Annotation annotation : annotationArr2) {
                            c5128a.k(annotation);
                        }
                    }
                    i10++;
                    i11 = i12;
                }
                C5129B c5129b = new C5129B("com.checkout.components.kmp.rememberme.shared.model.HintType", values);
                c5129b.f57132c = c5128a;
                return c5129b;
            case 21:
                downloadFileToPath$lambda$8 = BrazeFileUtils.downloadFileToPath$lambda$8();
                return downloadFileToPath$lambda$8;
            case 22:
                isRemoteUri$lambda$6 = BrazeFileUtils.isRemoteUri$lambda$6();
                return isRemoteUri$lambda$6;
            case 23:
                downloadFileToPath$lambda$10 = BrazeFileUtils.downloadFileToPath$lambda$10();
                return downloadFileToPath$lambda$10;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                downloadFileToPath$lambda$9 = BrazeFileUtils.downloadFileToPath$lambda$9();
                return downloadFileToPath$lambda$9;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                resizeToBitmapDimensions$lambda$0 = BrazeImageUtils.resizeToBitmapDimensions$lambda$0();
                return resizeToBitmapDimensions$lambda$0;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                localBitmap$lambda$14 = BrazeImageUtils.getLocalBitmap$lambda$14();
                return localBitmap$lambda$14;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                localBitmap$lambda$11 = BrazeImageUtils.getLocalBitmap$lambda$11();
                return localBitmap$lambda$11;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                remoteBitmap$lambda$22 = BrazeImageUtils.getRemoteBitmap$lambda$22();
                return remoteBitmap$lambda$22;
            default:
                calculateInSampleSize$lambda$4 = BrazeImageUtils.calculateInSampleSize$lambda$4();
                return calculateInSampleSize$lambda$4;
        }
    }
}
