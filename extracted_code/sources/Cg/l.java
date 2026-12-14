package Cg;

import com.oppwa.mobile.connect.payment.ImageDetail;
import com.oppwa.mobile.connect.provider.model.response.Image;
import com.oppwa.mobile.connect.provider.parser.ImagesResponseParser;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/* loaded from: classes4.dex */
public final /* synthetic */ class l implements Function {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2710a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ImagesResponseParser f2711b;

    public /* synthetic */ l(ImagesResponseParser imagesResponseParser, int i10) {
        this.f2710a = i10;
        this.f2711b = imagesResponseParser;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int a2;
        String a10;
        ImageDetail a11;
        switch (this.f2710a) {
            case 0:
                a2 = this.f2711b.a((Image) obj);
                return Integer.valueOf(a2);
            case 1:
                a10 = this.f2711b.a((List<Image>) obj);
                return a10;
            default:
                a11 = this.f2711b.a((Map.Entry<String, List<Image>>) obj);
                return a11;
        }
    }
}
