package mg;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import j0.f;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: mg.c, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4256c implements InterfaceC4255b {

    /* renamed from: h, reason: collision with root package name */
    public static final byte[] f51901h = {82, 73, 70, 70};

    /* renamed from: i, reason: collision with root package name */
    public static final byte[] f51902i = {87, 65, 86, 69};

    /* renamed from: j, reason: collision with root package name */
    public static final byte[] f51903j = {102, 109, 116, 32};

    /* renamed from: k, reason: collision with root package name */
    public static final byte[] f51904k = {100, 97, 116, 97};

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51905a;

    /* renamed from: b, reason: collision with root package name */
    public final int f51906b;

    /* renamed from: c, reason: collision with root package name */
    public int f51907c;

    /* renamed from: d, reason: collision with root package name */
    public int f51908d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f51909e;

    /* renamed from: f, reason: collision with root package name */
    public int f51910f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f51911g;

    public C4256c(int i10, int i11, int i12) {
        this.f51905a = 1;
        this.f51906b = i10;
        this.f51907c = i11;
        this.f51908d = i12;
        this.f51911g = new int[]{96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, JosStatusCodes.RTN_CODE_COMMON_ERROR};
        this.f51910f = -1;
    }

    public static byte[] c(long j10) {
        return new byte[]{(byte) (j10 & 255), (byte) ((j10 >> 8) & 255), (byte) ((j10 >> 16) & 255), (byte) ((j10 >> 24) & 255)};
    }

    @Override // mg.InterfaceC4255b
    public final boolean a() {
        switch (this.f51905a) {
            case 0:
                return false;
            default:
                return true;
        }
    }

    @Override // mg.InterfaceC4255b
    public final boolean d() {
        switch (this.f51905a) {
        }
        return false;
    }

    @Override // mg.InterfaceC4255b
    public final void e(int i10, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        switch (this.f51905a) {
            case 0:
                Intrinsics.d(bufferInfo, "bufferInfo");
                if (!this.f51909e) {
                    throw new IllegalStateException("Container not started");
                }
                int i11 = this.f51907c;
                if (i11 < 0) {
                    throw new IllegalStateException("No track has been added");
                }
                if (i11 != i10) {
                    throw new IllegalStateException(f.f(i10, "Invalid track: "));
                }
                Os.write(((RandomAccessFile) this.f51911g).getFD(), byteBuffer);
                return;
            default:
                Intrinsics.d(bufferInfo, "bufferInfo");
                if (!this.f51909e) {
                    throw new IllegalStateException("Container not started");
                }
                int i12 = this.f51910f;
                if (i12 < 0) {
                    throw new IllegalStateException("No track has been added");
                }
                if (i12 != i10) {
                    throw new IllegalStateException(f.f(i10, "Invalid track: "));
                }
                return;
        }
    }

    @Override // mg.InterfaceC4255b
    public final int f(MediaFormat mediaFormat) {
        switch (this.f51905a) {
            case 0:
                Intrinsics.d(mediaFormat, "mediaFormat");
                if (this.f51909e) {
                    throw new IllegalStateException("Container already started");
                }
                if (this.f51907c >= 0) {
                    throw new IllegalStateException("Track already added");
                }
                this.f51907c = 0;
                this.f51908d = mediaFormat.getInteger("channel-count");
                this.f51910f = mediaFormat.getInteger("sample-rate");
                return this.f51907c;
            default:
                Intrinsics.d(mediaFormat, "mediaFormat");
                if (this.f51909e) {
                    throw new IllegalStateException("Container already started");
                }
                if (this.f51910f >= 0) {
                    throw new IllegalStateException("Track already added");
                }
                this.f51910f = 0;
                return 0;
        }
    }

    @Override // mg.InterfaceC4255b
    public final byte[] g(int i10, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        switch (this.f51905a) {
            case 0:
                super.g(i10, byteBuffer, bufferInfo);
                throw null;
            default:
                Intrinsics.d(bufferInfo, "bufferInfo");
                int remaining = byteBuffer.remaining();
                int i11 = remaining + 7;
                int O6 = ((this.f51908d - 1) << 6) + (ArraysKt.O(this.f51906b, (int[]) this.f51911g) << 2);
                int i12 = this.f51907c;
                byte[] bArr = {-1, -7, (byte) (O6 + (i12 >> 2)), (byte) (((i12 & 3) << 6) + (i11 >> 11)), (byte) ((i11 & 2047) >> 3), (byte) (((i11 & 7) << 5) + 31), -4};
                byte[] bArr2 = new byte[remaining];
                byteBuffer.get(bArr2, 0, remaining);
                return ArraysKt.U(bArr, bArr2);
        }
    }

    @Override // mg.InterfaceC4255b
    public final void release() {
        switch (this.f51905a) {
            case 0:
                if (this.f51909e) {
                    stop();
                    break;
                }
                break;
            default:
                if (this.f51909e) {
                    stop();
                    break;
                }
                break;
        }
    }

    @Override // mg.InterfaceC4255b
    public final void start() {
        switch (this.f51905a) {
            case 0:
                RandomAccessFile randomAccessFile = (RandomAccessFile) this.f51911g;
                if (this.f51909e) {
                    throw new IllegalStateException("Container already started");
                }
                Os.ftruncate(randomAccessFile.getFD(), 0L);
                Os.lseek(randomAccessFile.getFD(), 44L, OsConstants.SEEK_SET);
                this.f51909e = true;
                return;
            default:
                if (this.f51909e) {
                    throw new IllegalStateException("Container already started");
                }
                this.f51909e = true;
                return;
        }
    }

    @Override // mg.InterfaceC4255b
    public final void stop() {
        Pair pair;
        switch (this.f51905a) {
            case 0:
                RandomAccessFile randomAccessFile = (RandomAccessFile) this.f51911g;
                if (!this.f51909e) {
                    throw new IllegalStateException("Container not started");
                }
                this.f51909e = false;
                if (this.f51907c >= 0) {
                    long lseek = Os.lseek(randomAccessFile.getFD(), 0L, OsConstants.SEEK_CUR);
                    ByteBuffer allocate = ByteBuffer.allocate(44);
                    allocate.order(ByteOrder.LITTLE_ENDIAN);
                    if (lseek > 4294967251L) {
                        Log.w("c", "File is oversized! WAV files can only fit in 4GB max.");
                        pair = new Pair(4294967287L, 4294967251L);
                    } else {
                        pair = new Pair(Long.valueOf(lseek - 8), Long.valueOf(lseek - 44));
                    }
                    long longValue = ((Number) pair.f50799a).longValue();
                    long longValue2 = ((Number) pair.f50800b).longValue();
                    allocate.put(f51901h);
                    allocate.put(c(longValue));
                    allocate.put(f51902i);
                    allocate.put(f51903j);
                    allocate.putInt(16);
                    allocate.putShort((short) 1);
                    allocate.putShort((short) this.f51908d);
                    allocate.putInt(this.f51910f);
                    int i10 = this.f51910f;
                    int i11 = this.f51906b;
                    allocate.putInt(i10 * i11);
                    allocate.putShort((short) i11);
                    allocate.putShort((short) ((i11 / this.f51908d) * 8));
                    allocate.put(f51904k);
                    allocate.put(c(longValue2));
                    allocate.flip();
                    Os.lseek(randomAccessFile.getFD(), 0L, OsConstants.SEEK_SET);
                    Os.write(randomAccessFile.getFD(), allocate);
                }
                randomAccessFile.close();
                return;
            default:
                if (!this.f51909e) {
                    throw new IllegalStateException("Container not started");
                }
                this.f51909e = false;
                return;
        }
    }

    public C4256c(String path, int i10) {
        this.f51905a = 0;
        Intrinsics.d(path, "path");
        this.f51906b = i10;
        this.f51911g = super.b(path);
        this.f51907c = -1;
    }
}
