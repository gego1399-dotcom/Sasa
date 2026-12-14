package D6;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;

/* loaded from: classes3.dex */
public final class a implements c {

    /* renamed from: c, reason: collision with root package name */
    public static final String[] f3390c = {"_data"};

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f3391d = {"_data"};

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3392a;

    /* renamed from: b, reason: collision with root package name */
    public final ContentResolver f3393b;

    public /* synthetic */ a(ContentResolver contentResolver, int i10) {
        this.f3392a = i10;
        this.f3393b = contentResolver;
    }

    @Override // D6.c
    public final Cursor a(Uri uri) {
        switch (this.f3392a) {
            case 0:
                String lastPathSegment = uri.getLastPathSegment();
                return this.f3393b.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f3390c, "kind = 1 AND image_id = ?", new String[]{lastPathSegment}, null);
            default:
                String lastPathSegment2 = uri.getLastPathSegment();
                return this.f3393b.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f3391d, "kind = 1 AND video_id = ?", new String[]{lastPathSegment2}, null);
        }
    }
}
