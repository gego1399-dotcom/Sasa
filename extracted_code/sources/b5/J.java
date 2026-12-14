package B5;

import com.braze.Braze;
import com.braze.support.BrazeFileUtils;
import com.braze.support.BrazeImageUtils;
import java.io.File;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class J implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1506a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ File f1507b;

    public /* synthetic */ J(File file, int i10) {
        this.f1506a = i10;
        this.f1507b = file;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String deleteFileOrDirectory$lambda$0;
        String deleteSharedPreferencesFile$lambda$1;
        String deleteSharedPreferencesFile$lambda$2;
        String deleteDataStoreFile$lambda$3;
        String deleteDataStoreFile$lambda$4;
        String deleteDataStoreFile$lambda$5;
        String localBitmap$lambda$10;
        switch (this.f1506a) {
            case 0:
                return Braze.Companion.wipeData$lambda$39$lambda$38(this.f1507b);
            case 1:
                return Braze.Companion.wipeData$lambda$43$lambda$42(this.f1507b);
            case 2:
                return com.braze.images.c.a(this.f1507b);
            case 3:
                deleteFileOrDirectory$lambda$0 = BrazeFileUtils.deleteFileOrDirectory$lambda$0(this.f1507b);
                return deleteFileOrDirectory$lambda$0;
            case 4:
                deleteSharedPreferencesFile$lambda$1 = BrazeFileUtils.deleteSharedPreferencesFile$lambda$1(this.f1507b);
                return deleteSharedPreferencesFile$lambda$1;
            case 5:
                deleteSharedPreferencesFile$lambda$2 = BrazeFileUtils.deleteSharedPreferencesFile$lambda$2(this.f1507b);
                return deleteSharedPreferencesFile$lambda$2;
            case 6:
                deleteDataStoreFile$lambda$3 = BrazeFileUtils.deleteDataStoreFile$lambda$3(this.f1507b);
                return deleteDataStoreFile$lambda$3;
            case 7:
                deleteDataStoreFile$lambda$4 = BrazeFileUtils.deleteDataStoreFile$lambda$4(this.f1507b);
                return deleteDataStoreFile$lambda$4;
            case 8:
                deleteDataStoreFile$lambda$5 = BrazeFileUtils.deleteDataStoreFile$lambda$5(this.f1507b);
                return deleteDataStoreFile$lambda$5;
            case 9:
                localBitmap$lambda$10 = BrazeImageUtils.getLocalBitmap$lambda$10(this.f1507b);
                return localBitmap$lambda$10;
            case 10:
                return com.braze.triggers.managers.a.c(this.f1507b);
            default:
                return com.braze.triggers.managers.a.b(this.f1507b);
        }
    }
}
