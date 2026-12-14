package hi;

import android.content.Context;
import c3.InterfaceC1549B;
import java.util.HashMap;
import java.util.Map;
import kotlin.text.StringsKt;
import z2.C5398y;

/* loaded from: classes4.dex */
public abstract class s {

    /* renamed from: a, reason: collision with root package name */
    public final String f46426a;

    public s(String str, int i10) {
        switch (i10) {
            case 1:
                this.f46426a = StringsKt.O1(str, "/").concat("/logging");
                break;
            default:
                this.f46426a = str;
                break;
        }
    }

    public static C3604d a(String str) {
        if (str.startsWith("asset:///")) {
            return new C3604d(str, 0);
        }
        throw new IllegalArgumentException("assetUrl must start with 'asset:///'");
    }

    public static C3603c b(String str, Map map, int i10) {
        return new C3603c(str, i10, new HashMap(map));
    }

    public static C3604d c(String str) {
        if (str.startsWith("rtsp://")) {
            return new C3604d(str, 1);
        }
        throw new IllegalArgumentException("rtspUrl must start with 'rtsp://'");
    }

    public abstract C5398y d();

    public abstract InterfaceC1549B e(Context context);
}
