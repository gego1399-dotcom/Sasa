package L5;

import android.net.Uri;
import com.braze.images.DefaultBrazeImageLoader;
import com.braze.support.BrazeImageUtils;
import com.braze.ui.BrazeWebViewClient;
import com.braze.ui.actions.UriAction;
import com.braze.ui.actions.brazeactions.BrazeActionParser;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class a implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9720a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Uri f9721b;

    public /* synthetic */ a(Uri uri, int i10) {
        this.f9720a = i10;
        this.f9721b = uri;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String shouldSkipCaching$lambda$3;
        String localBitmap$lambda$8;
        String bitmap$lambda$7;
        String localBitmap$lambda$9;
        String handleUrlOverride$lambda$8;
        String handleQueryAction$lambda$10;
        String openUriWithActionViewFromPush$lambda$6;
        String brazeActionVersionAndJson$lambda$7;
        String execute$lambda$3;
        String execute$lambda$4;
        switch (this.f9720a) {
            case 0:
                shouldSkipCaching$lambda$3 = DefaultBrazeImageLoader.shouldSkipCaching$lambda$3(this.f9721b);
                return shouldSkipCaching$lambda$3;
            case 1:
                localBitmap$lambda$8 = BrazeImageUtils.getLocalBitmap$lambda$8(this.f9721b);
                return localBitmap$lambda$8;
            case 2:
                bitmap$lambda$7 = BrazeImageUtils.getBitmap$lambda$7(this.f9721b);
                return bitmap$lambda$7;
            case 3:
                localBitmap$lambda$9 = BrazeImageUtils.getLocalBitmap$lambda$9(this.f9721b);
                return localBitmap$lambda$9;
            case 4:
                handleUrlOverride$lambda$8 = BrazeWebViewClient.handleUrlOverride$lambda$8(this.f9721b);
                return handleUrlOverride$lambda$8;
            case 5:
                handleQueryAction$lambda$10 = BrazeWebViewClient.handleQueryAction$lambda$10(this.f9721b);
                return handleQueryAction$lambda$10;
            case 6:
                openUriWithActionViewFromPush$lambda$6 = UriAction.openUriWithActionViewFromPush$lambda$6(this.f9721b);
                return openUriWithActionViewFromPush$lambda$6;
            case 7:
                brazeActionVersionAndJson$lambda$7 = BrazeActionParser.getBrazeActionVersionAndJson$lambda$7(this.f9721b);
                return brazeActionVersionAndJson$lambda$7;
            case 8:
                execute$lambda$3 = BrazeActionParser.execute$lambda$3(this.f9721b);
                return execute$lambda$3;
            default:
                execute$lambda$4 = BrazeActionParser.execute$lambda$4(this.f9721b);
                return execute$lambda$4;
        }
    }
}
