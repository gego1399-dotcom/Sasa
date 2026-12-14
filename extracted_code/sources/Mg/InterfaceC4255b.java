package mg;

import android.media.MediaCodec;
import android.media.MediaFormat;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: mg.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public interface InterfaceC4255b {
    boolean a();

    default RandomAccessFile b(String path) {
        Intrinsics.d(path, "path");
        RandomAccessFile randomAccessFile = new RandomAccessFile(path, "rw");
        randomAccessFile.setLength(0L);
        return randomAccessFile;
    }

    boolean d();

    void e(int i10, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo);

    int f(MediaFormat mediaFormat);

    default byte[] g(int i10, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        Intrinsics.d(bufferInfo, "bufferInfo");
        throw new NotImplementedError(null, 1, null);
    }

    void release();

    void start();

    void stop();
}
