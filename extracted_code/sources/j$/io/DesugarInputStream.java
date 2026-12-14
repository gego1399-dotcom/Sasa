package j$.io;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.Objects;
import org.chromium.net.impl.JavaUploadDataSinkBase;

/* loaded from: classes2.dex */
public final class DesugarInputStream {
    public static long transferTo(InputStream inputStream, OutputStream outputStream) {
        Objects.requireNonNull(outputStream, "out");
        byte[] bArr = new byte[JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE];
        long j10 = 0;
        while (true) {
            int read = inputStream.read(bArr, 0, JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE);
            if (read < 0) {
                return j10;
            }
            outputStream.write(bArr, 0, read);
            j10 += read;
        }
    }
}
