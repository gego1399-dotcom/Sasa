package C4;

import android.net.Uri;
import android.webkit.WebResourceResponse;
import com.adjust.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f2569a;

    public v(ArrayList arrayList) {
        this.f2569a = arrayList;
    }

    public final WebResourceResponse a(Uri uri) {
        WebResourceResponse handle;
        Iterator it = this.f2569a.iterator();
        while (true) {
            t tVar = null;
            if (!it.hasNext()) {
                return null;
            }
            u uVar = (u) it.next();
            uVar.getClass();
            String str = uVar.f2567c;
            if ((!uri.getScheme().equals("http") || uVar.f2565a) && ((uri.getScheme().equals("http") || uri.getScheme().equals(Constants.SCHEME)) && uri.getAuthority().equals(uVar.f2566b) && uri.getPath().startsWith(str))) {
                tVar = uVar.f2568d;
            }
            if (tVar != null && (handle = tVar.handle(uri.getPath().replaceFirst(str, ""))) != null) {
                return handle;
            }
        }
    }
}
