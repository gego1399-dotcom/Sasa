package i8;

import com.checkout.components.core.network.model.request.RedirectContext;
import kotlin.text.StringsKt;

/* renamed from: i8.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3705a {
    public static RedirectContext a(String str) {
        if (str == null) {
            return null;
        }
        if (StringsKt.G1(str)) {
            str = null;
        }
        if (str != null) {
            return new RedirectContext("cko-redirect", "redirect-callback", str);
        }
        return null;
    }
}
