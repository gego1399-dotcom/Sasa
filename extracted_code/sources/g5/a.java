package g5;

import Gl.t;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import j5.n;
import java.io.File;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import n5.f;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45207a;

    public /* synthetic */ a(int i10) {
        this.f45207a = i10;
    }

    public final Object a(Object obj, n nVar) {
        String scheme;
        String authority;
        switch (this.f45207a) {
            case 0:
                Uri uri = (Uri) obj;
                if (!f.d(uri) && ((scheme = uri.getScheme()) == null || Intrinsics.areEqual(scheme, "file"))) {
                    String path = uri.getPath();
                    if (path == null) {
                        path = "";
                    }
                    if (StringsKt.U1(path, '/') && ((String) CollectionsKt.L(uri.getPathSegments())) != null) {
                        String path2 = uri.getPath();
                        Intrinsics.checkNotNull(path2);
                        return new File(path2);
                    }
                }
                return null;
            case 1:
                return ((t) obj).f5989i;
            case 2:
                int intValue = ((Number) obj).intValue();
                Context context = nVar.f49902a;
                try {
                    if (context.getResources().getResourceEntryName(intValue) != null) {
                        Uri parse = Uri.parse("android.resource://" + ((Object) context.getPackageName()) + '/' + intValue);
                        Intrinsics.c(parse, "parse(this)");
                        return parse;
                    }
                } catch (Resources.NotFoundException unused) {
                }
                return null;
            case 3:
                Uri uri2 = (Uri) obj;
                if (!Intrinsics.areEqual(uri2.getScheme(), "android.resource") || (authority = uri2.getAuthority()) == null || StringsKt.G1(authority) || uri2.getPathSegments().size() != 2) {
                    return null;
                }
                String authority2 = uri2.getAuthority();
                if (authority2 == null) {
                    authority2 = "";
                }
                Resources resourcesForApplication = nVar.f49902a.getPackageManager().getResourcesForApplication(authority2);
                List<String> pathSegments = uri2.getPathSegments();
                int identifier = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority2);
                if (identifier == 0) {
                    throw new IllegalStateException(Intrinsics.j(uri2, "Invalid android.resource URI: ").toString());
                }
                Uri parse2 = Uri.parse("android.resource://" + authority2 + '/' + identifier);
                Intrinsics.c(parse2, "parse(this)");
                return parse2;
            default:
                Uri parse3 = Uri.parse((String) obj);
                Intrinsics.c(parse3, "parse(this)");
                return parse3;
        }
    }
}
