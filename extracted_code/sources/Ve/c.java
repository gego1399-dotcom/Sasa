package Ve;

import Rh.C;
import java.util.regex.Pattern;

/* loaded from: classes3.dex */
public final class c implements d {

    /* renamed from: b, reason: collision with root package name */
    public static final Pattern f17035b = Pattern.compile("^[\\p{L}\\p{N}]+$");

    /* renamed from: a, reason: collision with root package name */
    public final String f17036a;

    public c(String str) {
        this.f17036a = str.concat("_");
    }

    public final String a(Object obj) {
        String obj2 = obj.toString();
        if (!f17035b.matcher(obj2).matches()) {
            throw new IllegalArgumentException(C.p("Invalid key: ", obj2));
        }
        return this.f17036a + obj;
    }
}
