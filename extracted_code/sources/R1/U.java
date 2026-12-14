package R1;

import android.view.ContentInfo;
import android.view.View;
import java.util.Objects;

/* loaded from: classes3.dex */
public abstract class U {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static C0757g b(View view, C0757g c0757g) {
        ContentInfo c2 = c0757g.f13154a.c();
        Objects.requireNonNull(c2);
        ContentInfo performReceiveContent = view.performReceiveContent(c2);
        if (performReceiveContent == null) {
            return null;
        }
        return performReceiveContent == c2 ? c0757g : new C0757g(new C0749c(performReceiveContent));
    }
}
