package O8;

import android.content.Context;
import com.checkout.components.interfaces.localisation.ComponentTranslationKey;
import java.util.Arrays;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public final Context f11210a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f11211b;

    public a(Context context, Map map) {
        Intrinsics.d(context, "context");
        this.f11210a = context;
        this.f11211b = map;
    }

    public final String a(int i10) {
        return b(i10, "");
    }

    public final String b(int i10, String... strArr) {
        String str;
        String str2;
        ComponentTranslationKey c2 = c(i10);
        if (c2 != null) {
            Map map = this.f11211b;
            if (map == null || (str2 = (String) map.get(c2)) == null) {
                str = null;
            } else {
                Object[] copyOf = Arrays.copyOf(strArr, strArr.length);
                str = String.format(str2, Arrays.copyOf(copyOf, copyOf.length));
            }
            if (str != null) {
                return str;
            }
        }
        String string = this.f11210a.getString(i10, Arrays.copyOf(strArr, strArr.length));
        Intrinsics.c(string, "getString(...)");
        return string;
    }

    public abstract ComponentTranslationKey c(int i10);
}
