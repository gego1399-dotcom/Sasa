package mg;

import Rh.C;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.system.Os;
import android.system.OsConstants;
import j0.f;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p;

/* renamed from: mg.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4254a implements InterfaceC4255b {

    /* renamed from: e, reason: collision with root package name */
    public static final byte[] f51896e = {102, 76, 97, 67};

    /* renamed from: a, reason: collision with root package name */
    public final RandomAccessFile f51897a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f51898b;

    /* renamed from: c, reason: collision with root package name */
    public long f51899c;

    /* renamed from: d, reason: collision with root package name */
    public int f51900d;

    public C4254a(String path) {
        Intrinsics.d(path, "path");
        this.f51897a = super.b(path);
        this.f51899c = -1L;
        this.f51900d = -1;
    }

    @Override // mg.InterfaceC4255b
    public final boolean a() {
        return false;
    }

    @Override // mg.InterfaceC4255b
    public final boolean d() {
        return false;
    }

    @Override // mg.InterfaceC4255b
    public final void e(int i10, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        Intrinsics.d(bufferInfo, "bufferInfo");
        if (!this.f51898b) {
            throw new Exception("Container not started");
        }
        int i11 = this.f51900d;
        if (i11 < 0) {
            throw new Exception("No track has been added");
        }
        if (i11 != i10) {
            throw new Exception(f.f(i10, "Invalid track: "));
        }
        Os.write(this.f51897a.getFD(), byteBuffer);
        if ((bufferInfo.flags & 4) != 0) {
            this.f51899c = bufferInfo.presentationTimeUs;
        }
    }

    @Override // mg.InterfaceC4255b
    public final int f(MediaFormat mediaFormat) {
        Intrinsics.d(mediaFormat, "mediaFormat");
        if (this.f51898b) {
            throw new Exception("Container already started");
        }
        if (this.f51900d >= 0) {
            throw new Exception("Track already added");
        }
        this.f51900d = 0;
        return 0;
    }

    @Override // mg.InterfaceC4255b
    public final byte[] g(int i10, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        super.g(i10, byteBuffer, bufferInfo);
        throw null;
    }

    @Override // mg.InterfaceC4255b
    public final void release() {
        if (this.f51898b) {
            stop();
        }
    }

    @Override // mg.InterfaceC4255b
    public final void start() {
        if (this.f51898b) {
            throw new Exception("Container already started");
        }
        RandomAccessFile randomAccessFile = this.f51897a;
        Os.lseek(randomAccessFile.getFD(), 0L, OsConstants.SEEK_SET);
        Os.ftruncate(randomAccessFile.getFD(), 0L);
        this.f51898b = true;
    }

    @Override // mg.InterfaceC4255b
    public final void stop() {
        if (!this.f51898b) {
            throw new Exception("Container not started");
        }
        this.f51898b = false;
        long j10 = this.f51899c;
        RandomAccessFile randomAccessFile = this.f51897a;
        if (j10 >= 0) {
            FileDescriptor fd2 = randomAccessFile.getFD();
            int i10 = OsConstants.SEEK_SET;
            Os.lseek(fd2, 0L, i10);
            byte[] bArr = new byte[42];
            if (Os.read(randomAccessFile.getFD(), bArr, 0, 42) != 42) {
                throw new IOException("EOF reached when reading FLAC headers");
            }
            if (!Intrinsics.areEqual(ByteBuffer.wrap(bArr, 0, 4), ByteBuffer.wrap(f51896e))) {
                throw new IOException("FLAC magic not found");
            }
            if (UByte.m77constructorimpl((byte) (UByte.m77constructorimpl(bArr[4]) & Byte.MAX_VALUE)) != UByte.m77constructorimpl((byte) 0)) {
                throw new IOException("First metadata block is not STREAMINFO");
            }
            if (Integer.compareUnsigned(UInt.m78constructorimpl(UInt.m78constructorimpl(UInt.m78constructorimpl(UInt.m78constructorimpl(UByte.m77constructorimpl(bArr[5]) & 255) << 16) | UInt.m78constructorimpl(UInt.m78constructorimpl(UByte.m77constructorimpl(bArr[6]) & 255) << 8)) | UInt.m78constructorimpl(UByte.m77constructorimpl(bArr[7]) & 255)), 34) < 0) {
                throw new IOException("STREAMINFO block is too small");
            }
            long divideUnsigned = Long.divideUnsigned(this.f51899c * (UInt.m78constructorimpl(UInt.m78constructorimpl(UInt.m78constructorimpl(UByte.m77constructorimpl(bArr[20]) & 255) >>> 4) | UInt.m78constructorimpl(UInt.m78constructorimpl(UInt.m78constructorimpl(UByte.m77constructorimpl(bArr[18]) & 255) << 12) | UInt.m78constructorimpl(UInt.m78constructorimpl(UByte.m77constructorimpl(bArr[19]) & 255) << 4))) & 4294967295L), 1000000L);
            if (Long.compareUnsigned(divideUnsigned, 137438953472L) >= 0) {
                throw new IOException(C.p("Frame count cannot be represented in FLAC: ", p.a(divideUnsigned)));
            }
            bArr[21] = UByte.m77constructorimpl((byte) (UByte.m77constructorimpl((byte) (UByte.m77constructorimpl(bArr[21]) & (-16))) | UByte.m77constructorimpl((byte) ((divideUnsigned >>> 32) & 15))));
            bArr[22] = UByte.m77constructorimpl((byte) ((divideUnsigned >>> 24) & 255));
            bArr[23] = UByte.m77constructorimpl((byte) ((divideUnsigned >>> 16) & 255));
            bArr[24] = UByte.m77constructorimpl((byte) ((divideUnsigned >>> 8) & 255));
            bArr[25] = UByte.m77constructorimpl((byte) (divideUnsigned & 255));
            Os.lseek(randomAccessFile.getFD(), 21L, i10);
            if (Os.write(randomAccessFile.getFD(), bArr, 21, 5) != 5) {
                throw new IOException("EOF reached when writing frame count");
            }
        }
        randomAccessFile.close();
    }
}
