package Cg;

import com.oppwa.mobile.connect.payment.ImageDetail;
import com.oppwa.mobile.connect.provider.model.response.Image;
import com.oppwa.mobile.connect.provider.parser.ImagesResponseParser;
import java.util.Map;
import java.util.function.Predicate;

/* loaded from: classes4.dex */
public final /* synthetic */ class k implements Predicate {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2708a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2709b;

    public /* synthetic */ k(int i10, Object obj) {
        this.f2708a = i10;
        this.f2709b = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        boolean b7;
        boolean b8;
        switch (this.f2708a) {
            case 0:
                b7 = ((ImagesResponseParser) this.f2709b).b((Image) obj);
                return b7;
            case 1:
                b8 = ((ImagesResponseParser) this.f2709b).b((Map.Entry<String, ImageDetail>) obj);
                return b8;
            default:
                return ((io.flutter.view.e) obj) == ((io.flutter.view.e) this.f2709b);
        }
    }
}
