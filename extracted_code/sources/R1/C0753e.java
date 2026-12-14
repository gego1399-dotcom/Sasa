package R1;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.Locale;

/* renamed from: R1.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0753e implements InterfaceC0751d, InterfaceC0755f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13138a = 0;

    /* renamed from: b, reason: collision with root package name */
    public ClipData f13139b;

    /* renamed from: c, reason: collision with root package name */
    public int f13140c;

    /* renamed from: d, reason: collision with root package name */
    public int f13141d;

    /* renamed from: e, reason: collision with root package name */
    public Uri f13142e;

    /* renamed from: f, reason: collision with root package name */
    public Bundle f13143f;

    public /* synthetic */ C0753e() {
    }

    @Override // R1.InterfaceC0751d
    public void a(Uri uri) {
        this.f13142e = uri;
    }

    @Override // R1.InterfaceC0755f
    public int b() {
        return this.f13140c;
    }

    @Override // R1.InterfaceC0751d
    public C0757g build() {
        return new C0757g(new C0753e(this));
    }

    @Override // R1.InterfaceC0755f
    public ContentInfo c() {
        return null;
    }

    @Override // R1.InterfaceC0755f
    public ClipData d() {
        return this.f13139b;
    }

    @Override // R1.InterfaceC0751d
    public void e(int i10) {
        this.f13141d = i10;
    }

    @Override // R1.InterfaceC0755f
    public int getFlags() {
        return this.f13141d;
    }

    @Override // R1.InterfaceC0751d
    public void setExtras(Bundle bundle) {
        this.f13143f = bundle;
    }

    public String toString() {
        String str;
        switch (this.f13138a) {
            case 1:
                Uri uri = this.f13142e;
                StringBuilder sb2 = new StringBuilder("ContentInfoCompat{clip=");
                sb2.append(this.f13139b.getDescription());
                sb2.append(", source=");
                int i10 = this.f13140c;
                sb2.append(i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? String.valueOf(i10) : "SOURCE_PROCESS_TEXT" : "SOURCE_AUTOFILL" : "SOURCE_DRAG_AND_DROP" : "SOURCE_INPUT_METHOD" : "SOURCE_CLIPBOARD" : "SOURCE_APP");
                sb2.append(", flags=");
                int i11 = this.f13141d;
                sb2.append((i11 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i11));
                if (uri == null) {
                    str = "";
                } else {
                    str = ", hasLinkUri(" + uri.toString().length() + ")";
                }
                sb2.append(str);
                return A.B.q(sb2, this.f13143f != null ? ", hasExtras" : "", "}");
            default:
                return super.toString();
        }
    }

    public C0753e(C0753e c0753e) {
        ClipData clipData = c0753e.f13139b;
        clipData.getClass();
        this.f13139b = clipData;
        int i10 = c0753e.f13140c;
        if (i10 < 0) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException("source is out of range of [0, 5] (too low)");
        }
        if (i10 > 5) {
            Locale locale2 = Locale.US;
            throw new IllegalArgumentException("source is out of range of [0, 5] (too high)");
        }
        this.f13140c = i10;
        int i11 = c0753e.f13141d;
        if ((i11 & 1) == i11) {
            this.f13141d = i11;
            this.f13142e = c0753e.f13142e;
            this.f13143f = c0753e.f13143f;
        } else {
            throw new IllegalArgumentException("Requested flags 0x" + Integer.toHexString(i11) + ", but only 0x" + Integer.toHexString(1) + " are allowed");
        }
    }
}
