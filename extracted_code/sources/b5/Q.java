package B5;

import com.braze.BrazeUser;
import com.braze.support.BrazeFileUtils;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class Q implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1520a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f1521b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f1522c;

    public /* synthetic */ Q(int i10, String str) {
        this.f1520a = 2;
        this.f1522c = i10;
        this.f1521b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String incrementCustomUserAttribute$lambda$58;
        String downloadFileToPath$lambda$11;
        switch (this.f1520a) {
            case 0:
                incrementCustomUserAttribute$lambda$58 = BrazeUser.incrementCustomUserAttribute$lambda$58(this.f1521b, this.f1522c);
                return incrementCustomUserAttribute$lambda$58;
            case 1:
                return com.braze.models.outgoing.event.a.b(this.f1521b, this.f1522c);
            default:
                downloadFileToPath$lambda$11 = BrazeFileUtils.downloadFileToPath$lambda$11(this.f1522c, this.f1521b);
                return downloadFileToPath$lambda$11;
        }
    }

    public /* synthetic */ Q(String str, int i10, int i11) {
        this.f1520a = i11;
        this.f1521b = str;
        this.f1522c = i10;
    }
}
