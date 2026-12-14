package ea;

import com.checkout.components.interfaces.uicustomisation.font.FontFamily;
import com.talabat.R;

/* renamed from: ea.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC3190a {

    /* renamed from: a, reason: collision with root package name */
    public static final FontFamily.Custom f44009a;

    /* renamed from: b, reason: collision with root package name */
    public static final float f44010b;

    static {
        Integer valueOf = Integer.valueOf(R.font.cko_roboto_italic);
        Integer valueOf2 = Integer.valueOf(R.font.cko_roboto_light);
        Integer valueOf3 = Integer.valueOf(R.font.cko_roboto_medium);
        Integer valueOf4 = Integer.valueOf(R.font.cko_roboto_semi_bold);
        Integer valueOf5 = Integer.valueOf(R.font.cko_roboto_bold);
        f44009a = new FontFamily.Custom(R.font.cko_roboto_normal, valueOf, valueOf2, valueOf3, valueOf4, valueOf5, valueOf5);
        f44010b = 4;
    }
}
