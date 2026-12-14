package n5;

import Gl.r;
import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.talabat.R;
import g0.AbstractC3328c;
import j5.t;
import java.io.Closeable;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final Bitmap.Config[] f52153a = {Bitmap.Config.ARGB_8888, Bitmap.Config.RGBA_F16};

    /* renamed from: b, reason: collision with root package name */
    public static final Bitmap.Config f52154b = Bitmap.Config.HARDWARE;

    /* renamed from: c, reason: collision with root package name */
    public static final r f52155c = new r((String[]) new ArrayList(20).toArray(new String[0]));

    public static final void a(Closeable closeable) {
        try {
            closeable.close();
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    public static final String b(MimeTypeMap mimeTypeMap, String str) {
        if (str == null || StringsKt.G1(str)) {
            return null;
        }
        String c2 = StringsKt.c2(StringsKt.c2(str, '#'), '?');
        return mimeTypeMap.getMimeTypeFromExtension(StringsKt.Y1('.', StringsKt.Y1('/', c2, c2), ""));
    }

    public static final t c(ImageView imageView) {
        t tVar;
        Object tag = imageView.getTag(R.id.coil_request_manager);
        t tVar2 = tag instanceof t ? (t) tag : null;
        if (tVar2 != null) {
            return tVar2;
        }
        synchronized (imageView) {
            try {
                Object tag2 = imageView.getTag(R.id.coil_request_manager);
                tVar = tag2 instanceof t ? (t) tag2 : null;
                if (tVar == null) {
                    tVar = new t(imageView);
                    imageView.addOnAttachStateChangeListener(tVar);
                    imageView.setTag(R.id.coil_request_manager, tVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return tVar;
    }

    public static final boolean d(Uri uri) {
        return Intrinsics.areEqual(uri.getScheme(), "file") && Intrinsics.areEqual((String) CollectionsKt.L(uri.getPathSegments()), "android_asset");
    }

    public static final int e(Zl.b bVar, int i10) {
        if (bVar instanceof k5.a) {
            return ((k5.a) bVar).f50527a;
        }
        int d7 = AbstractC3328c.d(i10);
        if (d7 == 0) {
            return LinearLayoutManager.INVALID_OFFSET;
        }
        if (d7 == 1) {
            return Integer.MAX_VALUE;
        }
        throw new NoWhenBranchMatchedException();
    }
}
