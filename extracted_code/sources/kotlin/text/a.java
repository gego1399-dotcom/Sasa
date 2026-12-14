package kotlin.text;

import com.adjust.sdk.Constants;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final Charset f50919a;

    /* renamed from: b, reason: collision with root package name */
    public static final Charset f50920b;

    /* renamed from: c, reason: collision with root package name */
    public static final Charset f50921c;

    /* renamed from: d, reason: collision with root package name */
    public static volatile Charset f50922d;

    /* renamed from: e, reason: collision with root package name */
    public static volatile Charset f50923e;

    static {
        Charset forName = Charset.forName(Constants.ENCODING);
        Intrinsics.c(forName, "forName(...)");
        f50919a = forName;
        Intrinsics.c(Charset.forName("UTF-16"), "forName(...)");
        Intrinsics.c(Charset.forName("UTF-16BE"), "forName(...)");
        Intrinsics.c(Charset.forName("UTF-16LE"), "forName(...)");
        Charset forName2 = Charset.forName("US-ASCII");
        Intrinsics.c(forName2, "forName(...)");
        f50920b = forName2;
        Charset forName3 = Charset.forName("ISO-8859-1");
        Intrinsics.c(forName3, "forName(...)");
        f50921c = forName3;
    }
}
