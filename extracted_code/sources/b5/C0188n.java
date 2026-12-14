package B5;

import com.braze.Braze;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: B5.n, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0188n implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1583a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f1584b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Braze f1585c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f1586d;

    public /* synthetic */ C0188n(Braze braze, String str, String str2) {
        this.f1583a = 2;
        this.f1585c = braze;
        this.f1584b = str;
        this.f1586d = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Unit logPushStoryPageClicked$lambda$71;
        Unit addSerializedCardJsonToStorage$lambda$169;
        Unit logBannerClick$lambda$97;
        Unit changeUser$lambda$136;
        switch (this.f1583a) {
            case 0:
                logPushStoryPageClicked$lambda$71 = Braze.logPushStoryPageClicked$lambda$71(this.f1584b, this.f1586d, this.f1585c);
                return logPushStoryPageClicked$lambda$71;
            case 1:
                addSerializedCardJsonToStorage$lambda$169 = Braze.addSerializedCardJsonToStorage$lambda$169(this.f1584b, this.f1585c, this.f1586d);
                return addSerializedCardJsonToStorage$lambda$169;
            case 2:
                logBannerClick$lambda$97 = Braze.logBannerClick$lambda$97(this.f1585c, this.f1584b, this.f1586d);
                return logBannerClick$lambda$97;
            default:
                changeUser$lambda$136 = Braze.changeUser$lambda$136(this.f1584b, this.f1585c, this.f1586d);
                return changeUser$lambda$136;
        }
    }

    public /* synthetic */ C0188n(String str, Braze braze, String str2, int i10) {
        this.f1583a = i10;
        this.f1584b = str;
        this.f1585c = braze;
        this.f1586d = str2;
    }

    public /* synthetic */ C0188n(String str, String str2, Braze braze) {
        this.f1583a = 0;
        this.f1584b = str;
        this.f1586d = str2;
        this.f1585c = braze;
    }
}
