package a6;

import com.braze.requests.util.f;
import com.braze.support.BrazeImageUtils;
import com.braze.ui.contentcards.adapters.ContentCardAdapter;
import com.braze.ui.inappmessage.DefaultInAppMessageViewWrapper$open$2;
import kotlin.jvm.functions.Function0;

/* renamed from: a6.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C1131a implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19836a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f19837b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f19838c;

    public /* synthetic */ C1131a(int i10, int i11, int i12) {
        this.f19836a = i12;
        this.f19837b = i10;
        this.f19838c = i11;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String remoteBitmap$lambda$19;
        String destinationHeightAndWidthPixels$lambda$23;
        String localBitmap$lambda$12;
        String markOnScreenCardsAsRead$lambda$5;
        String onLayoutChange$lambda$0;
        switch (this.f19836a) {
            case 0:
                return f.b(this.f19837b, this.f19838c);
            case 1:
                remoteBitmap$lambda$19 = BrazeImageUtils.getRemoteBitmap$lambda$19(this.f19837b, this.f19838c);
                return remoteBitmap$lambda$19;
            case 2:
                destinationHeightAndWidthPixels$lambda$23 = BrazeImageUtils.getDestinationHeightAndWidthPixels$lambda$23(this.f19837b, this.f19838c);
                return destinationHeightAndWidthPixels$lambda$23;
            case 3:
                localBitmap$lambda$12 = BrazeImageUtils.getLocalBitmap$lambda$12(this.f19837b, this.f19838c);
                return localBitmap$lambda$12;
            case 4:
                markOnScreenCardsAsRead$lambda$5 = ContentCardAdapter.markOnScreenCardsAsRead$lambda$5(this.f19837b, this.f19838c);
                return markOnScreenCardsAsRead$lambda$5;
            default:
                onLayoutChange$lambda$0 = DefaultInAppMessageViewWrapper$open$2.onLayoutChange$lambda$0(this.f19837b, this.f19838c);
                return onLayoutChange$lambda$0;
        }
    }
}
