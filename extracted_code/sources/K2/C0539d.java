package K2;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;

/* renamed from: K2.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0539d extends ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    public final ContentResolver f8974a;

    /* renamed from: b, reason: collision with root package name */
    public final Uri f8975b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0540e f8976c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0539d(C0540e c0540e, Handler handler, ContentResolver contentResolver, Uri uri) {
        super(handler);
        this.f8976c = c0540e;
        this.f8974a = contentResolver;
        this.f8975b = uri;
    }

    public final void a() {
        this.f8974a.registerContentObserver(this.f8975b, false, this);
    }

    public final void b() {
        this.f8974a.unregisterContentObserver(this);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z5) {
        C0540e c0540e = this.f8976c;
        c0540e.a(C0537b.c(c0540e.f8977a, c0540e.f8985i, c0540e.f8984h));
    }
}
