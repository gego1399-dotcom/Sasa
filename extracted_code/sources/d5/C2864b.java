package d5;

import Vl.AbstractC1011b;
import Vl.E;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.net.Uri;
import android.util.TypedValue;
import android.webkit.MimeTypeMap;
import b5.C1465a;
import b5.C1475k;
import b5.C1476l;
import com.google.android.gms.internal.measurement.AbstractC2205j0;
import java.io.File;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.p;
import org.xmlpull.v1.XmlPullParserException;
import z4.o;

/* renamed from: d5.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2864b implements h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41817a;

    /* renamed from: b, reason: collision with root package name */
    public final Uri f41818b;

    /* renamed from: c, reason: collision with root package name */
    public final j5.n f41819c;

    public /* synthetic */ C2864b(Uri uri, j5.n nVar, int i10) {
        this.f41817a = i10;
        this.f41818b = uri;
        this.f41819c = nVar;
    }

    @Override // d5.h
    public final Object a(Continuation continuation) {
        Drawable drawable;
        int i10 = this.f41817a;
        Uri uri = this.f41818b;
        j5.n nVar = this.f41819c;
        boolean z5 = true;
        switch (i10) {
            case 0:
                String T7 = CollectionsKt.T(CollectionsKt.E(uri.getPathSegments(), 1), "/", null, null, null, 62);
                E c2 = AbstractC1011b.c(AbstractC1011b.i(nVar.f49902a.getAssets().open(T7)));
                Context context = nVar.f49902a;
                Intrinsics.checkNotNull(uri.getLastPathSegment());
                C1465a c1465a = new C1465a();
                Bitmap.Config[] configArr = n5.f.f52153a;
                File cacheDir = context.getCacheDir();
                cacheDir.mkdirs();
                return new n(new C1476l(c2, cacheDir, c1465a), n5.f.b(MimeTypeMap.getSingleton(), T7), 3);
            default:
                String authority = uri.getAuthority();
                if (authority == null || StringsKt.G1(authority)) {
                    authority = null;
                }
                if (authority == null) {
                    throw new IllegalStateException(Intrinsics.j(uri, "Invalid android.resource URI: "));
                }
                String str = (String) CollectionsKt.W(uri.getPathSegments());
                Integer o12 = str != null ? p.o1(str) : null;
                if (o12 == null) {
                    throw new IllegalStateException(Intrinsics.j(uri, "Invalid android.resource URI: "));
                }
                int intValue = o12.intValue();
                Context context2 = nVar.f49902a;
                Resources resources = Intrinsics.areEqual(authority, context2.getPackageName()) ? context2.getResources() : context2.getPackageManager().getResourcesForApplication(authority);
                TypedValue typedValue = new TypedValue();
                resources.getValue(intValue, typedValue, true);
                CharSequence charSequence = typedValue.string;
                String b7 = n5.f.b(MimeTypeMap.getSingleton(), charSequence.subSequence(StringsKt.J1(charSequence, '/', 0, 6), charSequence.length()).toString());
                if (!Intrinsics.areEqual(b7, "text/xml")) {
                    TypedValue typedValue2 = new TypedValue();
                    E c4 = AbstractC1011b.c(AbstractC1011b.i(resources.openRawResource(intValue, typedValue2)));
                    C1475k c1475k = new C1475k(typedValue2.density);
                    File cacheDir2 = context2.getCacheDir();
                    cacheDir2.mkdirs();
                    return new n(new C1476l(c4, cacheDir2, c1475k), b7, 3);
                }
                if (Intrinsics.areEqual(authority, context2.getPackageName())) {
                    drawable = Hf.c.D(context2, intValue);
                    if (drawable == null) {
                        throw new IllegalStateException(Intrinsics.j(o12, "Invalid resource ID: ").toString());
                    }
                } else {
                    XmlResourceParser xml = resources.getXml(intValue);
                    int next = xml.next();
                    while (next != 2 && next != 1) {
                        next = xml.next();
                    }
                    if (next != 2) {
                        throw new XmlPullParserException("No start tag found.");
                    }
                    Resources.Theme theme = context2.getTheme();
                    ThreadLocal threadLocal = H1.l.f6078a;
                    drawable = resources.getDrawable(intValue, theme);
                    if (drawable == null) {
                        throw new IllegalStateException(Intrinsics.j(o12, "Invalid resource ID: ").toString());
                    }
                }
                if (!(drawable instanceof VectorDrawable) && !(drawable instanceof o)) {
                    z5 = false;
                }
                if (z5) {
                    drawable = new BitmapDrawable(context2.getResources(), AbstractC2205j0.o(drawable, nVar.f49903b, nVar.f49904c, nVar.f49905d, nVar.f49906e));
                }
                return new C2867e(drawable, z5, 3);
        }
    }
}
