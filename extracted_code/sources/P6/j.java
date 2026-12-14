package P6;

import C6.k;
import E6.E;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class j implements k {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f12397a;

    /* renamed from: b, reason: collision with root package name */
    public final a f12398b;

    /* renamed from: c, reason: collision with root package name */
    public final F6.f f12399c;

    public j(ArrayList arrayList, a aVar, F6.f fVar) {
        this.f12397a = arrayList;
        this.f12398b = aVar;
        this.f12399c = fVar;
    }

    @Override // C6.k
    public final E a(Object obj, int i10, int i11, C6.i iVar) {
        byte[] bArr;
        InputStream inputStream = (InputStream) obj;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr2 = new byte[16384];
            while (true) {
                int read = inputStream.read(bArr2);
                if (read == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr2, 0, read);
            }
            byteArrayOutputStream.flush();
            bArr = byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            if (Log.isLoggable("StreamGifDecoder", 5)) {
                Log.w("StreamGifDecoder", "Error reading data from stream", e10);
            }
            bArr = null;
        }
        if (bArr == null) {
            return null;
        }
        return this.f12398b.a(ByteBuffer.wrap(bArr), i10, i11, iVar);
    }

    @Override // C6.k
    public final boolean b(Object obj, C6.i iVar) {
        return !((Boolean) iVar.c(i.f12396b)).booleanValue() && io.sentry.config.a.K(this.f12397a, (InputStream) obj, this.f12399c) == ImageHeaderParser$ImageType.GIF;
    }
}
