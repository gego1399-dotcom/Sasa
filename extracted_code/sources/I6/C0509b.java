package I6;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: I6.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0509b implements q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7519a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f7520b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f7521c;

    public /* synthetic */ C0509b(int i10, Object obj, Object obj2) {
        this.f7519a = i10;
        this.f7521c = obj;
        this.f7520b = obj2;
    }

    @Override // I6.q
    public final p a(Object obj, int i10, int i11, C6.i iVar) {
        com.bumptech.glide.load.data.j jVar;
        p a2;
        Uri uri;
        switch (this.f7519a) {
            case 0:
                Uri uri2 = (Uri) obj;
                String substring = uri2.toString().substring(22);
                X6.b bVar = new X6.b(uri2);
                AssetManager assetManager = (AssetManager) this.f7521c;
                switch (((C0508a) this.f7520b).f7517a) {
                    case 0:
                        jVar = new com.bumptech.glide.load.data.j(assetManager, substring, 0);
                        break;
                    default:
                        jVar = new com.bumptech.glide.load.data.j(assetManager, substring, 1);
                        break;
                }
                return new p(bVar, jVar);
            case 1:
                Integer num = (Integer) obj;
                Resources.Theme theme = (Resources.Theme) iVar.c(N6.e.f10569b);
                return new p(new X6.b(num), new e(theme, theme != null ? theme.getResources() : ((Context) this.f7521c).getResources(), (G6.e) this.f7520b, num.intValue()));
            case 2:
                ArrayList arrayList = (ArrayList) this.f7521c;
                int size = arrayList.size();
                ArrayList arrayList2 = new ArrayList(size);
                C6.f fVar = null;
                for (int i12 = 0; i12 < size; i12++) {
                    q qVar = (q) arrayList.get(i12);
                    if (qVar.b(obj) && (a2 = qVar.a(obj, i10, i11, iVar)) != null) {
                        fVar = a2.f7551a;
                        arrayList2.add(a2.f7553c);
                    }
                }
                if (arrayList2.isEmpty() || fVar == null) {
                    return null;
                }
                return new p(fVar, new u(arrayList2, (Q1.d) this.f7520b));
            case 3:
                Integer num2 = (Integer) obj;
                Resources resources = (Resources) this.f7520b;
                try {
                    uri = Uri.parse("android.resource://" + resources.getResourcePackageName(num2.intValue()) + '/' + resources.getResourceTypeName(num2.intValue()) + '/' + resources.getResourceEntryName(num2.intValue()));
                } catch (Resources.NotFoundException e10) {
                    if (Log.isLoggable("ResourceLoader", 5)) {
                        Log.w("ResourceLoader", "Received invalid resource id: " + num2, e10);
                    }
                    uri = null;
                }
                if (uri == null) {
                    return null;
                }
                return ((q) this.f7521c).a(uri, i10, i11, iVar);
            default:
                Uri uri3 = (Uri) obj;
                q qVar2 = (q) this.f7520b;
                List<String> pathSegments = uri3.getPathSegments();
                p pVar = null;
                if (pathSegments.size() == 1) {
                    try {
                        int parseInt = Integer.parseInt(uri3.getPathSegments().get(0));
                        if (parseInt != 0) {
                            pVar = qVar2.a(Integer.valueOf(parseInt), i10, i11, iVar);
                        } else if (Log.isLoggable("ResourceUriLoader", 5)) {
                            Log.w("ResourceUriLoader", "Failed to parse a valid non-0 resource id from: " + uri3);
                        }
                        return pVar;
                    } catch (NumberFormatException e11) {
                        if (!Log.isLoggable("ResourceUriLoader", 5)) {
                            return pVar;
                        }
                        Log.w("ResourceUriLoader", "Failed to parse resource id from: " + uri3, e11);
                        return pVar;
                    }
                }
                if (pathSegments.size() != 2) {
                    if (!Log.isLoggable("ResourceUriLoader", 5)) {
                        return null;
                    }
                    Log.w("ResourceUriLoader", "Failed to parse resource uri: " + uri3);
                    return null;
                }
                List<String> pathSegments2 = uri3.getPathSegments();
                String str = pathSegments2.get(0);
                String str2 = pathSegments2.get(1);
                Context context = (Context) this.f7521c;
                int identifier = context.getResources().getIdentifier(str2, str, context.getPackageName());
                if (identifier != 0) {
                    return qVar2.a(Integer.valueOf(identifier), i10, i11, iVar);
                }
                if (!Log.isLoggable("ResourceUriLoader", 5)) {
                    return null;
                }
                Log.w("ResourceUriLoader", "Failed to find resource id for: " + uri3);
                return null;
        }
    }

    @Override // I6.q
    public final boolean b(Object obj) {
        switch (this.f7519a) {
            case 0:
                Uri uri = (Uri) obj;
                return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
            case 1:
                return true;
            case 2:
                Iterator it = ((ArrayList) this.f7521c).iterator();
                while (it.hasNext()) {
                    if (((q) it.next()).b(obj)) {
                        return true;
                    }
                }
                return false;
            case 3:
                return true;
            default:
                Uri uri2 = (Uri) obj;
                return "android.resource".equals(uri2.getScheme()) && ((Context) this.f7521c).getPackageName().equals(uri2.getAuthority());
        }
    }

    public String toString() {
        switch (this.f7519a) {
            case 2:
                return "MultiModelLoader{modelLoaders=" + Arrays.toString(((ArrayList) this.f7521c).toArray()) + '}';
            default:
                return super.toString();
        }
    }

    public C0509b(Resources resources, q qVar) {
        this.f7519a = 3;
        this.f7520b = resources;
        this.f7521c = qVar;
    }

    public C0509b(Context context, G6.e eVar) {
        this.f7519a = 1;
        this.f7521c = context.getApplicationContext();
        this.f7520b = eVar;
    }

    public C0509b(Context context, q qVar) {
        this.f7519a = 4;
        this.f7521c = context.getApplicationContext();
        this.f7520b = qVar;
    }
}
