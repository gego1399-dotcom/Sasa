package U3;

import android.text.Html;
import java.util.regex.Pattern;

/* loaded from: classes3.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static final Pattern f16037a = Pattern.compile("(&#13;)?&#10;");

    public static String a(CharSequence charSequence) {
        return f16037a.matcher(Html.escapeHtml(charSequence)).replaceAll("<br>");
    }
}
