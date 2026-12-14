package a5;

import android.content.Context;

/* renamed from: a5.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1125a {

    /* renamed from: a, reason: collision with root package name */
    public static final C1125a f19809a = new C1125a();

    /* renamed from: b, reason: collision with root package name */
    public static g f19810b;

    public static final g a(Context context) {
        g gVar = f19810b;
        if (gVar != null) {
            return gVar;
        }
        synchronized (f19809a) {
            g gVar2 = f19810b;
            if (gVar2 != null) {
                return gVar2;
            }
            context.getApplicationContext();
            g l10 = android.support.v4.media.session.a.l(context);
            f19810b = l10;
            return l10;
        }
    }
}
