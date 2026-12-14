package I6;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Base64;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes3.dex */
public final class z implements r, C6.b {

    /* renamed from: b, reason: collision with root package name */
    public static final z f7577b = new z(0);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7578a;

    public /* synthetic */ z(int i10) {
        this.f7578a = i10;
    }

    public static ByteArrayInputStream a(String str) {
        if (!str.startsWith("data:image")) {
            throw new IllegalArgumentException("Not a valid image data URL.");
        }
        int indexOf = str.indexOf(44);
        if (indexOf == -1) {
            throw new IllegalArgumentException("Missing comma in data URL.");
        }
        if (str.substring(0, indexOf).endsWith(";base64")) {
            return new ByteArrayInputStream(Base64.decode(str.substring(indexOf + 1), 0));
        }
        throw new IllegalArgumentException("Not a base64 image data URL.");
    }

    @Override // I6.r
    public q R0(w wVar) {
        switch (this.f7578a) {
            case 0:
                return A.f7509b;
            case 2:
                return new C0510c(0, new z(1));
            case 4:
                return new C0510c(0, new z(3));
            case 6:
                return new A(1);
            case 11:
                return new y(wVar.a(Uri.class, AssetFileDescriptor.class), 0);
            case 12:
                return new y(wVar.a(Uri.class, ParcelFileDescriptor.class), 0);
            case 13:
                return new y(wVar.a(Uri.class, InputStream.class), 0);
            default:
                return new D(wVar.a(g.class, InputStream.class));
        }
    }

    public Class c() {
        switch (this.f7578a) {
            case 1:
                return ByteBuffer.class;
            case 3:
                return InputStream.class;
            case 8:
                return ParcelFileDescriptor.class;
            default:
                return InputStream.class;
        }
    }

    @Override // C6.b
    public boolean f(Object obj, File file, C6.i iVar) {
        try {
            Y6.c.d((ByteBuffer) obj, file);
            return true;
        } catch (IOException unused) {
            Log.isLoggable("ByteBufferEncoder", 3);
            return false;
        }
    }
}
