package N6;

import C6.i;
import C6.k;
import E6.E;
import android.graphics.ImageDecoder;
import android.os.Build;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes3.dex */
public final class b implements k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10563a;

    /* renamed from: b, reason: collision with root package name */
    public final c f10564b;

    public /* synthetic */ b(c cVar, int i10) {
        this.f10563a = i10;
        this.f10564b = cVar;
    }

    @Override // C6.k
    public final E a(Object obj, int i10, int i11, i iVar) {
        switch (this.f10563a) {
            case 0:
                return c.a(ImageDecoder.createSource((ByteBuffer) obj), i10, i11, iVar);
            default:
                return c.a(ImageDecoder.createSource(Y6.c.b((InputStream) obj)), i10, i11, iVar);
        }
    }

    @Override // C6.k
    public final boolean b(Object obj, i iVar) {
        switch (this.f10563a) {
            case 0:
                ImageHeaderParser$ImageType L10 = io.sentry.config.a.L(this.f10564b.f10565a, (ByteBuffer) obj);
                if (L10 == ImageHeaderParser$ImageType.ANIMATED_WEBP || (Build.VERSION.SDK_INT >= 31 && L10 == ImageHeaderParser$ImageType.ANIMATED_AVIF)) {
                }
                break;
            default:
                c cVar = this.f10564b;
                ImageHeaderParser$ImageType K5 = io.sentry.config.a.K(cVar.f10565a, (InputStream) obj, cVar.f10566b);
                if (K5 == ImageHeaderParser$ImageType.ANIMATED_WEBP || (Build.VERSION.SDK_INT >= 31 && K5 == ImageHeaderParser$ImageType.ANIMATED_AVIF)) {
                }
                break;
        }
        return true;
    }
}
