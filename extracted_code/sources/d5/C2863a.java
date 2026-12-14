package d5;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.File;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: d5.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2863a implements g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41816a;

    public /* synthetic */ C2863a(int i10) {
        this.f41816a = i10;
    }

    @Override // d5.g
    public final h a(Object obj, j5.n nVar) {
        switch (this.f41816a) {
            case 0:
                Uri uri = (Uri) obj;
                if (n5.f.d(uri)) {
                    return new C2864b(uri, nVar, 0);
                }
                return null;
            case 1:
                return new C2865c((Bitmap) obj, nVar, 0);
            case 2:
                return new C2865c((ByteBuffer) obj, nVar, 1);
            case 3:
                Uri uri2 = (Uri) obj;
                if (Intrinsics.areEqual(uri2.getScheme(), RemoteMessageConst.Notification.CONTENT)) {
                    return new C2866d(uri2, nVar);
                }
                return null;
            case 4:
                return new C2865c((Drawable) obj, nVar, 2);
            case 5:
                return new i((File) obj);
            default:
                Uri uri3 = (Uri) obj;
                if (Intrinsics.areEqual(uri3.getScheme(), "android.resource")) {
                    return new C2864b(uri3, nVar, 1);
                }
                return null;
        }
    }
}
