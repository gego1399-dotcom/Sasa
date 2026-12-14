package M5;

import android.app.Activity;
import com.braze.enums.inappmessage.Orientation;
import com.braze.support.BrazeImageUtils;
import com.braze.support.JsonUtils;
import com.braze.ui.support.ViewUtils;
import d1.J;
import java.net.URL;
import kotlin.jvm.functions.Function0;
import org.json.JSONArray;

/* loaded from: classes3.dex */
public final /* synthetic */ class C implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10150a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f10151b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f10152c;

    public /* synthetic */ C(int i10, int i11, Object obj) {
        this.f10150a = i11;
        this.f10151b = i10;
        this.f10152c = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String remoteBitmap$lambda$18;
        String convertStringJsonArrayToList$lambda$1;
        String activityRequestedOrientation$lambda$4;
        String isCurrentOrientationValid$lambda$7;
        switch (this.f10150a) {
            case 0:
                return com.braze.managers.w.a(this.f10151b, (com.braze.managers.w) this.f10152c);
            case 1:
                return Integer.valueOf(((J) ((Ac.h) this.f10152c).f749e).f41636b.d(this.f10151b));
            case 2:
                remoteBitmap$lambda$18 = BrazeImageUtils.getRemoteBitmap$lambda$18(this.f10151b, (URL) this.f10152c);
                return remoteBitmap$lambda$18;
            case 3:
                convertStringJsonArrayToList$lambda$1 = JsonUtils.convertStringJsonArrayToList$lambda$1(this.f10151b, (JSONArray) this.f10152c);
                return convertStringJsonArrayToList$lambda$1;
            case 4:
                activityRequestedOrientation$lambda$4 = ViewUtils.setActivityRequestedOrientation$lambda$4(this.f10151b, (Activity) this.f10152c);
                return activityRequestedOrientation$lambda$4;
            default:
                isCurrentOrientationValid$lambda$7 = ViewUtils.isCurrentOrientationValid$lambda$7(this.f10151b, (Orientation) this.f10152c);
                return isCurrentOrientationValid$lambda$7;
        }
    }

    public /* synthetic */ C(Ac.h hVar, int i10) {
        this.f10150a = 1;
        this.f10152c = hVar;
        this.f10151b = i10;
    }
}
