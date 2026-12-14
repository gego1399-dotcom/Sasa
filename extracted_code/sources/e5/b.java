package E5;

import com.braze.communication.dust.h;
import com.braze.communication.dust.i;
import com.braze.storage.p;
import com.braze.support.WebContentUtils;
import com.braze.ui.support.UriUtils;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes3.dex */
public final /* synthetic */ class b implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3958a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f3959b;

    public /* synthetic */ b(Ref.ObjectRef objectRef, int i10) {
        this.f3958a = i10;
        this.f3959b = objectRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String unpackZipIntoDirectory$lambda$10$lambda$9;
        String unpackZipIntoDirectory$lambda$10$lambda$7;
        String queryParameters$lambda$0;
        String queryParameters$lambda$2;
        switch (this.f3958a) {
            case 0:
                return h.a(this.f3959b);
            case 1:
                return h.b(this.f3959b);
            case 2:
                return i.a(this.f3959b);
            case 3:
                return i.b(this.f3959b);
            case 4:
                return p.a(this.f3959b);
            case 5:
                unpackZipIntoDirectory$lambda$10$lambda$9 = WebContentUtils.unpackZipIntoDirectory$lambda$10$lambda$9(this.f3959b);
                return unpackZipIntoDirectory$lambda$10$lambda$9;
            case 6:
                unpackZipIntoDirectory$lambda$10$lambda$7 = WebContentUtils.unpackZipIntoDirectory$lambda$10$lambda$7(this.f3959b);
                return unpackZipIntoDirectory$lambda$10$lambda$7;
            case 7:
                queryParameters$lambda$0 = UriUtils.getQueryParameters$lambda$0(this.f3959b);
                return queryParameters$lambda$0;
            default:
                queryParameters$lambda$2 = UriUtils.getQueryParameters$lambda$2(this.f3959b);
                return queryParameters$lambda$2;
        }
    }
}
