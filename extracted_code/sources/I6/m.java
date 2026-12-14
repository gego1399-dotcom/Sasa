package I6;

import L6.G;
import android.content.Context;
import android.net.Uri;

/* loaded from: classes3.dex */
public final class m implements q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7547a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f7548b;

    public m(Context context, int i10) {
        this.f7547a = i10;
        switch (i10) {
            case 1:
                this.f7548b = context.getApplicationContext();
                break;
            case 2:
                this.f7548b = context.getApplicationContext();
                break;
            default:
                this.f7548b = context;
                break;
        }
    }

    @Override // I6.q
    public final p a(Object obj, int i10, int i11, C6.i iVar) {
        Long l10;
        switch (this.f7547a) {
            case 0:
                Uri uri = (Uri) obj;
                return new p(new X6.b(uri), new l(0, this.f7548b, uri));
            case 1:
                Uri uri2 = (Uri) obj;
                if (i10 == Integer.MIN_VALUE || i11 == Integer.MIN_VALUE || i10 > 512 || i11 > 384) {
                    return null;
                }
                X6.b bVar = new X6.b(uri2);
                Context context = this.f7548b;
                return new p(bVar, D6.b.c(context, uri2, new D6.a(context.getContentResolver(), 0)));
            default:
                Uri uri3 = (Uri) obj;
                if (i10 == Integer.MIN_VALUE || i11 == Integer.MIN_VALUE || i10 > 512 || i11 > 384 || (l10 = (Long) iVar.c(G.f9730d)) == null || l10.longValue() != -1) {
                    return null;
                }
                X6.b bVar2 = new X6.b(uri3);
                Context context2 = this.f7548b;
                return new p(bVar2, D6.b.c(context2, uri3, new D6.a(context2.getContentResolver(), 1)));
        }
    }

    @Override // I6.q
    public final boolean b(Object obj) {
        switch (this.f7547a) {
            case 0:
                return Qb.a.v((Uri) obj);
            case 1:
                Uri uri = (Uri) obj;
                return Qb.a.v(uri) && !uri.getPathSegments().contains("video");
            default:
                Uri uri2 = (Uri) obj;
                return Qb.a.v(uri2) && uri2.getPathSegments().contains("video");
        }
    }
}
